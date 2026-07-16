public class Main {
    public static void main(String[] args) throws Exception {

        Serializer.loadAll();

        System.out.println("Dogs:");
        for (Dog dog : ObjectPlus.getExtent(Dog.class)) {
            System.out.println(dog);
        }
    }
}