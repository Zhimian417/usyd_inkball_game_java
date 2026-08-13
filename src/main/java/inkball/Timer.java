package inkball;

/**
 * The Timer interface provides a contract for managing time-related functionality
 * within the Inkball game. Classes that implement this interface must define
 * methods for updating, retrieving, and resetting time values.
 * @author Zhimian Zhang
 * @version 1.0
 * @since 2024-10-25
 */

public interface Timer {
    /**
     * Update the timer based on game event or setting
     */
    void update();

    /**
     * Get the time the timer show now.
     * @return Return value is a float that will be show on the topbar
     */
    float getTime();

    /**
     * Reset the timer to the original state when restart game or restart level
     */
    void reset_time();
}
