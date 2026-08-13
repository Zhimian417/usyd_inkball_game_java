package inkball;

import processing.core.PApplet;
import processing.core.PImage;
import processing.data.JSONArray;
import processing.data.JSONObject;
import processing.event.KeyEvent;
import processing.event.MouseEvent;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

import java.io.*;
import java.util.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * The App class serves as the main entry point for the Inkball game.
 * It manages game initialization, loading levels, handling user input,
 * and controlling the game loop (updating and rendering the game elements).
 *
 * @author Zhimian Zhang
 * @version 1.0
 * @since 2024-10-25
 */
public class App extends PApplet {

    public static final int CELLSIZE = 32; //8;
    public static final int CELLHEIGHT = 32;

    public static final int CELLAVG = 32;
    public static final int TOPBAR = 64;
    public static int WIDTH = 576; //CELLSIZE*BOARD_WIDTH;
    public static int HEIGHT = 640; //BOARD_HEIGHT*CELLSIZE+TOPBAR;
    public static final int FPS = 30;
    public String configPath;
    public static Random random = new Random();




    //Declaring the variables used to read information from the JSON file.
    JSONObject json;
    JSONArray levels;


    //Declaring global variables for updating game levels.
    int level_num;
    Level current_level;
    ArrayList<Level> level_list;



    //Declaring global variables for drawing lines.
    private Line currentLine;
    private ArrayList<Line> lines;


    //Declaring variables for controlling the score.
    Score score = new Score();
    HashMap<String,Integer> score_increase_map;
    HashMap<String,Integer> score_decrease_map;
    float[] levels_initial_score;



    //Declaring  variables for managing time.
    int frameCount; //用于计时
    ArrayList<Time> level_time_list;
    Time current_level_time;
    boolean is_first_call_start_time;
    SpawnBallTimer current_level_spawn_timer;
    ArrayList<SpawnBallTimer> levels_spawn_time_list;






    //Declaring variables for managing level success animations.
    boolean is_level_success;
    boolean is_first_enter;
    int frameCount_for_success;
    boolean is_game_end;



    //Declaring variables for managing level failure animations.
    boolean is_time_up;
    boolean is_first_check_success;



    //Declaring variables for controlling game pause.
    boolean is_pause;


    //Declaring variables for managing the animation of balls waiting to be released in the top bar.
    ArrayList<Ball> current_level_topbar_ball;
    int[] success_wall1_coordinate;
    int[] success_wall2_coordinate;


    //Declaring variables for managing images.
    PImage ballImage_grey;
    PImage ballImage_orange;
    PImage ballImage_blue;
    PImage ballImage_green;
    PImage ballImage_yellow;
    PImage entry_image;
    PImage hole_grey;
    PImage hole_orange;
    PImage hole_blue;
    PImage hole_green;
    PImage hole_yellow;
    PImage tile;
    PImage wall_grey;
    PImage wall_orange;
    PImage wall_blue;
    PImage wall_green;
    PImage wall_yellow;





    public App() {
        this.configPath = "config.json";
    }

    /**
     * Initialise the setting of the window size.
     */
    @Override
    public void settings() {
        size(WIDTH, HEIGHT);
    }

