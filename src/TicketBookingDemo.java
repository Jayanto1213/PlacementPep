public class TicketBookingDemo {
    public static void main(String[] args) {

        TicketBooking booking = new TicketBooking();

        Thread t1 = new Thread(()->{
            booking.bookTickets("Customer 1 ");
        });

        Thread t2 = new Thread(()->{
            booking.bookTickets("Customer 2 ");
        });

        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
            System.out.println("Booking process completed.");
        }
        catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}

class TicketBooking{
    int availableSeat=1;
    public void bookTickets(String customerName){
        synchronized (this){
            System.out.println(customerName+"Wait checking seats availability...");

            if (availableSeat>0){
                availableSeat--;
                System.out.println("Ticket Booked for : "+customerName);
                System.out.println("Remaining seats :"+availableSeat);
            }
            else{
                System.out.println("Sorry "+customerName+" seat not available.");
            }
        }
    }
}

