public class library {
    public static void main(String[] args) {

        book b1 = new book("Java Basics", "John Smith", 101);

        b1.displayBookDetails();
        System.out.println();

        b1.iBook();
        b1.iBook();
        System.out.println();

        b1.displayBookDetails();
        System.out.println();

        b1.rBook();
        b1.rBook();
    }
}
