package inkball;

/**
 * The class spawnBallTimer is created to implement the function of releasing ball when spawn interval time
 * reach 0
 */
public class SpawnBallTimer implements Timer{
    private float spawn_interval_time;
    private float spawn_interval_time_record;
    private int frameCount;

    /**
     * Construct method of the class
     * @param spawn_interval_time is the interval time that we want to assign to the timer
     */
    public SpawnBallTimer(float spawn_interval_time)
    {
        this.spawn_interval_time = spawn_interval_time;
        this.spawn_interval_time_record = spawn_interval_time;
        frameCount = 0;
    }

    /**
     * Update the timer each 2 frame
     */
    public void update()
    {
        frameCount = frameCount + 1;
        if(frameCount % 3 == 0)
        {
            spawn_interval_time -= 0.1;
            if(Math.abs(spawn_interval_time) < 0.0001)
            {
                spawn_interval_time = spawn_interval_time_record;
            }
        }
    }

    /**
     * Get the time the timer show now
     * @return
     */
    public float getTime()
    {
        return this.spawn_interval_time;
    }

    /**
     * Reset the time when restart level or game.
     */
    public void reset_time()
    {
        spawn_interval_time = spawn_interval_time_record;
    }



}
