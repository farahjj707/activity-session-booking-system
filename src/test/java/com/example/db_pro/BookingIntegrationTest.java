package com.example.db_pro;
import java.sql.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;
class BookingIntegrationTest {
    int count() throws SQLException {
        try (Connection c = Database.getConnection(); Statement st=c.createStatement();
             ResultSet rs=st.executeQuery("SELECT realnum FROM session WHERE sid=1")) {
            assertTrue(rs.next()); return rs.getInt(1);
        }
    }
    @Test void bookingAndCancellationRespectCapacity() throws SQLException {
        assumeTrue("1".equals(System.getenv("RUN_DB_TESTS")), "Use a disposable test database");
        assertTrue(System.getenv("DB_URL").endsWith("/bookings_test"), "Use a dedicated bookings_test database");
        try(Connection c=Database.getConnection(); Statement st=c.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS session(sid int primary key, cap int not null, realnum int not null)");
            st.execute("CREATE TABLE IF NOT EXISTS booking(session_sid int, costumer_uid int, UNIQUE(session_sid,costumer_uid))");
            st.execute("DELETE FROM booking");
            st.execute("DELETE FROM session");
            st.execute("INSERT INTO session VALUES(1,2,0)");
        }
        SessionDAO.bookSession(1,11); assertEquals(1,count());
        assertThrows(SQLException.class,()->SessionDAO.bookSession(1,11));
        assertEquals(1,count());
        SessionDAO.bookSession(1,12); assertEquals(2,count());
        assertThrows(SQLException.class,()->SessionDAO.bookSession(1,13));
        SessionDAO.cancelBooking(1,11); assertEquals(1,count());
        assertThrows(SQLException.class,()->SessionDAO.cancelBooking(1,11));
        assertEquals(1,count());
    }
}
