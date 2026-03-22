class Square {
    int width;

    Square(int width) {
        this.width = width;
    }

    int getPerimeter() {
        return 4 * this.width;
    }

    boolean isPerimeterGreaterThan(int perimeter) {
        int myPerimeter = this.getPerimeter();
        boolean isGreater = myPerimeter > perimeter;
        return isGreater;
    }
}

class SquareTest {
    public static void main(String[] args) {
        Square sq = new Square(10);
        System.out.println("Perimeter: " + sq.getPerimeter());
        System.out.println("Is perimeter greater than 30? " + sq.isPerimeterGreaterThan(30));
        System.out.println("Is perimeter greater than 40? " + sq.isPerimeterGreaterThan(40));
    }
}
