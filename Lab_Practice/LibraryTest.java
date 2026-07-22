public class LibraryTest {
    public static void main(String[] args) {
        Library li = new Library();
        Library li2 = new Library("111", "ABOOK", "win", 500.0, 3);

        System.out.println(li.getDetail());
        System.out.println(li2.getDetail());

        li2.borrow();
        li2.borrow();
        System.out.println(li2.getDetail());
        li2.borrow();
        System.out.println(li2.getDetail());
        li2.borrow();
        System.out.println(li2.getDetail());

        li2.updatePrice(1000);
        System.out.println(li2.getDetail());

        li2.returnBook();
        System.out.println(li2.getDetail());

        System.out.println(li2.toString());
    }
}
