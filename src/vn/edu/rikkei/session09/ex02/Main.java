package vn.edu.rikkei.session09.ex02;

public class Main {
    public static void main(String[] args) {

        System.out.print("""
                --- THỬ NGHIỆM MỞ 4 KẾT NỐI SERVER ---
                Mở Conn 1, Conn 2, Conn 3 (Hợp lệ)
                Mở Conn 4 (Vượt giới hạn MAX_CONNECTIONS=3)
                """);

        System.out.printf("""
                +-------------------------------------------------------+
                |             GIÁM SÁT KẾT NỐI MÁY CHỦ RIKKEI           |
                +-------------------------------------------------------+
                """);

        int overConnection = ServerConnection.MAX_CONNECTIONS + 1;
        ServerConnection[] connections = new ServerConnection[overConnection];

        for (int i = 0; i < connections.length; i++) {
            connections[i] = new ServerConnection("Conn " + (i + 1));
            if (i == connections.length - 1) {
                System.out.print("""
                        |-------------------------------------------------------|
                        """);
            }
            connections[i].displayConnection();
        }
        System.out.printf("""
                +-------------------------------------------------------+
                """);
    }
}
