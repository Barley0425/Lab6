package Lab6.Task4;

public class Four {
    
    public static void main(String[] args) {
        System.out.println(getSeason(1)); //zima
        System.out.println(getSeason(5)); //vesna
        System.out.println(getSeason(8)); //leto
        System.out.println(getSeason(11)); //osen'
        System.out.println(getSeason(-1));
    }

    static String getSeason(int monthNumber) {
        if (monthNumber < 1 || monthNumber > 12) {
            throw new MyException("monthNumber " + monthNumber + " isn't valid");
        }

        if (monthNumber == 12 || monthNumber == 1 || monthNumber == 2) {
            return "winter";
        } else if (monthNumber >= 3 && monthNumber <= 5) {
            return "spring";
        } else if (monthNumber >= 6 && monthNumber <= 8) {
            return "summer";
        } else {
            return "autumn";
        }
    }
}