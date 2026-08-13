package inkball;

/**
 * The class is the parent class of class Ball, Hole, Wall, Entry.
 * The class contains the position and center position, which will be used frequently in
 * drawing graph and implementation of physical mechanism. It also contains the getter and setter
 * for all attributes.
 * @author Zhimian Zhang
 * @version 1.0
 * @since 2024-10-25
 */
public class GameElement {
    private float x;
    private float y;
    private float center_x;
    private float center_y;

    /**
     * Construct method of the class.
     * @param x is the x coordinate we want to assign to the object
     * @param y is the y coordinate we want to assign to the object
     * @param center_x is the center coordinate we want to assign to the object in x axi.
     * @param center_y is the center coordinate we want to assign to the object in y axi.
     */
    public GameElement(float x,float y,float center_x,float center_y)
    {
        this.x = x;
        this.y = y;
        this.center_x = center_x;
        this.center_y = center_y;
    }

    /**
     * Set x coordiante for the object
     * @param x is the x coordinate that we want to assign to the object
     */
    public void setX(float x)
    {
        this.x = x;
    }

    /**
     * Get x coordinate for the object
     * @return y is the y coordinate that we want to assign to the object.
     */
    public float getX()
    {
        return this.x;
    }

    /**
     * Set y coordinate for the object
     * @param y is the coordinate that we want to assign to the object.
     */
    public void setY(float y)
    {
        this.y = y;
    }

    /**
     * Get y coordinate for the object
     * @return The return value of the method is a float, which is the y coordinate of the object.
     */
    public float getY()
    {
        return this.y;
    }

    /**
     * Set center coordinate for the object in x axi.
     * @param center_x is the y coordinate of the center that we want to assign to the object in x axi.
     */
    public void setCenter_x(float center_x)
    {
        this.center_x = center_x;
    }

    /**
     * Get x coordinate of center of the object
     * @return The return value of the method is a float, representing the center coordinate of the object in
     * x axi.
     */
    public float getCenter_x() {

        return this.center_x;
    }

    /**
     * Set y coordinate of the center for the object.
     * @param center_y is the center coordinate that we want to assign to the object in y axi. It must be a float
     */
    public void setCenter_y(float center_y)
    {
        this.center_y = center_y;
    }

    /**
     * Get y coordinate of the center of the object
     * @return The return value of the method is a float, representing the y coordinate of the center of the object.
     */
    public float getCenter_y()
    {
        return this.center_y;
    }
}
