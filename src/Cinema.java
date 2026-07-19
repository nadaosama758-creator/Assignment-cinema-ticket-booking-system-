import java.util.Scanner;
import java.util.Locale;
public class Cinema {
    public static void initializeSeats (char[][] seats){
        for (int r = 0; r < seats.length; r++) {
            for (int c = 0; c < seats[r].length; c++) {
                seats[r][c]='O';
            }}
    }
    public static void displaySeats(char[][] seats){
        for (int r = 0; r < seats.length; r++) {
            for (int c = 0; c < seats[r].length; c++) {
                System.out.print(seats[r][c]);
            }
            System.out.println();
        }
    }
    public static void bookSeat(char[][] seats, Scanner input){
        int seatNumber;
        System.out.print("Enter the number of seat : ");
        seatNumber=input.nextInt();
        int row =seatNumber/10;
        int col=seatNumber%10;
        if (row < 1 || row > seats.length || col < 1 || col > seats[0].length) {
            System.out.println("Invalid seat");
        }
        else {
            if (seats[row-1][col-1] == 'X') {
                System.out.println("Seat already booked");
            }
            else {
                seats[row-1][col-1] = 'X';
                System.out.println("Booking Successful");
            }
            System.out.println();
        }
        seats[row - 1][col - 1] = 'X';
        System.out.println("Booking Successful");
        checkAlmostFull(seats);
    }
    public static void cancelBooking(char[][] seats, Scanner input) {
        int seatNumber;
        System.out.print("Enter the number of seat");
        seatNumber = input.nextInt();
        int row = seatNumber / 10;
        int col = seatNumber % 10;
        if (row < 1 || row > seats.length || col < 1 || col > seats[0].length) {
            System.out.println("Invalid seat");}
        else{
                if (seats[row - 1][col - 1] == 'O') {
                    System.out.println("Seat isn't booked");
                }
                else {
                    seats[row - 1][col - 1] = 'O';
                    System.out.println("Cancle");
                }
            }
        }
        public static void showMovies (String[]movieNames){
            for (int n = 0; n < movieNames.length; n++) {
                System.out.println("The Movie No . " + (n + 1) + " Is : " + movieNames[n]);
            }
        }
        public static void showStatistics ( char[][] seats){
            int booking = 0, empty = 0;
            for (int r = 0; r < seats.length; r++) {
                for (int c = 0; c < seats[r].length; c++) {
                    if (seats[r][c] == 'O')
                        empty++;
                    else
                        booking++;
                }
            }
            System.out.println("Available = " + empty);
            System.out.println("Booked = " + booking);
        }
    public static void checkAlmostFull(char[][] seats) {
        int booked = 0;
        for (int r = 0; r < seats.length; r++) {
            for (int c = 0; c < seats[r].length; c++) {
                if (seats[r][c] == 'X') {
                    booked++;
                }
            }
        }
        int totalSeats = seats.length * seats[0].length;
        if (booked > totalSeats * 0.8) {
            System.out.println("Almost Full");
        }
    }


        public static void main (String[] args){
            Scanner input = new Scanner(System.in).useLocale(Locale.US);
            //Take rows and columns from user
            System.out.println("Enter The Number Rows : ");
            int row = input.nextInt();
            System.out.println("Enter THe Number Of Seats Per Row");
            int col = input.nextInt();
            char[][] seats = new char[row][col];
            initializeSeats(seats);

            //Ask about Movie Names
            System.out.print("Enter The Number Of Movies : ");
            int num = input.nextInt();
            input.nextLine(); // عشان يمتص الـ Enter الفاضي
            String[] movieNames = new String[num];
            for (int n = 0; n < movieNames.length; n++) {
                System.out.println("Enter The Movie No . " + (n + 1));
                movieNames[n] = input.nextLine();
            }
            //menu
            int choice;
            do {
                System.out.println("   Main Menu   ");
                System.out.println("1. Display Seats");
                System.out.println("2. Book Seat ");
                System.out.println("3. Cancel Booking");
                System.out.println("4. Show all movies");
                System.out.println("5. Show number of available and booked seats ");
                System.out.println("0. Exit");
                choice = input.nextInt();
                switch (choice) {
                    case 1 -> displaySeats(seats);
                    case 2 -> bookSeat(seats, input);
                    case 3 -> cancelBooking(seats, input);
                    case 4 -> showMovies(movieNames);
                    case 5 -> showStatistics(seats);
                    case 0 -> System.out.println("Thank you.\nGoodbye.");
                }
            } while (choice != 0);


        }
    }

