import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HotelService service = new HotelService();

        int choice;

        do {
            System.out.println("\n===== STAYVIBE HOTEL MANAGEMENT =====");
            System.out.println("1. Register Hotel");
            System.out.println("2. View Hotels");
            System.out.println("3. Update Hotel");
            System.out.println("4. Delete Hotel");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                    case 3:

                        System.out.print("Enter Hotel ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Hotel Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Location: ");
                        String location = sc.nextLine();

                        System.out.print("Enter Room Category: ");
                        String category = sc.nextLine();

                        System.out.print("Enter Price Per Night: ");
                        double price = Double.parseDouble(sc.nextLine());

                        System.out.print("Enter Available Rooms: ");
                        int rooms = Integer.parseInt(sc.nextLine());

                        Hotel hotel = new Hotel(
                            id, name, location,
                            category, price, rooms
                        );

                        if (choice == 1) {
                            service.registerHotel(hotel);
                        } else {
                            service.updateHotel(hotel);
                        }

                        break;

                    case 2:
                        service.viewHotels();
                        break;

                    case 4:

                        System.out.print("Enter Hotel ID: ");
                        int deleteId = Integer.parseInt(sc.nextLine());

                        service.deleteHotel(deleteId);
                        break;

                    case 5:
                        System.out.println("Thank you for using StayVibe!");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter valid numeric values.");
                choice = 0;
            }

        } while (choice != 5);

        sc.close();
    }
}