    /**
     * Load all resources such as images. Initialise the elements such as the player and map elements.
     */
    @Override
    public void setup()
    {

        frameRate(FPS);

        //Initialize the variables used to read information from the JSON file.
        json = loadJSONObject(configPath);
        JSONArray levels = json.getJSONArray("levels");

        //Initialize global variables for updating game levels.
        level_num = 0;

        //Initialize global variables for drawing lines.
        lines = new ArrayList<>();

        //Initialize variables for controlling the score.
        score = new Score();

        //Initialize variables for managing time.
        frameCount = 0; //用于计时
        level_time_list = new ArrayList<Time>();
        is_first_call_start_time = true;
        levels_spawn_time_list = new ArrayList<SpawnBallTimer>();

        //Initialize variables for managing level success animations.
        is_level_success = false;
        is_first_enter = true;
        is_game_end = false;
        frameCount_for_success = 0;
        success_wall1_coordinate = new int[2];
        success_wall2_coordinate = new int[2];
        success_wall1_coordinate[0] = 0;
        success_wall1_coordinate[1] = 64;
        success_wall2_coordinate[0] = 544;
        success_wall2_coordinate[1] = 608;


        //Initialize variables for managing level failure animations.
        is_time_up = false;
        is_first_check_success = true;
        level_list = new ArrayList<Level>();

        //Initialize variables for pausing the game
        is_pause = false;

        //Initialize variables for managing the animation of balls waiting to be released in the top bar.
        current_level_topbar_ball = new ArrayList<Ball>();



        //Initialize variables for managing the animations required for the game.
        ballImage_grey = loadImage("inkball/ball0.png");
        ballImage_orange = loadImage("inkball/ball1.png");
        ballImage_blue = loadImage("inkball/ball2.png");
        ballImage_green = loadImage("inkball/ball3.png");
        ballImage_yellow = loadImage("inkball/ball4.png");
        entry_image = loadImage("inkball/entrypoint.png");
        hole_grey = loadImage("inkball/hole0.png");
        hole_orange = loadImage("inkball/hole1.png");
        hole_blue = loadImage("inkball/hole2.png");
        hole_green = loadImage("inkball/hole3.png");
        hole_yellow = loadImage("inkball/hole4.png");
        tile = loadImage("inkball/tile.png");
        wall_grey = loadImage("inkball/wall0.png");
        wall_orange = loadImage("inkball/wall1.png");
        wall_blue = loadImage("inkball/wall2.png");
        wall_green = loadImage("inkball/wall3.png");
        wall_yellow = loadImage("inkball/wall4.png");

        /*
        读取json文件中score_increase_from_hole 和 score_decrease_from_wrong_hole不同颜色小球进洞的得分信息，
        并将其转化成java字典
         */
        score_increase_map = get_score_increase_decrease_map(json,"score_increase_from_hole_capture");
        score_decrease_map = get_score_increase_decrease_map(json,"score_decrease_from_wrong_hole");

        // Load the initialization information for each level.
        for(int i = 0; i < levels.size(); i = i + 1)
        {
            Level level = get_level_info(levels.getJSONObject(i));
            level_list.add(level);
        }



        // Configure the time for each level for later management.
        for(int i = 0; i < level_list.size(); i = i + 1)
        {
            Time level_time = new Time(level_list.get(i).get_time());
            level_time_list.add(level_time);
        }

        //Initialize the score object
        levels_initial_score = new float[level_list.size()];
        levels_initial_score[0] = 0;

        // Configure the spawn_timer for each level for easier management later.
        for(int i = 0; i < level_list.size(); i = i + 1)
        {
            SpawnBallTimer level_spawn_timer = new SpawnBallTimer(level_list.get(i).get_spawn_time());
            levels_spawn_time_list.add(level_spawn_timer);
        }


    }

    /**
     * Restart the game, load all resources again.
     */
    public void restart_game()
    {
        lines.clear();
        level_list.clear();
        level_time_list.clear();
        levels_spawn_time_list.clear();
        setup();
    }

    /**
     * Receive key pressed signal from the keyboard.
     */
    @Override
    public void keyPressed(KeyEvent event)
    {

        if(is_game_end)
        {
            if (key == 'r' || key == 'R')
            {
                is_game_end = false;
                restart_game();
            }
        }
        else
        {
            if (key == 'r' || key == 'R')
            {
                restart_level(levels_initial_score[level_num]);
            }

        }


        if (key == ' ')
        {
            is_pause = !is_pause;
        }



    }

    /**
     * Receive key released signal from the keyboard.
     */
    @Override
    public void keyReleased(){

    }


    /**
     * Receive key pressed signal from the keyboard.
     */
    @Override
    public void mousePressed(MouseEvent e) {
        // create a new player-drawn line object
        if (e.getButton() == LEFT && !is_time_up)
        {
            checkLineClick();
            currentLine = new Line(mouseX, mouseY); // 设置起点为当前鼠标位置
        }
        else if(keyPressed && key == CONTROL && mouseButton == RIGHT && !is_time_up)
        {
            checkLineClick();
        }
    }



    /**
     * Check if the mouse is clicked on the line.
     */
    void checkLineClick()
    {
        for (Line line : lines) {
            if (line.isMouseOnLine(mouseX, mouseY)) {
                line.set_is_disappear(true);  // 标记该线段为消失状态
            }
        }
    }

    /**
     * Receive key dragged signal from the keyboard. Draw a line
     */
    @Override
    public void mouseDragged(MouseEvent e) {
        // add line segments to player-drawn line object if left mouse button is held

        // remove player-drawn line object if right mouse button is held
        // and mouse position collides with the line
        if (currentLine != null) {
            currentLine.addPoint(mouseX, mouseY); // 添加新的点到当前线条对象
        }

    }

