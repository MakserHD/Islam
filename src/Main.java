public class Main {
  public static void main(String[] args) {

    System.out.println("--- PET ---");
    Pet myDog = new Pet("Riccy", "Dog", 2, true);
    System.out.println(myDog.toString());

    myDog.speak();
    myDog.feed();

    System.out.println("\n--- VET ---");
    Vet doctor = new Vet();
    doctor.setSurname("Islam");

    doctor.sayHello();
    doctor.giveBonus();
    System.out.println(doctor.toString());

    System.out.println("\n--- SERVICE ---");
    Service shot = new Service("Vaccine", 120.0, 5);

    System.out.println(shot.toString());
    shot.checkPrice();
    shot.makeDiscount();
  }
}