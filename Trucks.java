public class Trucks implements Vehicle {

        private String type;
        private int week;
        private final double WEEKLY_RATE = 500.0;

        public Trucks(String type, int week) {
            this.type = type;
            this.week = week;
        }

        @Override
        public double calculateRentalCost() {
            return week * WEEKLY_RATE;
        }

        @Override
        public void displayDetails() {
            System.out.println("\nTruck Type: " + type);
            System.out.println("Weekly Rental Rate: $" + WEEKLY_RATE);
            System.out.println("Rental Cost: $" + calculateRentalCost());
        }
    }