    /**
    * Add the current line to the list of completed lines and clear the current line object.
     */
    @Override
    public void mouseReleased(MouseEvent e) {
        if (currentLine != null) {
            lines.add(currentLine);
            currentLine = null;
        }
    }

    /**
     * Draw all elements in the game by current frame.
     */
    @Override
    public void draw()
    {
        // Part1: First, determine the current level and load the level information.
        current_level = level_list.get(level_num);
        current_level_time = level_time_list.get(level_num);
        current_level_spawn_timer = levels_spawn_time_list.get(level_num);
        ArrayList<Ball> fail_ball_list = new ArrayList<Ball>();




        // Part2: Set the background color.
        background(200);

        // Part3: Draw the black area in the top bar to display the balls waiting to be released.
        if(!is_time_up) //时间结束的时候，待释放小球那一栏就消失
        {
            fill(0);  // 设置填充颜色为黑色
            noStroke();  // 去掉边框线
            rect(5, 20, 160, 32);  // 在左上角绘制一个宽 200 高 40 的矩形
        }


        // Part4: Check if there is any remaining time.
        is_time_up = current_level_time.isTimeUp(); //这部分得注意，在按下r键重置当前level后变回false


        // Part6: Set the modifier value of the current level for the Score class.
        score.set_modifier(current_level.get_increase_modifier(),current_level.get_decrease_modifer());


        // Part7: Draw the tiles.
        for(int row = 0; row < 18; row = row + 1)
        {
            for(int col = 0; col < 18; col = col + 1)
            {
                int x = col * CELLSIZE;
                int y = row * CELLSIZE + TOPBAR;
                image(tile,x,y,CELLSIZE,CELLSIZE);
            }
        }

        // Part8: Draw the spawner.
        for(Entry entry: current_level.get_entries_list())
        {
            image(entry_image,entry.getX(),entry.getY(),CELLSIZE,CELLSIZE);
        }

        // Part9: Draw the wall
        for(Wall wall : current_level.get_walls_list())
        {
            float x = wall.getX();
            float y = wall.getY();
            int colour = wall.getColour();
            //只有在is_break为false的时候，才把wall画出来
            if(!wall.getBreakState())
            {
                if(colour == 0)
                {
                    image(wall_grey,x,y,CELLSIZE,CELLSIZE);
                }
                else if(colour == 1)
                {
                    image(wall_orange,x,y,CELLSIZE,CELLSIZE);
                }
                else if(colour == 2)
                {
                    image(wall_blue, x, y, CELLSIZE, CELLSIZE);
                }
                else if(colour == 3)
                {
                    image(wall_green, x, y, CELLSIZE, CELLSIZE);
                }
                else if(colour == 4)
                {
                    image(wall_yellow, x, y, CELLSIZE, CELLSIZE);
                }
            }

        }

        // Part10 : Draw the hole
        for(Hole hole : current_level.get_holes_list())
        {
            float x = hole.getX();
            float y = hole.getY();
            int colour = hole.get_colour();
            if(colour == 0)
            {
                image(hole_grey,x,y,CELLSIZE*2,CELLSIZE*2);
            }
            else if(colour == 1)
            {
                image(hole_orange,x,y,CELLSIZE*2,CELLSIZE*2);
            }
            else if(colour == 2)
            {
                image(hole_blue,x,y,CELLSIZE*2,CELLSIZE*2);
            }
            else if(colour == 3)
            {
                image(hole_green,x,y,CELLSIZE*2,CELLSIZE*2);
            }
            else if(colour == 4)
            {
                image(hole_yellow,x,y,CELLSIZE*2,CELLSIZE*2);
            }
        }

        // Part11: Draw the balls that have already been released.
        for (Ball ball : current_level.get_balls_list()) {
            float x = ball.getX();
            float y = ball.getY();
            int colour = ball.getColour();
            boolean is_release = ball.get_is_release();
            boolean is_absorb = ball.get_is_absorb();

            if (is_release && !is_absorb) {
                if (colour == 0) {
                    image(ballImage_grey, x, y, CELLSIZE, CELLSIZE);
                } else if (colour == 1) {
                    image(ballImage_orange, x, y, CELLSIZE, CELLSIZE);
                } else if (colour == 2) {
                    image(ballImage_blue, x, y, CELLSIZE, CELLSIZE);
                } else if (colour == 3) {
                    image(ballImage_green, x, y, CELLSIZE, CELLSIZE);
                } else if (colour == 4) {
                    image(ballImage_yellow, x, y, CELLSIZE, CELLSIZE);
                }
            }
        }


        /*Part12: Handle the balls that haven't been released yet,
        update the related timer, and draw the balls in the topbar.
         */
        if(!is_time_up)
        {
            float value = current_level_spawn_timer.getTime();
            String formattedValue = String.format("%.1f", value);
            textSize(20);
            text(formattedValue,200,40); // 显示小球生成倒计时
            //暂停的时候停止释放小球
            if(!is_pause && !is_level_success)
            {
                frameCount = frameCount + 1;
                release_spawner_ball(current_level.get_spawn_time(), current_level.get_balls_list(),current_level.get_entries_list());
                //spawn_timer的更新
                current_level_spawn_timer.update();
            }
        }

        // Part13: Start drawing the balls waiting to be released in the topbar here.
        current_level_topbar_ball = check_topbar_ball(current_level.get_balls_list());
        if(!is_time_up)
        {
            for(Ball ball : current_level_topbar_ball)
            {
                int colour = ball.getColour();
                float topbar_x = ball.getTopbarX();
                float topbar_y = ball.getTopBarY();
                if (colour == 0) {
                    image(ballImage_grey,topbar_x, topbar_y, CELLSIZE, CELLSIZE);
                } else if (colour == 1) {
                    image(ballImage_orange, topbar_x, topbar_y, CELLSIZE, CELLSIZE);
                } else if (colour == 2) {
                    image(ballImage_blue, topbar_x, topbar_y, CELLSIZE, CELLSIZE);
                } else if (colour == 3) {
                    image(ballImage_green, topbar_x, topbar_y, CELLSIZE, CELLSIZE);
                } else if (colour == 4) {
                    image(ballImage_yellow, topbar_x, topbar_y, CELLSIZE, CELLSIZE);
                }
            }
        }



        /*
        Part14: Handle the ball movement. The specific idea is to write a move() method for the ball,
        traverse the ball list, and call this method for each ball.
         */
        for(Ball ball : current_level.get_balls_list())
        {
            if(ball.get_v_x() == 0 && ball.get_v_y() == 0) //如果小球还没有被赋予速度，给他加上
            {
                int direction_x = random.nextBoolean() ? 1 : -1;
                int direction_y = random.nextBoolean() ? 1 : -1;
                ball.set_v_x(direction_x * 2);
                ball.set_v_y(direction_y * 2);
            }

            //小球在没有被吸收和释放状态下才会运动
            if(!ball.get_is_absorb() && ball.get_is_release())
            {
                //时间耗尽或者暂停状态下，小球不运动
                if(!is_time_up && !is_pause)
                {
                    ball.move(current_level.get_walls_list(),lines,current_level.get_holes_list(),score,score_increase_map,score_decrease_map,current_level.get_balls_list(),fail_ball_list);
                }
            }
        }

        // Remove the ball that has collided from current_level_ball_list and add it to the end of the list.
        for(Ball ball: fail_ball_list)
        {
            current_level.get_balls_list().remove(ball);
            current_level.get_balls_list().add(ball);
        }

        // Part15 : Draw the line

            //Draw the lines that have been drawn
        for (Line line : lines) {
            if (line.get_is_disappear() == false) {
                line.draw(this); // Pass this App instance to use for drawing
            }
        }

            //Draw the line thai is drawn currently
        if (currentLine != null) {
            currentLine.draw(this); // This will draw the current line in real-time as you drag the mouse
        }

        // Part16 ：Display the score in the topbar
        textAlign(RIGHT, TOP);
        fill(0); // 设置文字颜色为黑色
        textSize(20); // 设置文字大小
        text("Score: " + (int)score.get_score_all(), WIDTH - 10, 10); // 显示分数，靠右对齐

        // Part17 ： Show the remaining time of current level
        if (is_first_call_start_time)
        {
            current_level_time.start();
            is_first_call_start_time = false;
        }
        text("Time:" + (int)current_level_time.getTime(), WIDTH - 10, 40); // 把时间显示在分数下方

        //Update the remaining time of current level
        if(!is_pause)
        {
            current_level_time.update(); //依据帧数更新时间
        }


        // Part18 :Show the animation of losing current level
        if (is_time_up && !is_game_end)
        {
            //显示时间结束的动画
            textAlign(CENTER, CENTER);
            fill(255, 0, 0); // 红色
            textSize(32); // 根据需要调整大小
            text("===TIME'S UP===", width / 2, TOPBAR / 2); // 在 topbar 的正中心显示
        }



        // Part 19 : The operation when current level is successfully completed.
        if(is_level_success)
        {
            frameCount_for_success = frameCount_for_success + 1;
            current_level_time.stop(); //让时间先暂停
            if(frameCount_for_success % 2 == 0 && current_level_time.getTime() > 0)
            {
                current_level_time.set_time((int)current_level_time.getTime() - 1); //让时间减1
                score.set_score_all(score.get_score_all() + 1); //让分数加1

                //画游戏成功动画
                //画第一个黄色方块
                image(wall_yellow,success_wall1_coordinate[0],success_wall1_coordinate[1],32,32);
                //画第二个黄色方块
                image(wall_yellow,success_wall2_coordinate[0],success_wall2_coordinate[1],32,32);
                success_animation(success_wall1_coordinate,success_wall2_coordinate);
            }

            if(current_level_time.getTime() <= 0)
            {
                if(level_num == level_list.size()-1)//游戏结束了
                {
                    is_game_end = true;
                }
                else//关卡加1
                {
                    lines.clear();
                    level_num = level_num + 1;
                    is_time_up = false;
                    is_level_success = false;
                    is_first_call_start_time = true;
                    is_first_enter = true;
                    frameCount_for_success = 0;
                    frameCount = 0;
                    levels_initial_score[level_num] = score.get_score_all();
                    is_first_check_success = true;
                    //让胜利方块回到最开始的位置
                    success_wall1_coordinate[0] = 0;
                    success_wall1_coordinate[1] = 64;
                    success_wall2_coordinate[0] = 544;
                    success_wall2_coordinate[1] = 608;
                }
            }
        }

        //Show the characters of ===ENDED=== in topbar when the game is finished
        if(is_game_end)
        {
            textAlign(CENTER, CENTER);
            fill(255, 0, 0); // 红色
            textSize(32); // 根据需要调整大小
            text("===ENDED===", width / 2, TOPBAR / 2); // 在 topbar
        }


        //Pause the game
        if(is_pause)
        {
            textAlign(CENTER, CENTER);
            fill(255, 0, 0); // 红色
            textSize(32); // 根据需要调整大小
            text("***PAUSED***", width / 2, TOPBAR / 2); // 在 topbar 的正中心显示
        }

        //check whether the current level is finished successfully.
        is_level_success = check_level_success(current_level.get_balls_list(),current_level_time);
    }


