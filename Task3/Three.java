public class Three {
    public static void main(String[] args) {
        try {
            throwCheckedException();
        } catch (Exception e) {
            System.out.println("We got an exception: " + e);
        }
    }

    static void throwCheckedException() throws Exception {
        throw new Exception("This exception is CHECKED");
    }
}