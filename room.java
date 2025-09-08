public class room {
    int Roomno;
    String roomtype;
    int roomarea;
    boolean ACmac;

    public void setData(int Roomno, String roomtype, int roomarea, boolean ACmac) {
        this.Roomno = Roomno;
        this.roomtype = roomtype;
        this.roomarea = roomarea;
        this.ACmac = ACmac;
    }

    public void displayData() {
        System.out.println("Room Number: " + Roomno);
        System.out.println("Room Type: " + roomtype);
        System.out.println("Room Area: " + roomarea);
        System.out.println("AC Machine: " + (ACmac ? "Yes" : "No"));
    }

    public static void main(String[] args) {
        room ok = new room();
        System.out.println("Name : Adit Sharma");
        ok.setData(101, "Deluxe", 350, true);
        ok.displayData();
    }
}