    /**
     * Show level succes animation
     * @param success_wall1_coordinate contains the coordinate of the first success yellow wall
     * @param success_wall2_coordinate contains the coordinate of the second success yellow wall
     */
    public void success_animation(int[] success_wall1_coordinate,int[] success_wall2_coordinate)
    {
        //先处理wall的情况
        int x_1 = success_wall1_coordinate[0];
        int y_1 = success_wall1_coordinate[1];

        //初始情况 x_1 = 0 y_1 = 64
        if(y_1 == 64 && x_1 < 544)
        {
            x_1 = x_1 + 32;
        }
        else if(y_1 == 64 && x_1 == 544)
        {
            y_1 = y_1 + 32;
        }
        else if(x_1 == 544 && y_1 < 608)
        {
            y_1 = y_1 + 32;
        }
        else if(x_1 == 544 && y_1 == 608)
        {
            x_1 = x_1 - 32;
        }
        else if(y_1 == 608 && x_1 > 0)
        {
            x_1 = x_1 - 32;
        }
        else if(x_1 == 0 && y_1 == 608)
        {
            y_1 = y_1 - 32;
        }
        else if(x_1 == 0 && y_1 > 64)
        {
            y_1 = y_1 - 32;
        }
        else if(x_1 == 0 && y_1 == 64)
        {
            x_1 = x_1 + 1;
        }


        success_wall1_coordinate[0] = x_1;
        success_wall1_coordinate[1] = y_1;

        //再处理wall2的情况
        int x_2 = success_wall2_coordinate[0];
        int y_2 = success_wall2_coordinate[1];

        //初始情况 x_1 = 0 y_1 = 64
        if(y_2 == 64 && x_2 < 544)
        {
            x_2 = x_2 + 32;
        }
        else if(y_2 == 64 && x_2 == 544)
        {
            y_2 = y_2 + 32;
        }
        else if(x_2 == 544 && y_2 < 608)
        {
            y_2 = y_2 + 32;
        }
        else if(x_2 == 544 && y_2 == 608)
        {
            x_2 = x_2 - 32;
        }
        else if(y_2 == 608 && x_2 > 0)
        {
            x_2 = x_2 - 32;
        }
        else if(x_2 == 0 && y_2 == 608)
        {
            y_2 = y_2 -32;
        }
        else if(x_2 == 0 && y_2 > 64)
        {
            y_2 = y_2 - 32;
        }
        else if(x_2 == 0 && y_2 == 64)
        {
            x_2 = x_2 + 32;
        }



        success_wall2_coordinate[0] = x_2;
        success_wall2_coordinate[1] = y_2;


    }


