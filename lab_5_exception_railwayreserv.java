import java.util.*;
import static java.lang.System.*;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String msg) {
        super(msg);
    }
}

class Reservation {
    boolean seats[] = new boolean[5];

    void reserveSeat(int seatno) throws SeatAlreadyBookedException {
        if (seatno < 1 || seatno > 4) {
            throw new IllegalArgumentException("Invalid Seat Number! Enter between 1 & 4");
        }

        if (seats[seatno]) {
            throw new SeatAlreadyBookedException("Seat " + seatno + " is already booked");
        }

        seats[seatno] = true;
        out.println("Seat " + seatno + " reserved successfully");
    }
}

class RailwayReserv {
    public static void main(String ar[]) {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        out.println("Virupaksh | 1BM26CS487-T \n");

        while (true) {
            String status = "FAILED";
            try {
                out.println("\nEnter the seat number from 1-4 (or 0 to exit):");
                int seat = sc.nextInt();

                if (seat == 0) {
                    out.println("Exiting...");
                    break;
                }

                r.reserveSeat(seat);
                status = "SUCCESS";
            } catch (SeatAlreadyBookedException e) {
                out.println("Error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                out.println("Error: " + e.getMessage());
            } catch (InputMismatchException e) {
                out.println("Error: Please enter a valid integer!");
                sc.next();
            } finally {
                out.println("Transaction Status: " + status);
                out.println("Transaction Completed");
            }
        }
        sc.close();
    }
}