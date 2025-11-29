import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class Main {

    private List<Employee> employees = Arrays.asList(
            new Employee("Bezos, Jeff", LocalDate.of(2004, 4, 2), 68_109.00, "Male"),
            new Employee("Sheryl Sandberg", LocalDate.of(2014, 7, 1), 87_846.00, "Female"),
            new Employee("Buffet, Warren", LocalDate.of(2011, 7, 23), 95_035.00, "Male"),
            new Employee("Susan Wojcick", LocalDate.of(2015, 6, 1), 37_210.00, "Female"),
            new Employee("Zuckerberg, Mark", LocalDate.of(2016, 5, 12), 48_450.00, "Male"),
            new Employee("Brin, Sergey", LocalDate.of(2016, 8, 5), 74_416.00, "Male")
    );

    private <E> void printList(List<E> list) {
        list.forEach(System.out::println);
    }


    public void getEmployeesOver50k() {
        List<Employee> over50k = employees.stream()
                .filter(e -> e.getSalary() >= 50_000)
                .toList();
        printList(over50k);
    }

    public void getEmployeeNamesHiredAfter2012() {
        LocalDate cutoff = LocalDate.of(2012, 1, 1);

        List<String> names = employees.stream()
                .filter(e -> !e.getHireDate().isBefore(cutoff))
                .map(Employee::getName)
                .toList();

        printList(names);
    }

    public void getMaxSalary() {
        double max = employees.stream()
                .mapToDouble(Employee::getSalary)
                .max()
                .orElse(0);
        System.out.println("Max: " + max);
    }

    public void getMinSalary() {
        double min = employees.stream()
                .mapToDouble(Employee::getSalary)
                .min()
                .orElse(0);
        System.out.println("Min: " + min);
    }

    public void getAverageSalaries() {
        double averageMale = employees.stream()
                .filter(e -> e.getGender().equalsIgnoreCase("Male"))
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0);

        double averageFemale = employees.stream()
                .filter(e -> e.getGender().equalsIgnoreCase("Female"))
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0);

        System.out.println("Averages: Female: " + averageFemale);
        System.out.println("Averages: Male: " + averageMale);
    }

    public void getMaximumPaidEmployee() {
        Employee highest = employees.stream()
                .reduce((e1, e2) -> e1.getSalary() >= e2.getSalary() ? e1 : e2)
                .orElse(null);

        System.out.println("Highest Paid Employee: " + highest);
    }

    public static void main(String[] args) {
        Main app = new Main();

        System.out.println("Employees earning over 50k: ");
        app.getEmployeesOver50k();

        System.out.println("Employees hired after 2012: ");
        app.getEmployeeNamesHiredAfter2012();

        System.out.println();
        app.getMaxSalary();
        app.getMinSalary();

        System.out.println();
        app.getAverageSalaries();

        System.out.println();
        app.getMaximumPaidEmployee();
    }
}
