import java.time.LocalDateTime;
import java.time.Period;
import java.time.temporal.ChronoUnit;

public class Library {
    Book[] books;
    Bookissue[] bookissues = new Bookissue[10000];

    public Library(int noOfBooks) {
        this.books = new Book[noOfBooks];
    }

    public void showBook() {

        for (int i = 0; i < this.books.length; i++) {
            if (this.books[i] != null) {
                System.out.println(this.books[i].bookName);
            }

        }
    }

    public void addBook(int bookNo, String bookName) {
        Book newBook = new Book();
        newBook.bookName = bookName;
        newBook.bookNo = bookNo;

        for (int i = 0; i < this.books.length; i++) {
            if (this.books[i] == null) {
                this.books[i] = newBook;
                break;
            }

        }
    }

    public void issueBook(int issuebookNo, String issueStudentId) {
        Bookissue newBookissue = new Bookissue();
        newBookissue.issuebookNo = issuebookNo;
        newBookissue.issueStudentId = issueStudentId;
        LocalDateTime issueDate = LocalDateTime.now();
        LocalDateTime submitDate = issueDate.plusDays(7);
        newBookissue.issueDate = issueDate;
        newBookissue.submitDate = submitDate;

        for (int i = 0; i < this.bookissues.length; i++) {
            if (this.bookissues[i] == null) {
                this.bookissues[i] = newBookissue;
                break;
            }

        }
    }

    public void showIssueBook() {

        for (int i = 0; i < this.bookissues.length; i++) {
            if (this.bookissues[i] != null) {
                System.out.println("IssueBookNo is " + this.bookissues[i].issuebookNo + " and IssueByStudent is: "
                        + this.bookissues[i].issueStudentId + " IssueDate: " + this.bookissues[i].issueDate
                        + " SubmitDate: " + this.bookissues[i].submitDate);
            }

        }
    }

    public void submittedDate() {

        LocalDateTime currentDate = LocalDateTime.now();
        
        for (Bookissue bookissue : bookissues) {
            if (currentDate.isAfter(bookissue.submitDate) && !bookissue.isSubmitted)
                System.out.println("Detailed difference: " + bookissue);
        }

    }

}
