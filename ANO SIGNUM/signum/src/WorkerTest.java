import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class WorkerTest {
    private static int testsRun = 0;
    private static int failures = 0;

    public static void main(String[] args) {
        testDefaultConstructor();
        testParameterizedConstructor();
        testAdditionalConstructor();
        testSettersAndGetters();
        testCalculateExperience();
        testHasExperienceMoreThan();
        testDisplayInfo();
        testClose();

        if (failures > 0) {
            System.out.println("FAILED: " + failures + " of " + testsRun + " tests");
            System.exit(1);
        }

        System.out.println("All " + testsRun + " Worker tests passed.");
    }

    private static void testDefaultConstructor() {
        Worker worker = new Worker();
        assertEquals("Default constructor should leave fullName empty", null, worker.getFullName());
        assertEquals("Default constructor should leave position empty", null, worker.getPosition());
        assertEquals("Default constructor should leave salary as 0", 0.0, worker.getSalary());
        assertEquals("Default constructor should leave startYear as 0", 0, worker.getStartYear());
        assertEquals("Default constructor should leave activityArea empty", null, worker.getActivityArea());
    }

    private static void testParameterizedConstructor() {
        Worker worker = new Worker("Иванов Иван", "Куратор", 95000.0, 2018, "Практика");
        assertEquals("Parameterized constructor should set fullName", "Иванов Иван", worker.getFullName());
        assertEquals("Parameterized constructor should set position", "Куратор", worker.getPosition());
        assertEquals("Parameterized constructor should set salary", 95000.0, worker.getSalary());
        assertEquals("Parameterized constructor should set startYear", 2018, worker.getStartYear());
        assertEquals("Parameterized constructor should set activityArea", "Практика", worker.getActivityArea());
    }

    private static void testAdditionalConstructor() {
        Worker worker = new Worker("Петрова Анна", "Сотрудник", 2015);
        assertEquals("Additional constructor should set fullName", "Петрова Анна", worker.getFullName());
        assertEquals("Additional constructor should set position", "Сотрудник", worker.getPosition());
        assertEquals("Additional constructor should set startYear", 2015, worker.getStartYear());
        assertEquals("Additional constructor should leave salary as 0", 0.0, worker.getSalary());
        assertEquals("Additional constructor should leave activityArea empty", null, worker.getActivityArea());
    }

    private static void testSettersAndGetters() {
        Worker worker = new Worker();
        worker.setFullName("Сидоров Алексей");
        worker.setPosition("Менеджер");
        worker.setSalary(120000.5);
        worker.setStartYear(2012);
        worker.setActivityArea("Образование");

        assertEquals("Setter for fullName failed", "Сидоров Алексей", worker.getFullName());
        assertEquals("Setter for position failed", "Менеджер", worker.getPosition());
        assertEquals("Setter for salary failed", 120000.5, worker.getSalary());
        assertEquals("Setter for startYear failed", 2012, worker.getStartYear());
        assertEquals("Setter for activityArea failed", "Образование", worker.getActivityArea());
    }

    private static void testCalculateExperience() {
        Worker worker = new Worker("Иванов Иван", "Куратор", 2015);
        assertEquals("Experience should be 0 when current year is before startYear", 0,
                worker.calculateExperience(2014));
        assertEquals("Experience should be calculated correctly", 11, worker.calculateExperience(2026));
    }

    private static void testHasExperienceMoreThan() {
        Worker worker = new Worker("Иванов Иван", "Куратор", 2015);
        assertTrue("Experience should be more than 10 for 2026", worker.hasExperienceMoreThan(10, 2026));
        assertFalse("Experience should not be more than 12 for 2026", worker.hasExperienceMoreThan(12, 2026));
        assertFalse("Experience should not be more than 0 for year before start",
                worker.hasExperienceMoreThan(0, 2014));
    }

    private static void testDisplayInfo() {
        Worker worker = new Worker("Иванов Иван", "Куратор", 95000.0, 2018, "Практика");
        String output = captureOutput(worker::displayInfo);

        assertTrue("displayInfo should print full name", output.contains("ФИО: Иванов Иван"));
        assertTrue("displayInfo should print position", output.contains("Должность: Куратор"));
        assertTrue("displayInfo should print salary", output.contains("Зарплата: 95000.0"));
        assertTrue("displayInfo should print start year", output.contains("Год поступления: 2018"));
        assertTrue("displayInfo should print activity area", output.contains("Направление деятельности: Практика"));
    }

    private static void testClose() {
        Worker worker = new Worker("Иванов Иван", "Куратор", 95000.0, 2018, "Практика");
        String output = captureOutput(worker::close);
        assertTrue("close should print a goodbye message", output.contains("Работник Иванов Иван завершил работу."));
    }

    private static void assertEquals(String message, Object expected, Object actual) {
        testsRun++;
        if (expected == null) {
            if (actual != null) {
                reportFailure(message + " Expected null but was " + actual);
            }
            return;
        }

        if (expected instanceof Double && actual instanceof Double) {
            if (Double.compare((Double) expected, (Double) actual) != 0) {
                reportFailure(message + " Expected " + expected + " but was " + actual);
            }
            return;
        }

        if (expected instanceof Integer && actual instanceof Integer) {
            if (!expected.equals(actual)) {
                reportFailure(message + " Expected " + expected + " but was " + actual);
            }
            return;
        }

        if (!expected.equals(actual)) {
            reportFailure(message + " Expected " + expected + " but was " + actual);
        }
    }

    private static void assertTrue(String message, boolean condition) {
        testsRun++;
        if (!condition) {
            reportFailure(message);
        }
    }

    private static void assertFalse(String message, boolean condition) {
        testsRun++;
        if (condition) {
            reportFailure(message);
        }
    }

    private static String captureOutput(Runnable action) {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        try {
            action.run();
        } finally {
            System.setOut(originalOut);
        }

        return output.toString();
    }

    private static void reportFailure(String message) {
        failures++;
        System.out.println("[FAIL] " + message);
    }
}
