**Test Plan for Migrated Java Project**

**Unit Test Inventory**

1. `ProjectApplication`:
	* `main` method: assert no exceptions thrown
2. `AttendanceController`:
	* `buildSummary` method: assert correct label and count formatting
	* `sendAttendanceEmailHtml` method: assert correct email content and status code (200)
3. `AttendanceCronPM`:
	* `sendDailyEmail` method: assert correct email content and status code (200)

**Automated Test Plan**

1. Integration Tests:
	* Test SOAP client connectivity and parsing
	* Test email service functionality
	* Test weekly attendance report service functionality
2. API Tests:
	* Test attendance API endpoints (e.g. GET /api/attendance, POST /api/attendance)
	* Test error handling for invalid requests
3. Regression Suite:
	* Test attendance controller functionality with various input scenarios
	* Test attendance cron functionality with various input scenarios

**Manual Test Cases**

1. User Flow 1: Attendance API Endpoints
	* Steps:
		1. Send GET request to /api/attendance
		2. Verify response contains expected data
		3. Send POST request to /api/attendance with valid data
		4. Verify response contains expected data
	* Expected Results:
		1. Response contains attendance data
		2. Response contains attendance data with correct formatting
2. User Flow 2: Daily Attendance Email
	* Steps:
		1. Trigger daily attendance email cron
		2. Verify email content contains expected data
		3. Verify email status code is 200
	* Expected Results:
		1. Email content contains attendance data
		2. Email status code is 200

**Version-Migration Focus**

1. Dependency version changes:
	* Test compatibility with new dependency versions
	* Test for any breaking changes
2. Runtime version changes:
	* Test compatibility with new runtime versions
	* Test for any breaking changes
3. SOAP client changes:
	* Test SOAP client connectivity and parsing with new version
	* Test for any breaking changes
4. Email service changes:
	* Test email service functionality with new version
	* Test for any breaking changes
5. Weekly attendance report service changes:
	* Test weekly attendance report service functionality with new version
	* Test for any breaking changes