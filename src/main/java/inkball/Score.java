package inkball;
import java.util.*;

/**
 * The Score class can be instantiated to score object. The object will be used across all game. The
 * task of the score object is to record Score player get. It will be used when hole collided with
 * hole and a level is pass with remaining time. The class is the foundation part of the score calculation
 * system.
 * @author Zhimian Zhang
 * @version 1.0
 * @since 2024-10-25
 *
 */
public class Score {
    private float score_all;
    private float current_increase_modifier;
    private float current_decrease_modifier;


    /**
     * Construct method of Score class
     */
    public Score()
    {
        this.score_all = 0;
        this.current_increase_modifier = 0;
        this.current_decrease_modifier = 0;
    }

    /**
     * Increase the score when ball is caught successfully
     * @param score_ball is the score of the ball when increasing score
     */
    public void add_score(float score_ball)
    {
        this.score_all = this.score_all + score_ball * this.current_increase_modifier;
    }

    /**
     * Decrease the score when ball is caught wrongly
     * @param score_ball is the score of the vall when decreasing score
     */
    public void sub_score(int score_ball)
    {//执行剪分操作
        this.score_all = this.score_all - score_ball * this.current_decrease_modifier;
    }

    /**
     * Set the increase and decrease modifier for the class
     * @param current_increase_modifier is the modifier when increasing score
     * @param current_decrease_modifier is the mofifier when decreasing score
     */
    public void set_modifier(float current_increase_modifier,float current_decrease_modifier)
    {
        this.current_increase_modifier = current_increase_modifier;
        this.current_decrease_modifier = current_decrease_modifier;
    }

    /**
     * Get the score player has gotten until now
     * @return Return value is a flaot which represents the score player has gotten.
     */
    //Get the total point
    public float get_score_all()
    {
        return this.score_all;
    }

    /**
     * Changee the total score
     * @param score_reset
     */
    //Set the total point
    public void set_score_all(float score_reset) //修改总得分
    {
        this.score_all = score_reset;
    }

    public float get_current_increase_modifier()
    {
        return this.current_increase_modifier;
    }

    public float get_current_decrease_modifier()
    {
        return this.current_decrease_modifier;
    }

}
