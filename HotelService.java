import java.util.ArrayList;

public class HotelService {

    private ArrayList<Hotel> hotels;

    public HotelService() {
        hotels = FileRepository.load();
    }


    public void registerHotel(Hotel hotel) {

        for (Hotel h : hotels) {
            if (h.getHotelId() == hotel.getHotelId()) {
                System.out.println("Hotel ID already exists.");      //CREATE!!
                return;
            }
        }

        hotels.add(hotel);
        FileRepository.save(hotels);

        System.out.println("Hotel registered successfully.");
    }


    public void viewHotels() {

        if (hotels.isEmpty()) {
            System.out.println("No hotels available.");
            return;
        }                                                            //VIEW/READ!!

        for (Hotel h : hotels) {
            h.display();
        }
    }


    public void updateHotel(Hotel updatedHotel) {

        for (int i = 0; i < hotels.size(); i++) {

            if (hotels.get(i).getHotelId()
                    == updatedHotel.getHotelId()) {                 //UPDATE!!

                hotels.set(i, updatedHotel);
                FileRepository.save(hotels);

                System.out.println("Hotel updated successfully.");
                return;
            }
        }

        System.out.println("Hotel not found.");
    }


    public void deleteHotel(int id) {

        for (Hotel h : hotels) {

            if (h.getHotelId() == id) {                             //CANCEL/DELETE!!

                hotels.remove(h);
                FileRepository.save(hotels);

                System.out.println("Hotel deleted successfully.");
                return;
            }
        }

        System.out.println("Hotel not found.");
    }
}