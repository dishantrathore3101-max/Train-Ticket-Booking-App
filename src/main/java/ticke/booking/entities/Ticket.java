package ticke.booking.entities;

public class Ticket {

    private String Userid;
    private String ticketId;
    private String source;
    private String destination;
    private String dateOfTravel;
    private Train train;

    private Ticket() {
    }

    public Ticket(String Userid, String ticketId, String source, String destination, String dateOfTravel, Train train) {
        this.Userid = Userid;
        this.ticketId = ticketId;
        this.source = source;
        this.destination = destination;
        this.dateOfTravel = dateOfTravel;
        this.train = train;

    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public String getTicketId() {
        return ticketId;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getSource() {
        return source;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDestination() {
        return destination;
    }

    public void setUserId(String userId) {
        this.Userid = userId;
    }

    public String getUserId() {
        return Userid;
    }

    public void setDateOfTravel(String dateOfTravel) {
        this.dateOfTravel = dateOfTravel;
    }

    public String getDateOfTravel() {
        return dateOfTravel;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public Train getTrain() {
        return train;
    }

}


