package com.example.project.cron;

.example.project.cron;

import com.example.project.controller.AttendanceController;
import com.example.project.service.WeeklyAttendanceReportService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AttendanceCronPMTest {

    @Mock
    private WeeklyAttendanceReportService weeklyReportService;

    @Mock
    private AttendanceController attendanceController;

    @InjectMocks
    private AttendanceCronPM attendanceCronPM;

    @BeforeEach
    public void setup() {
        attendanceCronPM = new AttendanceCronPM(weeklyReportService, attendanceController);
    }

    @Test
    public void testSendDailyEmail() {
        // Test with null parameters
        assertDoesNotThrow(() -> attendanceCronPM.sendDailyEmail());

        // Test with valid parameters
        when(attendanceController.sendAttendanceEmailHtml(any(), any(), any(), any())).thenReturn(true);
        assertDoesNotThrow(() -> attendanceCronPM.sendDailyEmail());
        verify(attendanceController, times(1)).sendAttendanceEmailHtml(any(), any(), any(), any());
    }

    @Test
    public void testSendDailyEmailException() {
        // Test with exception
        when(attendanceController.sendAttendanceEmailHtml(any(), any(), any(), any())).thenThrow(new RuntimeException("Test exception"));
        assertThrows(RuntimeException.class, () -> attendanceCronPM.sendDailyEmail());
        verify(attendanceController, times(1)).sendAttendanceEmailHtml(any(), any(), any(), any());
    }

    @Test
    public void testSendWeeklyEmail() {
        // Test with valid parameters
        LocalDate today = LocalDate.now();
        LocalDate currentMonday = today.minusDays(today.getDayOfWeek().getValue() - 1);
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(currentMonday);
        when(attendanceController.sendWeeklyAttendanceEmailHtml(any(), any())).thenReturn(true);
        assertDoesNotThrow(() -> attendanceCronPM.sendWeeklyEmail());
        verify(attendanceController, times(1)).sendWeeklyAttendanceEmailHtml(currentMonday.toString(), "Cron");
    }

    @Test
    public void testSendWeeklyEmailException() {
        // Test with exception
        LocalDate today = LocalDate.now();
        LocalDate currentMonday = today.minusDays(today.getDayOfWeek().getValue() - 1);
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(currentMonday);
        when(attendanceController.sendWeeklyAttendanceEmailHtml(any(), any())).thenThrow(new RuntimeException("Test exception"));
        assertThrows(RuntimeException.class, () -> attendanceCronPM.sendWeeklyEmail());
        verify(attendanceController, times(1)).sendWeeklyAttendanceEmailHtml(currentMonday.toString(), "Cron");
    }

    @Test
    public void testSendWeeklyEmailPreviousWeek() {
        // Test with previous week's Monday
        LocalDate today = LocalDate.now();
        LocalDate currentMonday = today.minusDays(today.getDayOfWeek().getValue() - 1);
        LocalDate previousMonday = currentMonday.minusWeeks(1);
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(previousMonday);
        when(attendanceController.sendWeeklyAttendanceEmailHtml(any(), any())).thenReturn(true);
        assertDoesNotThrow(() -> attendanceCronPM.sendWeeklyEmail());
        verify(attendanceController, times(1)).sendWeeklyAttendanceEmailHtml(previousMonday.toString(), "Cron");
    }
}