package inkball;

/**
 * It is a class represents a spawner object in InkBall game. The most important property of the
 * object is its position, which will release ball.
 * @author Zhimian Zhang
 * @version 1.0
 * @since 2024-10-25
 */
public class Entry extends GameElement{

    public Entry(float x,float y)
    {
        super(x,y,x + 16,y + 16);
    }

}
