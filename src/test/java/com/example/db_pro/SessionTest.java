package com.example.db_pro;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class SessionTest {
    @Test void availableSeatsAndSelection() {
        Session session = new Session(42,"Sample","Coach","2026-01-01 12:00:00",10,3);
        assertEquals(7, session.getAvailableSeats());
        session.setRealNum(10);
        assertEquals(0, session.getAvailableSeats());
        assertFalse(session.isSelected());
        session.setSelected(true);
        assertTrue(session.isSelected());
    }
}
