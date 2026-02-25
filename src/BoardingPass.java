

public class BoardingPass{
    private String seatNumber;
    private String gate;

    public BoardingPass(String seatNumber, String gate){
        this.seatNumber=seatNumber;
        this.gate=gate;
    }
    public String getSeatNumber(){
        return seatNumber;
    }
    public String getGate(){
        return gate;
    }
    public void setSeatNumber(String SeatNumber){
        this.seatNumber=SeatNumber;

    }
    public void setGate(String Gate){
        this.gate=Gate;
    }
    public String toString() {
        return "Seat number: "+seatNumber+" Gate:"+gate;
    }




}