public class ExceptionTypeTest {

    public static void main(String[] args) {
        ExceptionTypeTest test = new ExceptionTypeTest();
        System.out.println(test.getExceptionType());
    }

    public void process() throws Exception {
        throw new Exception("CHECKED EXCEPTION");
        //throw new RuntimeException("UNCHECKED EXCEPTION");
        //System.out.println("No issues");
    }

    public String getExceptionType() {
        try {
            process();
            return "none";
        } catch (RuntimeException e) {
            return "unchecked";
        } catch (Exception e) {
            return "checked";
        }
    }
}