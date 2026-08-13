package inkball;
import processing.core.PApplet; // 导入 PApplet 类，用于绘图
import processing.core.PVector;
import java.util.ArrayList;

/**
 * The class can be used to declare a Line object. A line object contains lots of point, which can be
 * used to collision check and drawing. When a line collides with a ball, it can change the ball's
 * velocity.
 * @author Zhimian Zhang
 * @version 1.0
 * @since 2024-10-25
 */
public class Line {

    ArrayList<PVector> points;
    private boolean is_disappear;

    /**
     * construct method of class Line, initializing the variable that has been declared.
     * @param startX is the x coordinate of the start point of a line object
     * @param startY is the y coordinate of the end point of a line object
     */
    public Line(int startX, int startY) {
        points = new ArrayList<>();
        points.add(new PVector(startX, startY));
        this.is_disappear = false;
    }

    /**
     * Add point to the line object
     * @param x is the x coordinate of the point
     * @param y is the y coordinate of the point
     */
    public void addPoint(int x, int y) {
        points.add(new PVector(x, y));
    }

    /**
     * Set the colour and width of line object and drawing it to the board
     * @param app is the main program of the application
     */
    public void draw(PApplet app) {
        app.stroke(0);          // Set the colour of the line
        app.strokeWeight(10);   // Set the width of the lien
        app.noFill();
        app.beginShape();
        for (PVector point : points) {
            app.vertex(point.x, point.y);
        }
        app.endShape();
    }

    /**
     * Get the points that make up the line
     * @return The return value is a list containing all points of the line object.
     */
    public ArrayList<PVector> getPoints() {
        return this.points;
    }

    /**
     * Get the disappear state of the line
     * @return The return value is a boolean. If the return value is true, the line should disappear.
     * If false, it doesn't disappear
     */
    public boolean get_is_disappear()
    {
        return this.is_disappear;
    }

    /**
     * Set the disappear state of the line
     * @param is_disappear is the disappear state that we want to assign to the line.
     */
    public void set_is_disappear(boolean is_disappear)
    {
        this.is_disappear = is_disappear;
    }

    /**
     * Check whether or not the mouse click the line
     * @param mouseX is the x coordinate of the mouse
     * @param mouseY is the y coordinate of the mouse
     * @return The return value is a boolean. If it is true, it means the mouse click the line
     * @return  if it is false, it means the mouse doesn't click the line
     */
    public boolean isMouseOnLine(int mouseX, int mouseY) {
        // Get the start point and end point of the line
        PVector start = this.getStartPoint();
        PVector end = this.getEndPoint();

        // Calculation the distance between mouse and line
        float distance = distPointToLine(mouseX, mouseY, start.x, start.y, end.x, end.y);

        //Determine whether or not the mouse is on the range of line
        return distance < 5;
    }

    /**
     * Calculate the distance between point to line
     * @param px is the x coordinate of the mouse
     * @param py is the y coordinate of the mouse
     * @param x1 is the x coordinate of start point of a line object
     * @param y1 is the y coordinate of start point of a line object
     * @param x2 is the x coordinate of end point of a line object
     * @param y2 is the y coordinate of end point of a line object
     * @return The return value represent the distance between the position of mouse to a line segment
     */
    private float distPointToLine(float px, float py, float x1, float y1, float x2, float y2)
    {
        float A = px - x1;
        float B = py - y1;
        float C = x2 - x1;
        float D = y2 - y1;

        float dot = A * C + B * D;
        float len_sq = C * C + D * D;
        float param = (len_sq != 0) ? dot / len_sq : -1;

        float xx, yy;

        if (param < 0) {
            xx = x1;
            yy = y1;
        } else if (param > 1) {
            xx = x2;
            yy = y2;
        } else {
            xx = x1 + param * C;
            yy = y1 + param * D;
        }

        float dx = px - xx;
        float dy = py - yy;
        return (float) Math.sqrt(dx * dx + dy * dy);
    }

    /**
     * Get the start point of a line object.
     * @return A PVector object which represents the start point of a line.
     */
    public PVector getStartPoint() {
        // 确保 points 列表不为空
        if (!points.isEmpty()) {
            return points.get(0);  // 返回第一个点作为起点
        }
        return null;  // 如果列表为空，返回 null
    }


    /**
     * Get the start point of a line object.
     * @return A PVector object which represents the start point of a line.
     */
    public PVector getEndPoint() {
        // 确保 points 列表不为空
        if (!points.isEmpty()) {
            return points.get(points.size() - 1);  // 返回最后一个点作为终点
        }
        return null;  // 如果列表为空，返回 null
    }


}
