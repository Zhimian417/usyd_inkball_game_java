package inkball;

import processing.core.PImage;
import processing.core.PVector;
import processing.core.PApplet;
import java.util.*;

/**
 * The Ball class represents a ball object in the Inkball game. It includes properties
 * such as position, color, velocity, release state, and absorption state. The Ball class
 * is responsible for handling ball movement, collision detection, and interactions
 * with other game elements like walls, lines, and holes.
 * @author Zhimian Zhang
 * @version 1.0
 * @since 2024-10-25
 */
public class Ball extends GameElement{

    //Declaring the variable for the class
    private int colour;
    private PImage ball_image;
    private boolean is_release;
    private boolean is_absorb;
    private float v_x;
    private float v_y;
    private float x_origin;
    private float y_origin;
    private float x_certer_origin;
    private float y_center_origin;
    private float topbar_x;
    private float topbar_y;
    private boolean is_release_origin;
    private boolean is_absorb_origin;

    /**
     * This is the construct method of the class
     * @param x is the x position of the ball (The coordinate of left corner).
     * @param y is the y position of the ball (The coordinate of right corner).
     * @param colour represents the colour of the ball. It ranges from 0-4.
     * @param ball_image is the image the ball correspond to.
     * @param is_release is the release state of the ball. If it is true, it means that the ball has been released successfully.
     * @param is_absorb is the absorb state of the ball. If it is true, it means that the ball has been absorbed successfully.
     */
    public Ball(float x, float y, int colour, PImage ball_image, boolean is_release, boolean is_absorb)
    {
        super(x,y,x + 16,y+16);
        this.colour = colour;
        this.ball_image = ball_image;
        this.is_release = is_release;
        this.is_absorb = is_absorb;
        this.v_x = 0;
        this.v_y = 0;
        this.x_origin = x;
        this.y_origin = y;
        this.x_certer_origin = x_origin;
        this.y_center_origin = y_origin;
        this.topbar_x = 0;
        this.topbar_y = 0;
        this.is_release_origin = is_release;
        this.is_absorb_origin = is_absorb;
    }


    /**
     * The method return the x coordinate of the ball when the ball in topbar
     * @return  It is the x-coordinate of the ball in topbar
     */
    public float getTopbarX()
    {
        return this.topbar_x;
    }

    /**
     * The method return the y coordinate of the ball when the ball in topbar
     * @return It is the y-coordinate of the ball in topbar
     */
    public float getTopBarY()
    {
        return this.topbar_y;
    }

    /**
     * Set the x coordinate for the ball displayed in topbar.
     * @param topbar_x is the x coordinate that we want to assign to the ball.
     */
    public void set_topbar_x(float topbar_x)
    {
        this.topbar_x =  topbar_x;
    }

    /**
     * Set the y coordinate for the ball displayed in topbar.
     * @param topbar_y is the y coordinate that we want to assign to the ball.
     */
    public void set_topbar_y(float topbar_y)
    {
        this.topbar_y = topbar_y;
    }

    /**
     * The method is to give the balls that are released from spawner initial position and velocity.
     * @param x The x coordinate of the spawner
     * @param y The y coordinate of the spawner
     * @param v_x The initial velocity in x axi.
     * @param v_y The initial velocity in y axi.
     */
    public void set_coordinate_for_spawner_ball(float x,float y, float v_x,float v_y)
    {
        this.setX(x);
        this.setY(y);
        this.setCenter_x(x + 16);
        this.setCenter_y(y + 16);
        this.x_origin = x;
        this.y_origin = y;
        this.x_certer_origin = x + 16;
        this.y_center_origin = y + 16;
        set_v_x(v_x);
        set_v_y(v_y);
    }

    /**
     * Get the colour of the ball.
     * @return The return value is a number ranging from 0-4, which represents corresponding colour.
     */
    public int getColour() {
        return this.colour;
    }

    /**
     * Set the colour for the ball
     * @param colour is the colour that we want to assign to the ball, ranging from 0-4.
     */
    public void setColour(int colour)
    {
        this.colour = colour;
    }

    /**
     * Set the release state for the ball.
     * @param is_release is the state that we want to assign to the ball. It is a boolean.
     */
    public void set_is_release(boolean is_release)
    {
        this.is_release = is_release;
    }

