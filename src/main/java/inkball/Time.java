package inkball;

/**
 * The Time class manages time-related mechanics within the game, particularly handling countdowns
 * and level time limits.
 *
 */
public class Time implements Timer{
    private int time;  // remaining time, displayed in topbar
    private boolean isRunning;  // Determining whether count down the time
    private int frameCounter;  //Used to update the remaining time
    private int time_record; //Used to reset the time

    /**
     * Construct method
     * @param timeLimit is the maximum time for level pass
     */
    public Time(int timeLimit) {
        this.time = timeLimit;
        this.isRunning = false;
        this.frameCounter = 0;
        this.time_record = timeLimit;
    }

    /**
     * Set the time
     * @param time is the maximum time of the level that we want to assign to the time object
     */
    public void set_time(int time)
    {
        this.time = time;
    }

    /**
     * Start to count down
     */
    // Start to count down
    public void start() {
        this.isRunning = true;
    }

    /**
     * Stop counting down
     */
    public void stop() {
        this.isRunning = false;
    }

    /**
     * Update the timer. Count down
     */
    public void update() {
        if (isRunning && time > 0) {
            frameCounter++;
            if (frameCounter >= 30) {  // 30帧相当于1秒
                time--;
                frameCounter = 0;  // 重置帧计数器
            }
        }
    }

    /**
     * Get the current value of the timer
     * @return Return value is a float, representing the current value of the timer
     */
    public float getTime()
    {
        return this.time;
    }

    /**
     * Check whether or not the remaining time is used uo
     * @return If return false, meaning that the time doesn't use up. If return true, meaning that the time use up.
     */
    public boolean isTimeUp()
    {
        return this.time <= 0;
    }

    /**
     * Reset the time when current level fail
     */
    public void reset_time()
    {
        this.time = this.time_record;
        this.isRunning = false;
        this.frameCounter = 0;
    }

    public int get_time_record()
    {
        return this.time_record;
    }


}
