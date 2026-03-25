public class Week4TutorialA {
    public static void main(String[] args) {
        Person p1 = new Person("Percy", "Kim", 20, true, true);
        System.out.println(p1);
    }
}

class Person {
    // Attributes (Class Variables)
    String firstName;
    String lastName;
    int age;
    boolean isStudent;
    boolean isMale;

    // Constructor
    Person(String firstName, String lastName, int age, boolean isStudent, boolean isMale) {
        firstName = this.firstName;
        lastName = this.lastName;
        age = this.age;
        isStudent = this.isStudent;
        isMale = this.isMale;

    }

    // Methods
    void isMale() {
        isMale = true;
        System.out.println("Is male? " + isMale);
    }

    void isFemale() {
        isMale = false;
        System.out.println("Is male? " + isMale);

    }

    boolean isAdult() {
        boolean isAdult = age >= 18;
        return isAdult;
        // or can use return age >= 18;
    }

    public String toString() {
        return this.firstName + " " + this.lastName + ", Age: " + this.age + "Is student? " + this.isStudent
                + "Is male? " + this.isMale;

    }

}
