public class One {
    
    static void codeWithNPE() {
        String text = null;
        System.out.println(text.length());
    }

    public static void main(String[] args) {
        codeWithNPE();
    }
}