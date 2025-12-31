public class Main {
    public static void main(String[] args) {
        BookDAO bookDAO = new BookDAO();
        MemberDAO memberDAO = new MemberDAO();
        BorrowService borrowService = new BorrowService();
        java.util.Scanner sc = new java.util.Scanner(System.in);

        while (true) {
            System.out.println("\n==== Library Menu ====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Add Member");
            System.out.println("4. View Members");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            // ✅ menu choice validation
            if (!sc.hasNextInt()) {
                System.out.println("Please enter number only!");
                sc.next();
                continue;
            }
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    bookDAO.addBook(title, author);
                    break;

                case 2:
                    bookDAO.getAllBooks()
                            .forEach(b -> System.out.println(
                                    b.getId() + " - " + b.getTitle() +
                                            " (" + (b.isAvailable() ? "Available" : "Borrowed") + ")"));
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("Member name: ");
                    String name = sc.nextLine();
                    memberDAO.addMember(name);
                    break;

                case 4:
                    memberDAO.getAllMembers()
                            .forEach(m -> System.out.println(m.getId() + " - " + m.getName()));
                    break;

                case 5:
                    System.out.print("Book ID: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Book ID must be a number!");
                        sc.next();
                        break;
                    }
                    int bookId = sc.nextInt();

                    System.out.print("Member ID: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Member ID must be a number!");
                        sc.next();
                        break;
                    }
                    int memId = sc.nextInt();

                    borrowService.borrowBook(bookId, memId);
                    break;

                case 6:
                    System.out.print("Book ID: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Book ID must be a number!");
                        sc.next();
                        break;
                    }
                    borrowService.returnBook(sc.nextInt());
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