    /**
     * Get the release state of the ball
     * @return The return value of the method is a boolean, which represent whether the ball has been released.
     */
    public boolean get_is_release()
    {
        return this.is_release;
    }

    /**
     * Get the velocity of the ball in x axi.
     * @return The return value is a float, which represents the velocity of the ball in x axi.
     */
    public float get_v_x() {
        return this.v_x;
    }

    /**
     * Get the velocity of the ball in y axi.
     * @return The return value is a float, which represents the velocity of the ball in y axi.
     */
    public float get_v_y() {
        return this.v_y;
    }

    /**
     * Set the velocity of the ball in x axi.
     * @param v_x is the velocity we want to assign to the ball in x axi. It is a float.
     */
    public void set_v_x(float v_x) {
        this.v_x = v_x;
    }

    /**
     * Set the velocity of the ball in x axi.
     * @param v_y is the velocity we want to assign to the ball in x axi. It is a float.
     */
    public void set_v_y(float v_y) {
        this.v_y = v_y;
    }

    /**
     * Get the release state of the ball
     * @return The return value of the method is a boolean, which represents the release state of the ball
     */
    public boolean get_is_absorb()
    {
        return this.is_absorb;
    }

    /**
     * Set the absorb state for the ball.
     * @param is_absorb is the absorb state that we want to assign to the current ball.
     */
    public void set_is_absorb(boolean is_absorb)
    {
        this.is_absorb = is_absorb;
    }

    /**
     * Reset the ball_state when we Press r to restart the current level
     */
    public void reset_ball_state()
    {
        this.setX(this.x_origin);
        this.setY(this.y_origin);
        this.setCenter_x(this.x_certer_origin);
        this.setCenter_y(this.y_center_origin);
        this.set_is_release(this.is_release_origin);
        this.set_is_absorb(this.is_absorb_origin);
        this.set_v_x(0);
        this.set_v_y(0);
    }

    /**
     * The method is used to check whether current ball hit the edge of window
     */
    public void check_collision_window()
    {
        //当小球接近左边界的时候
        if(this.getCenter_x() <= 16)
        {
            this.v_x = -this.v_x;
        }

        //当小球接近右边界的时候
        if(this.getCenter_x() >= 560)
        {
            this.v_x = -this.v_x;
        }

        //当小球接近上边界的时候
        if(this.getCenter_y() <= 80)
        {
            this.v_y = -this.v_y;
        }

        //当小球接近下边界的时候
        if(this.getCenter_y() >= 624)
        {
            this.v_y = -this.v_y;
        }
    }

    /**
    * The method is used to check whether current ball hit the edge of the wall
    * and do some operation for the wall and current ball.
     */
    public void check_collision_wall(ArrayList<Wall> wall_list)
    {
        for (Wall wall : wall_list) {
            if(!wall.getBreakState()) {  // 墙体未破坏时进行检测
                float wallCenterX = wall.getCenter_x();
                int wallHalfWidth = 16;
                float ballCenterX = this.getCenter_x();
                float wallCenterY = wall.getCenter_y();
                float ballCenterY = this.getCenter_y();
                int wallHalfHeight = 16;

                float closestX = Math.max(wallCenterX - wallHalfWidth,
                        Math.min(ballCenterX, wallCenterX + wallHalfWidth));
                float closestY = Math.max(wallCenterY - wallHalfHeight,
                        Math.min(ballCenterY, wallCenterY + wallHalfHeight));

                // 检测是否发生碰撞
                if ((this.getCenter_x() - closestX) * (this.getCenter_x() - closestX)
                        + (this.getCenter_y() - closestY) * (this.getCenter_y() - closestY) <= 16 * 16)
                {
                    // 反转速度并处理穿透
                    if (Math.abs(ballCenterX - closestX) > Math.abs(ballCenterY - closestY)) {
                        this.v_x = -this.v_x; // 横向碰撞，反转 x 速度

                        // 确保小球移动到墙壁外部，避免下一帧再次碰撞
                        if(this.v_x > 0) {
                            this.setX(this.getX() + (16 - Math.abs(ballCenterX - closestX)));
                        } else {
                            this.setX(this.getX() - (16 - Math.abs(ballCenterX - closestX)));
                        }
                        this.setCenter_x(this.getX() + 16);  // 更新中心位置

                    } else {
                        this.v_y = -this.v_y; // 纵向碰撞，反转 y 速度

                        // 确保小球移动到墙壁外部
                        if(this.v_y > 0) {
                            this.setY(this.getY() + (16 - Math.abs(ballCenterY - closestY)));
                        } else {
                            this.setY(this.getY() - (16 - Math.abs(ballCenterY - closestY)));
                        }
                        this.setCenter_y(this.getY() + 16);  // 更新中心位置
                    }

                    // 确保小球只在颜色匹配时破坏墙壁
                    int colour_wall = wall.getColour();
                    if (colour_wall != 0) {
                        this.setColour(colour_wall);
                    }

                    // 确保只有颜色匹配或小球为灰色时才破坏墙壁
                    if(this.getColour() == wall.getColour() || wall.getColour() == 0) {
                        wall.record_collision();
                    }

                    // 确保在处理碰撞后直接返回，避免多次处理
                    return;
                }
            }
        }
    }

