public class testPoint {

}

class Point {
    // attribute
    double x, y;

    // constructor
    Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // methods
    boolean inUpperHalfPlane() {
        // if (this.y >= 0) {
        // return true;
        // } else {
        // return false;
        // }
        return this.y >= 0;
    }

    boolean isInUpperHalfPlane() {
        return this.y >= 0 && this.x >= 0;

    }
}