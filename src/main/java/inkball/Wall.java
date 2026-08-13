package inkball;
import java.util.*;

/**
 * The class represents a wall object. It inherits the GameElement class, so its position propery is
 * important. Its position information are frequently used to collision check and level success animation.
 * Its colour information is often used to change the property of the ball collided with it.
 * Its break state property can be used to realize extension animation.
 * @author Zhimian Zhang
 * @version 1.0
 * @since 2024-10-25
 */
public class Wall extends GameElement
{

    private int colour;
    private boolean break_state;
    private int collision_times;

    /**
     * Construct method of the class
     * @param x is the x coordinate that we want to assign to a wall object.
     * @param y is the y coordinate that we want to assign to a wall object.
     * @param colour is the colour we want to assign to a wall object.
     */
    public Wall(float x,float y,int colour)
    {
        super(x,y,x+16,y+16);
        this.colour = colour;
        this.break_state = false;
        this.collision_times = 0;
    }

    /**
     * Get the colour of the current wall
     * @return The return value represents the colour of the current wall.
     */
    public int getColour()
    {
        return this.colour;
    }

    /**
     * Update the numbers of collision with correct ball and change the break state
     */
    public void record_collision()
    {
        this.collision_times = this.collision_times + 1;

        if (this.collision_times >= 3)
        {
            this.break_state = true;
        }
    }

    /**
     * Get break state of the current wall
     * @return
     */
    public boolean getBreakState()
    {
        return this.break_state;
    }

    /**
     * Reset the break state and collision number to original state.
     */
    public void resetBreakState()
    {
        this.break_state = false;
        this.collision_times = 0;
    }


}
