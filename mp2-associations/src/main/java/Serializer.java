import java.io.*;
import java.util.List;
import java.util.Map;

public class Serializer {

    private static final String FILE = "dogs.bin";

    public static void saveAll() throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE))) {
            out.writeObject(ObjectPlus.getAllExtents());
        }
    }


    public static void loadAll() throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE))) {
            Map<Class<? extends ObjectPlus>, List<ObjectPlus>> data =
                    (Map<Class<? extends ObjectPlus>, List<ObjectPlus>>) in.readObject();

            ObjectPlus.setAllExtents(data);
        }
    }
}