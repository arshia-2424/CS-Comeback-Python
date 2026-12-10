public class Person {

    private int height;
    private int age;
    private boolean gender;

    public Person(int height, int age, boolean gender) {
        this.height = height;
        this.age = age;
        this.gender = gender;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean getGender() {
        return gender;
    }

    public void setGender(boolean gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "Height: " + height + " cm"
            + ", Age: " + age
            + ", Gender: " + (gender ? "Male" : "Female");
    }
}