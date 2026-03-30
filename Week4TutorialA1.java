class Point {
    double x;
    double y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    boolean inUpperHalfPlane() {
        return this.y >= 0;
    }

    boolean inFirstQuadrant() {
        return this.x > 0 && this.y > 0;
    }

    boolean isInQuadrant(int quadrantNumber) {
        if (quadrantNumber == 1) {
            return this.x > 0 && this.y > 0;
        } else if (quadrantNumber == 2) {
            return this.x < 0 && this.y > 0;
        } else if (quadrantNumber == 3) {
            return this.x < 0 && this.y < 0;
        } else if (quadrantNumber == 4) {
            return this.x > 0 && this.y < 0;
        } else {
            return false;
        }
    }

    double squaredDistance() {
        return this.x * this.x + this.y * this.y;
    }

    public String toString() {
        return "P( " + this.x + "," + this.y + ")";
    }
}

class BunchOfPoints {
    Point[] points;
    int size;

    BunchOfPoints(int n) {
        this.points = new Point[n];

        for (int i = 0; i < this.points.length; i++) {
            this.points[i] = new Point(0, 0);
        }
    }

    Point getPoint(int i) {
        return this.points[i];
    }

    void setPoint(int i, double newX, double newY) {
        this.points[i].x = newX;
        this.points[i].y = newY;
    }

    int numberFurtherThan(double squaredDistance) {
        int count = 0;
        for (Point p : this.points) {
            if (p.squaredDistance() > squaredDistance) {
                count++;
            }
        }
        return count;
    }

}

class TestBunchOfPoints {
    public static void main(String[] args) {
        BunchOfPoints bunch = new BunchOfPoints(10);
        bunch.setPoint(0, 0.5, -12.0);
        bunch.setPoint(1, 5.5, 12.0);
        bunch.setPoint(2, 2.5, -12.0);
        bunch.setPoint(3, 6.5, 12.0);
        bunch.setPoint(4, -10.5, -7.0);
        bunch.setPoint(5, -9.3, 1.9);
        bunch.setPoint(6, 0.5, -4.3);
        bunch.setPoint(7, 2.5, 13.0);
        bunch.setPoint(8, 5.5, -12.0);

        System.out.println(bunch.numberFurtherThan(160.0));
        // Answer: 4
    }
}