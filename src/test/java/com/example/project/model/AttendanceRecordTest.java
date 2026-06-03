package com.example.project.model;

.example.project.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

@ExtendWith(MockitoExtension.class)
public class AttendanceRecordTest {

    @Mock
    private AttendanceRecord attendanceRecord;

    @BeforeEach
    void setup() {
        attendanceRecord = new AttendanceRecord();
    }

    @Test
    void testGetUserId() {
        String userId = "testUser";
        attendanceRecord.setUserId(userId);
        assertThat(attendanceRecord.getUserId()).isEqualTo(userId);
    }

    @Test
    void testSetUserId() {
        String userId = "testUser";
        attendanceRecord.setUserId(userId);
        assertThat(attendanceRecord.getUserId()).isEqualTo(userId);
    }

    @Test
    void testGetUserName() {
        String userName = "testName";
        attendanceRecord.setUserName(userName);
        assertThat(attendanceRecord.getUserName()).isEqualTo(userName);
    }

    @Test
    void testSetUserName() {
        String userName = "testName";
        attendanceRecord.setUserName(userName);
        assertThat(attendanceRecord.getUserName()).isEqualTo(userName);
    }

    @Test
    void testGetDate() {
        LocalDate date = LocalDate.now();
        attendanceRecord.setDate(date);
        assertThat(attendanceRecord.getDate()).isEqualTo(date);
    }

    @Test
    void testSetDate() {
        LocalDate date = LocalDate.now();
        attendanceRecord.setDate(date);
        assertThat(attendanceRecord.getDate()).isEqualTo(date);
    }

    @Test
    void testGetInTime() {
        LocalDateTime inTime = LocalDateTime.now();
        attendanceRecord.setInTime(inTime);
        assertThat(attendanceRecord.getInTime()).isEqualTo(inTime);
    }

    @Test
    void testSetInTime() {
        LocalDateTime inTime = LocalDateTime.now();
        attendanceRecord.setInTime(inTime);
        assertThat(attendanceRecord.getInTime()).isEqualTo(inTime);
    }

    @Test
    void testGetOutTime() {
        LocalDateTime outTime = LocalDateTime.now();
        attendanceRecord.setOutTime(outTime);
        assertThat(attendanceRecord.getOutTime()).isEqualTo(outTime);
    }

    @Test
    void testSetOutTime() {
        LocalDateTime outTime = LocalDateTime.now();
        attendanceRecord.setOutTime(outTime);
        assertThat(attendanceRecord.getOutTime()).isEqualTo(outTime);
    }

    @Test
    void testGetDuration() {
        LocalDateTime inTime = LocalDateTime.now();
        LocalDateTime outTime = inTime.plusHours(6).plusMinutes(4);
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(outTime);
        assertThat(attendanceRecord.getDuration()).isEqualTo("6h 4m");
    }

    @Test
    void testUpdateDuration() {
        LocalDateTime inTime = LocalDateTime.now();
        LocalDateTime outTime = inTime.plusHours(6).plusMinutes(4);
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(outTime);
        attendanceRecord.updateDuration();
        assertThat(attendanceRecord.getDuration()).isEqualTo("6h 4m");
    }

    @Test
    void testUpdateDurationNullInTime() {
        LocalDateTime outTime = LocalDateTime.now();
        attendanceRecord.setOutTime(outTime);
        attendanceRecord.updateDuration();
        assertThat(attendanceRecord.getDuration()).isNull();
    }

    @Test
    void testUpdateDurationNullOutTime() {
        LocalDateTime inTime = LocalDateTime.now();
        attendanceRecord.setInTime(inTime);
        attendanceRecord.updateDuration();
        assertThat(attendanceRecord.getDuration()).isNull();
    }

    @Test
    void testUpdateDurationNullBoth() {
        attendanceRecord.updateDuration();
        assertThat(attendanceRecord.getDuration()).isNull();
    }

    @Test
    void testUpdateDurationInvalidDuration() {
        LocalDateTime inTime = LocalDateTime.now();
        LocalDateTime outTime = inTime.plusHours(24).plusMinutes(60);
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(outTime);
        attendanceRecord.updateDuration();
        assertThat(attendanceRecord.getDuration()).isEqualTo("24h 0m");
    }

    @Test
    void testUpdateDurationNegativeDuration() {
        LocalDateTime inTime = LocalDateTime.now();
        LocalDateTime outTime = inTime.minusHours(1).minusMinutes(1);
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(outTime);
        attendanceRecord.updateDuration();
        assertThat(attendanceRecord.getDuration()).isEqualTo("-1h -1m");
    }
}