    /**
    * Checks up to five balls that has not been released in current level.
    * Record them in a list and return the list for following drawing
     * @param ball_list is the ball_list of the current level
     * @return The ArrayList contains the ball that will be displayed on the topbar
     */
    public ArrayList<Ball> check_topbar_ball(ArrayList<Ball> ball_list)
    {
        ArrayList<Ball> topBarBallList = new ArrayList<Ball>();
        int i = 0;
        for(Ball ball : ball_list)
        {
            boolean is_release = ball.get_is_release();
            if(!is_release && i < 5)
            {
                ball.set_topbar_x(5 + 32 * i);
                ball.set_topbar_y(20);
                topBarBallList.add(ball);
                i = i + 1;
            }
        }
        return topBarBallList;
    }


    /**
    * find the first ball that has not been released in a ball list.
     * @param ball_list is the ball list of the current level.
     * @return  The method return a ball that will be released when spawnBallTimer reaching 0.
     */
    public Ball get_first_ball(ArrayList<Ball> ball_list)
    {
        for(Ball ball : ball_list)
        {
            if(!ball.get_is_release())
            {
                ball.set_is_release(true);
                return ball;
            }
        }
        return null;
    }

    /**
    * Select the position of a spawner for releasing ball.
     * @param  spawner_list is the spawner list of the current level.
     * @return The method return a Spawner where next ball will release.
     */
    public Entry get_random_spawner(ArrayList<Entry> spawner_list)
    {
        int spawner_num = spawner_list.size();
        int random_num = random.nextInt(spawner_num); // 生成0到10之间的随机整数
        return spawner_list.get(random_num);
    }