    /**
    * The method is used to check whether current ball hit line
     */
    public void check_collision_line(ArrayList<Line> line_list)
    {
        for (Line line : line_list)
        {
            // Get points for each segment in the line
            if (line.get_is_disappear() == false)
            {
                ArrayList<PVector> points = line.getPoints();
                for (int i = 0; i < points.size() - 1; i++) {
                    PVector ballPos = new PVector(this.getCenter_x(), this.getCenter_y());
                    PVector velocity = new PVector(this.v_x, this.v_y);
                    PVector p1 = points.get(i);
                    PVector p2 = points.get(i + 1);

                    // Check if the ball is within collision distance of the line segment
                    PVector ballPosWithVelocity = PVector.add(ballPos, velocity);
                    boolean isColliding = PVector.dist(p1, ballPosWithVelocity) + PVector.dist(p2, ballPosWithVelocity) <= PVector.dist(p1, p2) + 16;

                    if (isColliding) { // If collision detected
                        // Calculate the two perpendicular normal vectors for the line segment
                        int dx = (int) (p2.x - p1.x);
                        int dy = (int) (p2.y - p1.y);
                        PVector n1 = new PVector(-dy, dx);
                        PVector n2 = new PVector(dy, -dx);

                        // Determine the correct normal vector
                        PVector lineMidpoint = PVector.add(p1, p2).mult(0.5f);
                        PVector ballToMidpoint = PVector.sub(ballPos, lineMidpoint);

                        PVector chosenNormal;
                        if (ballToMidpoint.dot(n1) > 0) {
                            chosenNormal = n1.copy().normalize();
                        } else {
                            chosenNormal = n2.copy().normalize();
                        }

                        // Reflect the velocity vector over the chosen normal vector
                        PVector reflectedVelocity = PVector.sub(velocity, PVector.mult(chosenNormal, 2 * velocity.dot(chosenNormal)));

                        // Normalize reflected velocity to original speed to ensure speed is maintained
                        reflectedVelocity.normalize().mult(velocity.mag());

                        // Update the ball's velocity with the reflected velocity, keeping it as floats
                        this.v_x = reflectedVelocity.x;
                        this.v_y = reflectedVelocity.y;

                        // Apply a small displacement to avoid sticking to the line
                        PVector offset = chosenNormal.mult(1);  // Adjust the multiplier as needed

                        this.setX(this.getX() + offset.x);
                        this.setY(this.getY() + offset.y);
                        this.setCenter_x(this.getX() + 16);
                        this.setCenter_y(this.getY() + 16);


                        //改变当前line的现实状态
                        line.set_is_disappear(true);

                        return; // Exit after first collision is resolved
                    }
                }

            }

        }

    }

