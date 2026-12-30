import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;
import java.util.ArrayList;

public class FileRepository {

    private static final String FILE_NAME = "stayvibe.dat";

    public static void save(ArrayList<Hotel> hotels) {

        try {
            ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(FILE_NAME));

            out.writeObject(hotels);
            out.close();

        } catch (IOException e) {
            System.out.println("Unable to save hotel details.");
        }
    }

    public static ArrayList<Hotel> load() {

        ArrayList<Hotel> hotels = new ArrayList<>();

        try {
            File file = new File(FILE_NAME);

            if (file.exists()) {
                ObjectInputStream in = new ObjectInputStream(
                    new FileInputStream(FILE_NAME));

                hotels = (ArrayList<Hotel>) in.readObject();
                in.close();
            }

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Unable to load hotel details.");
        }

        return hotels;
    }
}