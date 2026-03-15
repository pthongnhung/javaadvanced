package lession5;

class Ticket {

    String ticketId;     // mã vé
    String roomName;     // phòng chiếu
    boolean isSold;      // trạng thái vé
    int price = 75000;   // giá vé

    public Ticket(String ticketId, String roomName) {
        this.ticketId = ticketId;
        this.roomName = roomName;
        this.isSold = false;
    }
}