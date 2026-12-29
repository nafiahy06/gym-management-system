import java.io.*;

public class FileManager {
    private static final String FILE_NAME = "gym.dat";

    public static void save(Gym gym) throws GymException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(gym);   
        } catch (IOException e) {
            throw new GymException("Could not save data: " + e.getMessage());
        }
    }

    public static Gym load() throws GymException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return null;
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            Gym gym = (Gym) in.readObject();
            Gym.restoreTotalMembers(gym.getMembers().size());
            Receptionist.restoreNextPaymentID(gym.getPayments().size() + 1);
            return gym;
        } catch (IOException | ClassNotFoundException e) {
            throw new GymException("Could not read " + FILE_NAME + ": " + e.getMessage());
        }
    }
}