    /**
     * Release the balls that are not released when the game starts.
     * It selects random spawner and velocity for each ball.
     * @param spawner_interval_time is the interval time of the level.
     * @param  ball_list is the ball list of the current level.
     * @param  spawner_list contains the all spawners of the current level.
     */
    public void release_spawner_ball(int spawner_interval_time, ArrayList<Ball> ball_list, ArrayList<Entry> spawner_list)
    {
        // 计算每30帧为1秒，检查是否到了生成小球的时间
        if (frameCount % (spawner_interval_time * 30) == 0)
        {
            // 获取第一个未释放的小球
            Ball ball = get_first_ball(ball_list);

            // 确保找到未释放的小球
            if (ball != null)
            {
                // 随机选取一个生成点
                Entry spawner = get_random_spawner(spawner_list);

                // 将生成点的坐标赋给小球

                float x = spawner.getX();
                float y = spawner.getY();

                // 这里你可以为球设定随机的初始速度，假设使用一个简单的随机速度
                float v_x = random.nextInt(2) == 0 ? 2 : -2; // 随机生成 -2 或 2
                float v_y = random.nextInt(2) == 0 ? 2 : -2; // 随机生成 -2 或 2

                //把小球的状态调整为释放
                ball.set_is_release(true);
                ball.set_coordinate_for_spawner_ball(x,y,v_x,v_y);

            }
        }
    }

    /**
    * Restart the level at any time when pressing r or R
     * @param level_initial_score is the score before the failed level started
     */
    public void restart_level(float level_initial_score)
    {
        // 重置得分
        score.set_score_all(levels_initial_score[level_num]);

        // 根据当前关卡重置位置和时间，并停止倒计时
        reset_ball_list(current_level);
        current_level_time.reset_time();
        current_level_time.start();
        is_first_call_start_time = true;
        current_level_spawn_timer.reset_time();

        // 清除所有已绘制的线条
        lines.clear();

        //重置计时器
        frameCount = 0;

        //把当前level的wall全部回正常
        for(Wall wall:current_level.get_walls_list())
        {
            wall.resetBreakState();
        }



    }

