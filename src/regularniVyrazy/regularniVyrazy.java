package regularniVyrazy;

public class regularniVyrazy {
    public static void main(String[] args) {
        String regex = ".@.";
        String adresa = "a@b";
        if (adresa.matches(regex)){
            System.out.println("stejne");
        }
        else {
            System.out.println("neni stejne");
        }
    }
}