    /**
    * The method is used to check whether the current ball hit the hole
    *and corresponding operation.
     */
    public void check_collision_hole(ArrayList<Hole> hole_list,Score score,HashMap<String,Integer> score_increase,HashMap<String,Integer> score_decrease,ArrayList<Ball> ball_list,ArrayList<Ball> fail_ball_list)
    {
        for (Hole hole : hole_list)
        {
            float hole_center_x = hole.getCenter_x();
            float hole_center_y = hole.getCenter_y();
            float ball_center_x = this.getCenter_x();
            float ball_center_y = this.getCenter_y();
            int hole_colour = hole.get_colour();
            int ball_colour = this.getColour();

            // 计算小球中心到洞中心的距离
            float distanceSquared = (ball_center_x - hole_center_x) * (ball_center_x - hole_center_x)
                    + (ball_center_y - hole_center_y) * (ball_center_y - hole_center_y);

            // 使用小球和洞的半径之和作为判定条件
            float combinedRadius = 16 + 32;  // 假设小球半径为16，洞半径为32
            if (distanceSquared <= combinedRadius * combinedRadius)
            {
                //小球与洞口发生碰转成功的情况
                if(ball_colour == 0 || hole_colour == 0 || ball_colour == hole_colour)
                {
                    this.set_is_absorb(true);
                    score_calculation(score,ball_colour,hole_colour,score_increase,score_decrease);
                    return;
                }
                else
                {
                    this.set_is_release(false);
                    score_calculation(score,ball_colour,hole_colour,score_increase,score_decrease);
                    fail_ball_list.add(this);
                    return;
                }

            }
        }
    }

    /**
     * The method is used to calculate the score after current ball hit a hole
     */
    public void score_calculation(Score score,int ball_colour,int hole_colour,HashMap<String,Integer> score_increase,HashMap<String,Integer> score_decrease)
    {
        if (ball_colour == hole_colour || ball_colour == 0 || hole_colour == 0 )
        {
            //加分操作
            if(ball_colour == 0)
            {
                int score_ball = score_increase.get("grey");
                score.add_score(score_ball);
            }
            else if(ball_colour == 1)
            {
                int score_ball = score_increase.get("orange");
                score.add_score(score_ball);
            }
            else if(ball_colour == 2)
            {
                int score_ball = score_increase.get("blue");
                score.add_score(score_ball);
            }
            else if(ball_colour == 3)
            {
                int score_ball = score_increase.get("green");
                score.add_score(score_ball);
            }
            else if(ball_colour == 4)
            {
                int score_ball = score_increase.get("yellow");
                score.add_score(score_ball);
            }
        }
        else//减分操作
        {
            if(ball_colour == 1)
            {
                int score_ball = score_decrease.get("orange");
                score.sub_score(score_ball);
            }
            else if(ball_colour == 2)
            {
                int score_ball = score_decrease.get("blue");
                score.sub_score(score_ball);
            }
            else if(ball_colour == 3)
            {
                int score_ball = score_decrease.get("green");
                score.sub_score(score_ball);
            }
            else if(ball_colour == 4)
            {
                int score_ball = score_decrease.get("yellow");
                score.sub_score(score_ball);
            }
        }
    }

    /**
     * Core method of the class. It manages the movement and collision check with other game element
     * @param wall_list is a list contains the wall that we want to check collision
     * @param line_list is a list contains the line that we want to check collision
     * @param hole_list is a list contains the hole that we want to check collision
     * @param score is the score object of the game. We will operate it to update our score in the game.
     * @param score_increase is a map that contains the score table when we want to add score
     * @param score_decrease is a map that contains the score table when we want to subtract score
     * @param fail_ball_list  is a list that contains the ball that we want to change order in current level ball list.
     */
    public void move(ArrayList<Wall> wall_list,ArrayList<Line> line_list,ArrayList<Hole> hole_list,Score score,HashMap<String,Integer> score_increase,HashMap<String,Integer> score_decrease,ArrayList<Ball> ball_list,ArrayList<Ball> fail_ball_list)
    {
        this.check_collision_window();
        this.check_collision_wall(wall_list);
        this.check_collision_line(line_list);
        this.check_collision_hole(hole_list,score,score_increase,score_decrease,ball_list,fail_ball_list);


        this.setX(this.getX() + get_v_x());
        this.setY(this.getY() + get_v_y());
        this.setCenter_x(this.getCenter_x() + this.get_v_x());
        this.setCenter_y(this.getCenter_y() + this.get_v_y());
    }


}


