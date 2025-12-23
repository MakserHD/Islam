public class Pet {

    private String name;
    private String type;
    private int age;
    private boolean isHungry;

    public Pet() {
        this.name = "No Name";
        this.type = "Unknown";
        this.age = 0;
        this.isHungry = true;
    }

    public Pet(String name, String type, int age, boolean isHungry) {
        this.name = name;
        this.type = type;
        this.age = age;
        this.isHungry = isHungry;
    }


    public void feed() {
        this.isHungry = false;
        System.out.println(this.name + " is eating... Nom nom!");
    }

    public void speak() {
        if (this.type.equals("Dog")) {
            System.out.println("Woof woof!");
        } else {
            System.out.println("Meow or some other sound...");
        }
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public boolean isHungry() { return isHungry; }
    public void setHungry(boolean hungry) { isHungry = hungry; }

    @Override
    public String toString() {
        return "Pet info: " + name + " (" + type + "), Age: " + age;
    }
}