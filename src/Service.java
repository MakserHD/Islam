public class Service {

    private String title;
    private double price;
    private int timeInMinutes;
    private boolean isExpensive;

    public Service() {
        this.title = "Checkup";
        this.price = 20.0;
        this.timeInMinutes = 15;
        this.isExpensive = false;
    }

    public Service(String title, double price, int timeInMinutes) {
        this.title = title;
        this.price = price;
        this.timeInMinutes = timeInMinutes;

        if (price > 100) {
            this.isExpensive = true;
        } else {
            this.isExpensive = false;
        }
    }

    public void makeDiscount() {
        this.price = this.price / 2;
        System.out.println("Price cut in half! New price: " + this.price);
    }

    public void checkPrice() {
        if (this.isExpensive) {
            System.out.println("This service is expensive.");
        } else {
            System.out.println("This service is cheap.");
        }
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getTimeInMinutes() { return timeInMinutes; }
    public void setTimeInMinutes(int timeInMinutes) { this.timeInMinutes = timeInMinutes; }

    public boolean isExpensive() { return isExpensive; }
    public void setExpensive(boolean expensive) { isExpensive = expensive; }

    @Override
    public String toString() {
        return "Service: " + title + " costs " + price + "$";
    }
}