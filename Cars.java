public class Cars implements Vehicle{
        private String model;
        private int days;
        private final double DAILY_RATE = 50.0;

        public Cars(String model, int days) {
            this.model = model;
            this.days = days;
        }
        public double calculateRentalCost() {
            return days * DAILY_RATE;
        }

        public void displayDetails() {
            System.out.println("\nCar Model: " + model);
            System.out.println("Daily Rental Rate: $" + DAILY_RATE);
            System.out.println("Rental Cost: $" + calculateRentalCost());
        }
    }
