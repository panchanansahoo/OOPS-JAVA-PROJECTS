
public class Main {

    public static void main(String[] args) {
        Student[] students = new Student[10];
        Student s = new Student();
        s.id = "A1";
        s.firstName = "Panchanan";
        s.lastName = "Sahoo";
        s.roll = 1;

        students[0] = s;
        System.out.println(students[0].firstName);

        Book[] books = new Book[10];
        Book b = new Book();
        b.bookNo = 1;
        b.bookName = "Bengali";

        books[0] = b;
        System.out.println(books[0].bookName);

        Bookissue[] bookissues = new Bookissue[10];
        Bookissue bi = new Bookissue();
        bi.issuebookNo = 1;
        bi.issueStudentId = "A1";

        bookissues[0] = bi;
        System.out.println(bookissues[0].issueStudentId);

        Library l = new Library(50);

        l.addBook(1, "bengali");
        l.addBook(2, "english");
        l.addBook(3, "geography");
        l.addBook(4,"hindi");

        l.showBook();

        l.issueBook(1,"A1");
        l.issueBook(2,"A2");

        l.showIssueBook();

    }
}