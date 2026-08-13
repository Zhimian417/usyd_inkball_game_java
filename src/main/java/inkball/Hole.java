package inkball;

/**
 * The class can represents a hole object. Its position properties can be used to collision check with
 * ball and its colour property can be applied to score calculation.
 * @author Zhimian Zhang
 * @version 1.0
 * @since 2024-10-25
 */
public class Hole extends GameElement
{
    private int colour;

    /**
     * construct method of Hole class
     * @param x is the x coordinate that we want to assign to a hole object.
     * @param y is the y coordinate that we want to assign to a hole object.
     * @param colour is the colour we want to assign to a hole object.
     */
    public Hole(float x,float y,int colour)
    {
        super(x,y,x+32,y+32);
        this.colour = colour;
    }

    /**
     * Get the colour of the current hole.
     * @return The return value of the method is a num that represents corresponding colour.
     */
    public int get_colour()
    {
        return this.colour;
    }

}
