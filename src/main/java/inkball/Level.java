package inkball;
import java.util.*;

/**
 * The Level class can represent level object. Each level object contains all basic information
 * like gameelement layout, spawn interval time and time and so on. The information ensure the game
 * run expectedly. Attribute time set a time limitation for level pass. Variable Spawn interval time set
 * set the time for ball release. Increase and decrease modifier contribute to score calculation.
 * @author Zhimian Zhang
 * @version 1.0
 * @since 2024-10-25
 */
public class Level {
    private int time;
    private int spawn_interval;
    private float increase_modifier;
    private float decrease_modifier;
    private ArrayList<Ball> balls;
    private ArrayList<Wall> walls;
    private ArrayList<Hole> holes;
    private ArrayList<Entry> entries;

    /**
     * Construct method of Level class
     * @param time is the time that we want to assign to the level object
     * @param spawn_interval is the time refers to the interval two ball are released.
     * @param increase_modifier is the modifier that will multiply with ball's score when adding score
     * @param decrease_modifier is the modifier that will multiply with ball's score when subtracting score
     * @param balls are ball list the level contains
     * @param walls are wall list the level contains
     * @param holes are hole list the level contains
     * @param entries are spawner list the level contains
     */
    public Level(int time,int spawn_interval,
                 float increase_modifier,float decrease_modifier,
                 ArrayList<Ball> balls,
                 ArrayList<Wall> walls,
                 ArrayList<Hole> holes,
                 ArrayList<Entry> entries)
    {
        this.time = time;
        this.spawn_interval = spawn_interval;
        this.increase_modifier = increase_modifier;
        this.decrease_modifier = decrease_modifier;
        this.balls = balls;
        this.walls = walls;
        this.holes = holes;
        this.entries = entries;
    }

    /**
     * Get the time limitation of current level
     * @return The return value of the level is a int, which is the limitation for success
     */
    public int get_time()
    {
        return this.time;
    }

    /**
     * Get the spawn interval time of the level
     * @return The return value of the level is an int, which is the interval two balls are released.
     */
    public int get_spawn_time()
    {
        return this.spawn_interval;
    }

    /**
     * Get the modifier for increasing score
     * @return The return value of the method is a float, which will be used when balls are caught by hole successfully.
     *
     */
    public float get_increase_modifier()
    {
        return this.increase_modifier;
    }

    /**
     * Get the modifier for decreasing score
     * @return Return value is a float, which will be used when balls are caught by hole wrongly
     */
    public float get_decrease_modifer()
    {
        return this.decrease_modifier;
    }

    /**
     * Get the ball list of the current level
     * @return Return value is a list containing Ball object show in layout and json file
     */
    public ArrayList<Ball> get_balls_list()
    {
        return this.balls;
    }

    public void set_ball_list(ArrayList<Ball> ball_list)
    {
        this.balls = ball_list;
    }

    /**
     * Get the wall list of the current level
     * @return Return value is a list containing Wall objects showed in layout.
     */
    public ArrayList<Wall> get_walls_list()
    {
        return this.walls;
    }

    /**
     * Get the hole list of the current level
     * @return Return value is a list containing Hole objects showed in layout.
     */
    public ArrayList<Hole> get_holes_list()
    {
        return this.holes;
    }

    /**
     * Get the entry list of the current level
     * @return Return value is a list containing Spawner objects showed in layout.
     */
    public ArrayList<Entry> get_entries_list()
    {
        return this.entries;
    }

}
