import java.io.Serializable;
import java.util.*;

public abstract class ObjectPlus implements Serializable {

    private static Map<Class<? extends ObjectPlus>, List<ObjectPlus>> allExtents = new HashMap<>();

    public ObjectPlus() {
        Class<? extends ObjectPlus> theClass = this.getClass();
        allExtents.computeIfAbsent(theClass, k -> new ArrayList<>()).add(this);
    }

    public static <T> List<T> getExtent(Class<T> cls) {
        return (List<T>) allExtents.getOrDefault(cls, new ArrayList<>());
    }

    public static void clearExtent(Class<? extends ObjectPlus> cls) {
        allExtents.remove(cls);
    }

    public static Map<Class<? extends ObjectPlus>, List<ObjectPlus>> getAllExtents() {
        return allExtents;
    }

    public static void setAllExtents(Map<Class<? extends ObjectPlus>, List<ObjectPlus>> data) {
        allExtents = data;
    }

    protected void removeFromExtent() {
        Class<? extends ObjectPlus> theClass = this.getClass();
        List<ObjectPlus> list = allExtents.get(theClass);

        if (list != null) {
            list.remove(this);
        }
    }
}