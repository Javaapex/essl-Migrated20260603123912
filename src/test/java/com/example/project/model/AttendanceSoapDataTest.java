package com.example.project.model;

.example.project.model;

import com.example.project.model.AttendanceSoapData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AttendanceSoapDataTest {

    @Mock
    private DateTimeFormatter formatter;

    @InjectMocks
    private AttendanceSoapData attendanceSoapData;

    @BeforeEach
    void setup() {
        attendanceSoapData = new AttendanceSoapData();
    }

    @Test
    void testGetUserId() {
        String expectedUserId = "testUser";
        attendanceSoapData.setUserId(expectedUserId);
        assertEquals(expectedUserId, attendanceSoapData.getUserId());
    }

    @Test
    void testSetUserId() {
        String expectedUserId = "testUser";
        attendanceSoapData.setUserId(expectedUserId);
        assertEquals(expectedUserId, attendanceSoapData.getUserId());
    }

    @Test
    void testGetUserName() {
        String expectedUserName = "testUser";
        attendanceSoapData.setUserName(expectedUserName);
        assertEquals(expectedUserName, attendanceSoapData.getUserName());
    }

    @Test
    void testSetUserName() {
        String expectedUserName = "testUser";
        attendanceSoapData.setUserName(expectedUserName);
        assertEquals(expectedUserName, attendanceSoapData.getUserName());
    }

    @Test
    void testGetTimeStamp() {
        String expectedTimeStamp = "2025-11-25T10:41:50";
        attendanceSoapData.setTimeStamp(expectedTimeStamp);
        assertEquals(expectedTimeStamp, attendanceSoapData.getTimeStamp());
    }

    @Test
    void testSetTimeStamp() {
        String expectedTimeStamp = "2025-11-25T10:41:50";
        attendanceSoapData.setTimeStamp(expectedTimeStamp);
        assertEquals(expectedTimeStamp, attendanceSoapData.getTimeStamp());
    }

    @Test
    void testGetDirection() {
        String expectedDirection = "testDirection";
        attendanceSoapData.setDirection(expectedDirection);
        assertEquals(expectedDirection, attendanceSoapData.getDirection());
    }

    @Test
    void testSetDirection() {
        String expectedDirection = "testDirection";
        attendanceSoapData.setDirection(expectedDirection);
        assertEquals(expectedDirection, attendanceSoapData.getDirection());
    }

    @Test
    void testGetTimeAsDateTime() {
        String expectedTimeStamp = "2025-11-25T10:41:50";
        attendanceSoapData.setTimeStamp(expectedTimeStamp);
        LocalDateTime expectedDateTime = LocalDateTime.parse(expectedTimeStamp);
        assertEquals(expectedDateTime, attendanceSoapData.getTimeAsDateTime());
    }

    @Test
    void testGetTimeAsDateTimeNull() {
        assertThrows(NullPointerException.class, () -> attendanceSoapData.getTimeAsDateTime());
    }

    @Test
    void testGetTimeOnly() {
        String expectedTimeStamp = "2025-11-25T10:41:50";
        attendanceSoapData.setTimeStamp(expectedTimeStamp);
        LocalDateTime dt = LocalDateTime.parse(expectedTimeStamp);
        String expectedTimeOnly = dt.format(DateTimeFormatter.ofPattern("HH:mm"));
        assertEquals(expectedTimeOnly, attendanceSoapData.getTimeOnly());
    }

    @Test
    void testGetTimeOnlyNull() {
        assertThrows(NullPointerException.class, () -> attendanceSoapData.getTimeOnly());
    }

    @Test
    void testToString() {
        String expectedUserId = "testUser";
        String expectedTimeStamp = "2025-11-25T10:41:50";
        String expectedDirection = "testDirection";
        attendanceSoapData.setUserId(expectedUserId);
        attendanceSoapData.setTimeStamp(expectedTimeStamp);
        attendanceSoapData.setDirection(expectedDirection);
        String expectedString = expectedUserId + " | " + expectedTimeStamp + " | " + expectedDirection;
        assertEquals(expectedString, attendanceSoapData.toString());
    }
}