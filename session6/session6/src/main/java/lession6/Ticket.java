package lession6;

class Ticket {

    String ticketId;          // mã vé: A-001
    String roomName;          // phòng chiếu

    boolean isSold = false;   // đã bán
    boolean isHeld = false;   // đang giữ chỗ

    boolean isVIP;            // vé VIP hay không

    long holdExpiryTime;      // thời gian hết hạn giữ

    public Ticket(String id, String room) {

        this.ticketId = id;
        this.roomName = room;
    }
}