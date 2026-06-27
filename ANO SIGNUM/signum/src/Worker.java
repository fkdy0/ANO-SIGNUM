public class Worker {
    // Закрытые поля класса
    private String fullName;
    private String position;
    private double salary;
    private int startYear;
    private String activityArea;

    // Конструктор по умолчанию
    public Worker() {
    }

    // Конструктор с параметрами для всех полей
    public Worker(String fullName, String position, double salary, int startYear, String activityArea) {
        this.fullName = fullName;
        this.position = position;
        this.salary = salary;
        this.startYear = startYear;
        this.activityArea = activityArea;
    }

    // Дополнительный конструктор с основными данными
    public Worker(String fullName, String position, int startYear) {
        this.fullName = fullName;
        this.position = position;
        this.startYear = startYear;
    }

    // Геттеры и сеттеры
    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getStartYear() {
        return startYear;
    }

    public void setStartYear(int startYear) {
        this.startYear = startYear;
    }

    public String getActivityArea() {
        return activityArea;
    }

    public void setActivityArea(String activityArea) {
        this.activityArea = activityArea;
    }

    // Вывод информации о работнике
    public void displayInfo() {
        System.out.println("ФИО: " + fullName);
        System.out.println("Должность: " + position);
        System.out.println("Зарплата: " + salary);
        System.out.println("Год поступления: " + startYear);
        System.out.println("Направление деятельности: " + activityArea);
    }

    // Расчет стажа
    public int calculateExperience(int currentYear) {
        if (currentYear < startYear) {
            return 0;
        }
        return currentYear - startYear;
    }

    // Проверка стажа
    public boolean hasExperienceMoreThan(int years, int currentYear) {
        return calculateExperience(currentYear) > years;
    }

    // Условный аналог деструктора
    public void close() {
        System.out.println("Работник " + fullName + " завершил работу.");
    }
}
