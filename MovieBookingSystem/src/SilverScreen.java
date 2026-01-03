public class SilverScreen extends Screen implements SilverScreenInterface  {

    SilverScreen(String bookingId, int ticketPrice,int sanckPrice,ViewerInterface viewer){
        this.setBookingId (bookingId);
        this.setTicketPrice(ticketPrice);
        this.setSanckPrice (sanckPrice);
        this.setViewer(viewer);
    }
    SilverScreen(){}


}