    /**
    * Reset the ball_list of current level
     * @param  level_reset is the level that was failed.
     */
    public void reset_ball_list(Level level_reset)
    {
        //我发现这个方法存在一点点问题。重置后待释放小球的顺序变了
        for(Ball ball: level_reset.get_balls_list())
        {
            ball.reset_ball_state();
        }
    }

    /**
     * Check whether or not the level is success.
     * @param  ball_list is the ball list of the current level
     * @param  current_level_time is the level limit time of current level
     */
    public boolean check_level_success(ArrayList<Ball> ball_list,Time current_level_time)
    {
        //我们每一帧都调用这个方法，用于检查当前关卡是否成功
        /*思路是先把Ball_list遍历一遍，如果所有
        Ball对象都被吸收，则condition1成功

        再看一下时间是否还有剩余，如果还有剩余，则condition2成功
         */
        boolean condition1 = true; //Condition1 is true means that every ball is absorbed
        for(Ball ball : ball_list)
        {
            if (!ball.get_is_absorb())
            {
                condition1 = false;
                break;
            }
        }

        boolean condition2;

        if (current_level_time.getTime() > 0)
        {
            condition2 = true;
        }
        else
        {
            condition2 = false;
        }

        return condition1 && condition2;
    }


    /**
     * Get score table from json
     * @param json is the json file that contains the layout of the game
     * @param json_key_name is the key name of the score table that we want to scan
     * @return The method returns a HashMap which contains the score information of different kinds of ball
     */
    public HashMap<String,Integer> get_score_increase_decrease_map(JSONObject json,String json_key_name)
    {
        JSONObject score_map = json.getJSONObject(json_key_name);
        int grey_value = score_map.getInt("grey");
        int orange_value = score_map.getInt("orange");
        int blue_value = score_map.getInt("blue");
        int green_value = score_map.getInt("green");
        int yellow_value = score_map.getInt("yellow");

        HashMap<String,Integer> score_map_return = new HashMap<String,Integer>();
        score_map_return.put("grey",grey_value);
        score_map_return.put("orange",orange_value);
        score_map_return.put("blue",blue_value);
        score_map_return.put("green",green_value);
        score_map_return.put("yellow",yellow_value);

        return score_map_return;
    }

