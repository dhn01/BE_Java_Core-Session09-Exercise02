package vn.edu.rikkei.session09.ex02;

public class ServerConnection {
    public static final int MAX_CONNECTIONS = 3;
    private static int activeConnections = 0;
    private String connectionId;
    private boolean isConnected = false;

    public ServerConnection(String connectionId) {
        this.connectionId = connectionId;
        if (activeConnections < MAX_CONNECTIONS) {
            this.isConnected = true;
            activeConnections++;
        } else {
            this.isConnected = false;
            System.err.printf("""
                            TỪ CHỐI KẾT NỐI! Đã đạt giới hạn tối đa %d/%d
                            """,
                    activeConnections, MAX_CONNECTIONS);
        }
    }

    public void closeConnection() {
        if (isConnected) {
            activeConnections--;
            isConnected = false;
        }
    }

    public void displayConnection() {
        if (isConnected) {
            System.out.printf("""
                        | [%s] Mở thành công! (Active: %d/%d)                 |
                        """,
                    connectionId,
                    activeConnections,
                    MAX_CONNECTIONS);
        } else {
            System.out.printf("""
                        | [%s] TỪ CHỐI KẾT NỐI! Đã đạt giới hạn tối đa %d/%d  |
                        """,
                    connectionId,
                    activeConnections,
                    MAX_CONNECTIONS);
        }
    }
}