    /**
     * Get the information of each level
     * @param level is the level information that we want to read from json file
     * @return The method returns a Level object that contains the information of the level we read from json file.
     */
    public Level get_level_info(JSONObject level)
    {
        String level_layout_path = level.getString("layout");
        char[][] level_layout = new char[18][18];
        ArrayList<Ball> balls = new ArrayList<Ball>();
        ArrayList<Wall> walls = new ArrayList<Wall>();
        ArrayList<Hole> holes = new ArrayList<Hole>();
        ArrayList<Entry> entries = new ArrayList<Entry>();




        try
        {
            BufferedReader br = new BufferedReader(new FileReader(level_layout_path));
            String line;
            int row = 0;

            // 逐行读取文件内容
            while ((line = br.readLine()) != null && row < 18) {
                // 对每一行，逐个字符读取
                for (int col = 0; col < 18; col++) {
                    if (col < line.length()) {
                        // 如果当前列有字符，则将其存入数组
                        char currentChar = line.charAt(col);
                        if (currentChar != ' ') {
                            level_layout[row][col] = currentChar;
                        } else {
                            // 当前列是空格字符，填入空格
                            level_layout[row][col] = 'k';
                        }
                    } else {
                        // 当前行不够 18 个字符，填充空格
                        level_layout[row][col] = 'k';
                    }
                }
                row++;
            }

            // 如果文件行数少于 18 行，填充剩余的空行
            for (int r = row; r < 18; r++) {
                for (int c = 0; c < 18; c++) {
                    level_layout[r][c] = 'k';  // 填充空格
                }
            }

            br.close(); // 关闭文件



        } catch (IOException e) {
            e.printStackTrace();
        }

        //接下来，我们需要读取level_layout,把对应的游戏元素存到对应的ArrayList中
        for(int row = 0; row < 18; row = row +1)
        {
            for(int column = 0;column < 18; column = column + 1)
            {
                int x = column * CELLSIZE;
                int y = row * CELLSIZE + TOPBAR;
                if(level_layout[row][column] == 'B')
                {
                    column = column + 1;
                    if(level_layout[row][column] == '0')
                    {
                        Ball ball = new Ball(x,y,0,ballImage_grey,true,false);
                        balls.add(ball);
                    }
                    else if(level_layout[row][column] == '1')
                    {
                        Ball ball = new Ball(x,y,1,ballImage_orange,true,false);
                        balls.add(ball);
                    }
                    else if(level_layout[row][column] == '2')
                    {
                        Ball ball = new Ball(x,y,2,ballImage_blue,true,false);
                        balls.add(ball);
                    }
                    else if(level_layout[row][column] == '3')
                    {
                        Ball ball = new Ball(x,y,3,ballImage_green,true,false);
                        balls.add(ball);
                    }
                    else if(level_layout[row][column] == '4')
                    {
                        Ball ball = new Ball(x,y,4,ballImage_yellow,true,false);
                        balls.add(ball);
                    }
                }
                else if(level_layout[row][column] == 'H')
                {
                    column = column + 1;
                    if(level_layout[row][column] == '0')
                    {
                        Hole hole = new Hole(x,y,0);
                        holes.add(hole);

                    }
                    else if(level_layout[row][column] == '1')
                    {
                        Hole hole = new Hole(x,y,1);
                        holes.add(hole);
                    }
                    else if(level_layout[row][column] == '2')
                    {
                        Hole hole = new Hole(x,y,2);
                        holes.add(hole);
                    }
                    else if(level_layout[row][column] == '3')
                    {
                        Hole hole = new Hole(x,y,3);
                        holes.add(hole);
                    }
                    else if(level_layout[row][column] == '4')
                    {
                        Hole hole = new Hole(x,y,4);
                        holes.add(hole);
                    }
                }
                else if(level_layout[row][column] == 'X')
                {
                    Wall wall = new Wall(x,y,0);
                    walls.add(wall);
                }
                else if(level_layout[row][column] == '1')
                {
                    Wall wall = new Wall(x,y,1);
                    walls.add(wall);
                }
                else if(level_layout[row][column] == '2')
                {
                    Wall wall = new Wall(x,y,2);
                    walls.add(wall);
                }
                else if(level_layout[row][column] == '3')
                {
                    Wall wall = new Wall(x,y,3);
                    walls.add(wall);
                }
                else if(level_layout[row][column] == '4')
                {
                    Wall wall = new Wall(x,y,4);
                    walls.add(wall);
                }
                else if(level_layout[row][column] == 'S')
                {
                    Entry entry = new Entry(x,y);
                    entries.add(entry);
                }
            }
        }

        //现在读取level中其他的信息
        int time = level.getInt("time");
        int spawn_interval = level.getInt("spawn_interval");
        float score_increase_modifier = level.getFloat("score_increase_from_hole_capture_modifier");
        float score_decrease_modifier = level.getFloat("score_decrease_from_wrong_hole_modifier");

        //把json文件中的小球给读取出来，并且按顺序加入列表中，这里的小球最大的特点是，is-release是false的
        JSONArray balls_json= level.getJSONArray("balls");
        for(int i = 0; i < balls_json.size();i = i + 1)
        {
            if(balls_json.getString(i).equals("grey"))
            {
                Ball ball = new Ball(0,0,0,ballImage_grey,false,false);
                balls.add(ball);
            }
            else if(balls_json.getString(i).equals("orange"))
            {
                Ball ball = new Ball(0,0,1,ballImage_orange,false,false);
                balls.add(ball);
            }
            else if(balls_json.getString(i).equals("blue"))
            {
                Ball ball = new Ball(0,0,2,ballImage_blue,false,false);
                balls.add(ball);
            }
            else if(balls_json.getString(i).equals("green"))
            {
                Ball ball = new Ball(0,0,3,ballImage_green,false,false);
                balls.add(ball);
            }else if(balls_json.getString(i).equals("yellow"))
            {
                Ball ball = new Ball(0,0,4,ballImage_yellow,false,false);
                balls.add(ball);
            }
        }

        Level level_return = new Level(time,spawn_interval,score_increase_modifier,score_decrease_modifier,balls,walls,holes,entries);
        return level_return;
    }

    /**
     * start the game
     *
     */
    public static void main(String[] args) {
        PApplet.main("inkball.App");
    }

}
