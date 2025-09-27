import java.util.ArrayList;
import java.util.Scanner;

class Employee {
    private static int counter = 0;
    int id;
    String name;
    int age;
    String department;
    String designation;
    String reportTo;

    Employee(String name, int age, String department, String designation, String reportTo) {
        this.id = ++counter;
        this.name = name;
        this.age = age;
        this.department = department;
        this.designation = designation;
        this.reportTo = reportTo;
    }
}

public class EmployeeManagement {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Ram", 45, "Head", "CEO", "---"));
        employees.add(new Employee("Sakthi", 34, "HR", "HR Trainee", "Ram"));
        employees.add(new Employee("Karthi", 29, "IT Development", "Team Lead", "Ram"));
        employees.add(new Employee("Sunitha", 20, "IT Testing", "QA Engineer", "Karthi"));
        employees.add(new Employee("Meena", 32, "Finance", "Accountant", "Ram"));
        employees.add(new Employee("Ravi", 28, "IT Development", "Java Developer", "Karthi"));
        employees.add(new Employee("Arjun", 26, "Sales & Marketing", "Sales Executive", "Ram"));
        employees.add(new Employee("Priya", 30, "Support", "Technical Support Engineer", "Sakthi"));
        employees.add(new Employee("Manoj", 40, "Administration", "Admin Manager", "Ram"));
        employees.add(new Employee("Divya", 25, "IT Testing", "Automation Tester", "Karthi"));

        mainMenu(employees);
        sc.close();
    }

    public static void mainMenu(ArrayList<Employee> empList) {
        while (true) {
            System.out.println("\n=== Employee Management ===");
            System.out.println("1. Show All Records");
            System.out.println("2. Search, Filter and Update");
            System.out.println("3. Remove Employee");
            System.out.println("4. Reporting Tree");
            System.out.println("5. Department Summary");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int opt = sc.nextInt();
            sc.nextLine();

            switch (opt) {
                case 1:
                    showAllRecords(empList);
                    break;
                case 2:
                    search(empList);
                    break;
                case 3:
                    removeEmployee(empList);
                    break;
                case 4:
                    reportTree(empList);
                    break;
                case 5:
                    departmentSummary(empList);
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    public static void showAllRecords(ArrayList<Employee> empList) {
        System.out.println("\n--- Employee Records ---");
        for (Employee e : empList) {
            System.out.println(
                    e.id + " " + e.name + " " + e.age + " " + e.department + " " + e.designation + " " + e.reportTo);
        }
    }

    public static void search(ArrayList<Employee> empList) {
        System.out.println("\nSearch by:");
        System.out.println("1. Id");
        System.out.println("2. Name");
        System.out.println("3. Age");
        System.out.println("4. Department");
        System.out.println("5. Designation");
        System.out.println("6. Report To");
        System.out.println("7. Back to Main Menu");
        System.out.print("Enter choice: ");
        int opt = sc.nextInt();
        sc.nextLine();

        switch (opt) {
            case 1:
                searchById(empList);
                break;
            case 2:
                searchByName(empList);
                break;
            case 3:
                searchByAge(empList);
            case 4:
                searchByDepartment(empList);
            case 5:
                searchByDesignation(empList);
            case 6:
                searchByReportTo(empList);
            case 7:
                break;
            default:
                System.out.println("Invalid option");
        }
    }

    private static void searchById(ArrayList<Employee> empList) {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        ArrayList<Employee> results = new ArrayList<>();
        for (Employee e : empList) {
            if (e.id == id)
                results.add(e);
        }
        processSearchResults(empList, results);
    }

    private static void searchByName(ArrayList<Employee> empList) {

        System.out.println("Select to search");
        System.out.println(
                "1.By Name \n2.Exclude Name \n3.Name Start With \n4.Name Ends With \n5.Name Contains With \n6.Exit to Main Menu");
        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                ArrayList<Employee> results = new ArrayList<>();
                for (Employee e : empList) {
                    if (e.name.equalsIgnoreCase(name))
                        results.add(e);
                }
                processSearchResults(empList, results);
                break;

            case 2:
                System.out.print("Enter Name to Exclude: ");
                String Sname = sc.nextLine();
                ArrayList<Employee> Sresults = new ArrayList<>();
                for (Employee e : empList) {
                    if (!e.name.equalsIgnoreCase(Sname))
                        Sresults.add(e);
                }
                processSearchResults(empList, Sresults);
                break;

            case 3:
                System.out.print("Enter Name that Starts With: ");
                String sname = sc.nextLine();
                ArrayList<Employee> sresults = new ArrayList<>();
                sname = sname.toLowerCase();
                for (Employee e : empList) {
                    String text = e.name.toLowerCase();
                    if (text.startsWith(sname))
                        sresults.add(e);
                }
                processSearchResults(empList, sresults);
                break;
            case 4:
                System.out.print("Enter Name that Ends With: ");
                String Ename = sc.nextLine();
                ArrayList<Employee> Eresults = new ArrayList<>();
                Ename = Ename.toLowerCase();
                for (Employee e : empList) {
                    String text = e.name.toLowerCase();
                    if (text.endsWith(Ename))
                        Eresults.add(e);
                }
                processSearchResults(empList, Eresults);
                break;

            case 5:
                System.out.print("Enter Name that Contains: ");
                String Cname = sc.nextLine();
                ArrayList<Employee> Cresults = new ArrayList<>();
                Cname = Cname.toLowerCase();
                for (Employee e : empList) {
                    String text = e.name.toLowerCase();
                    if (text.contains(Cname))
                        Cresults.add(e);
                }
                processSearchResults(empList, Cresults);
                break;
            case 6:
                return;

            default:
                break;
        }
    }

    private static void searchByAge(ArrayList<Employee> empList) {

        System.out.println("Select to search");
        System.out.println(
                "1.By Age \n2.Exclude Age \n3.Age Greater Than \n4.Age Lesser Than \n5.Exit to Main Menu");
        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Enter Age: ");
                int age = sc.nextInt();
                ArrayList<Employee> results = new ArrayList<>();
                for (Employee e : empList) {
                    if (e.age == age)
                        results.add(e);
                }
                processSearchResults(empList, results);
                break;

            case 2:
                System.out.print("Enter Age to Exclude: ");
                int Sage = sc.nextInt();
                ArrayList<Employee> Sresults = new ArrayList<>();
                for (Employee e : empList) {
                    if (e.age != Sage)
                        Sresults.add(e);
                }
                processSearchResults(empList, Sresults);
                break;

            case 3:
                System.out.print("Enter Age that Greater Than: ");
                int sage = sc.nextInt();
                ArrayList<Employee> sresults = new ArrayList<>();
                for (Employee e : empList) {
                    if (e.age > sage)
                        sresults.add(e);
                }
                processSearchResults(empList, sresults);
                break;
            case 4:
                System.out.print("Enter Age that Lesser Than: ");
                int Eage = sc.nextInt();
                ArrayList<Employee> Eresults = new ArrayList<>();
                for (Employee e : empList) {
                    if (e.age < Eage)
                        Eresults.add(e);
                }
                processSearchResults(empList, Eresults);
                break;

            case 5:
                return;

            default:
                break;
        }

    }

    private static void searchByDepartment(ArrayList<Employee> empList) {
        System.out.println(
                "Departments are : Head, HR, IT Development, IT Testing, Finance, Sales & Marketing, Support, Administration");
        System.out.println("Select to search");
        System.out.println(
                "1.By Department \n2.Exclude Department \n3.Department Start With \n4.Department Ends With \n5.Department Contains With \n6.Exit to Main Menu");
        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Enter Department Name: ");
                String name = sc.nextLine();
                ArrayList<Employee> results = new ArrayList<>();
                for (Employee e : empList) {
                    if (e.department.equalsIgnoreCase(name))
                        results.add(e);
                }
                processSearchResults(empList, results);
                break;

            case 2:
                System.out.print("Enter Department Name to Exclude: ");
                String Sname = sc.nextLine();
                ArrayList<Employee> Sresults = new ArrayList<>();
                for (Employee e : empList) {
                    if (!e.department.equalsIgnoreCase(Sname))
                        Sresults.add(e);
                }
                processSearchResults(empList, Sresults);
                break;

            case 3:
                System.out.print("Enter Department Name that Starts With: ");
                String sname = sc.nextLine();
                ArrayList<Employee> sresults = new ArrayList<>();
                sname = sname.toLowerCase();
                for (Employee e : empList) {
                    String text = e.department.toLowerCase();
                    System.out.println(text + " " + sname);
                    if (text.startsWith(sname))
                        sresults.add(e);
                }
                processSearchResults(empList, sresults);
                break;
            case 4:
                System.out.print("Enter Department Name that Ends With: ");
                String Ename = sc.nextLine();
                ArrayList<Employee> Eresults = new ArrayList<>();
                Ename = Ename.toLowerCase();
                for (Employee e : empList) {
                    String text = e.department.toLowerCase();
                    System.out.println(text + " " + Ename);
                    if (text.endsWith(Ename))
                        Eresults.add(e);
                }
                processSearchResults(empList, Eresults);
                break;

            case 5:
                System.out.print("Enter Department Name that Contains: ");
                String Cname = sc.nextLine();
                ArrayList<Employee> Cresults = new ArrayList<>();
                Cname = Cname.toLowerCase();
                for (Employee e : empList) {
                    String text = e.department.toLowerCase();
                    System.out.println(text + " " + Cname);
                    if (text.contains(Cname))
                        Cresults.add(e);
                }
                processSearchResults(empList, Cresults);
                break;
            case 6:
                return;

            default:
                break;
        }
    }

    private static void searchByDesignation(ArrayList<Employee> empList) {
        System.out.println(
                "Designation are : CEO, HR Trainee, Team Lead, QA Engineer, Accountant, Java Developer, Sales Executive, Technical Support Engineer, Admin Manager, Automation Tester");
        System.out.println("Select to search");
        System.out.println(
                "1.By Designation \n2.Exclude Designation \n3.Designation Start With \n4.Designation Ends With \n5.Designation Contains With \n6.Exit to Main Menu");
        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Enter Designation Name: ");
                String name = sc.nextLine();
                ArrayList<Employee> results = new ArrayList<>();
                for (Employee e : empList) {
                    if (e.designation.equalsIgnoreCase(name))
                        results.add(e);
                }
                processSearchResults(empList, results);
                break;

            case 2:
                System.out.print("Enter Designation Name to Exclude: ");
                String Sname = sc.nextLine();
                ArrayList<Employee> Sresults = new ArrayList<>();
                for (Employee e : empList) {
                    if (!e.designation.equalsIgnoreCase(Sname))
                        Sresults.add(e);
                }
                processSearchResults(empList, Sresults);
                break;

            case 3:
                System.out.print("Enter Designation Name that Starts With: ");
                String sname = sc.nextLine();
                ArrayList<Employee> sresults = new ArrayList<>();
                sname = sname.toLowerCase();
                for (Employee e : empList) {
                    String text = e.designation.toLowerCase();
                    System.out.println(text + " " + sname);
                    if (text.startsWith(sname))
                        sresults.add(e);
                }
                processSearchResults(empList, sresults);
                break;
            case 4:
                System.out.print("Enter Designation Name that Ends With: ");
                String Ename = sc.nextLine();
                ArrayList<Employee> Eresults = new ArrayList<>();
                Ename = Ename.toLowerCase();
                for (Employee e : empList) {
                    String text = e.designation.toLowerCase();
                    System.out.println(text + " " + Ename);
                    if (text.endsWith(Ename))
                        Eresults.add(e);
                }
                processSearchResults(empList, Eresults);
                break;

            case 5:
                System.out.print("Enter Designation Name that Contains: ");
                String Cname = sc.nextLine();
                ArrayList<Employee> Cresults = new ArrayList<>();
                Cname = Cname.toLowerCase();
                for (Employee e : empList) {
                    String text = e.designation.toLowerCase();
                    System.out.println(text + " " + Cname);
                    if (text.contains(Cname))
                        Cresults.add(e);
                }
                processSearchResults(empList, Cresults);
                break;
            case 6:
                return;

            default:
                break;
        }
    }

    private static void searchByReportTo(ArrayList<Employee> empList) {

        System.out.println("Select to search");
        System.out.println(
                "1.By ReportTo Name \n2.Exclude ReportTo Name \n3.ReportTo Name Start With \n4.ReportTo Name Ends With \n5.ReportTo Name Contains With \n6.Exit to Main Menu");
        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Enter ReportTo Name: ");
                String name = sc.nextLine();
                ArrayList<Employee> results = new ArrayList<>();
                for (Employee e : empList) {
                    if (e.reportTo.equalsIgnoreCase(name))
                        results.add(e);
                }
                processSearchResults(empList, results);
                break;

            case 2:
                System.out.print("Enter ReportTo Name to Exclude: ");
                String Sname = sc.nextLine();
                ArrayList<Employee> Sresults = new ArrayList<>();
                for (Employee e : empList) {
                    if (!e.reportTo.equalsIgnoreCase(Sname))
                        Sresults.add(e);
                }
                processSearchResults(empList, Sresults);
                break;

            case 3:
                System.out.print("Enter ReportTo Name that Starts With: ");
                String sname = sc.nextLine();
                ArrayList<Employee> sresults = new ArrayList<>();
                sname = sname.toLowerCase();
                for (Employee e : empList) {
                    String text = e.reportTo.toLowerCase();
                    if (text.startsWith(sname))
                        sresults.add(e);
                }
                processSearchResults(empList, sresults);
                break;
            case 4:
                System.out.print("Enter ReportTo Name that Ends With: ");
                String Ename = sc.nextLine();
                ArrayList<Employee> Eresults = new ArrayList<>();
                Ename = Ename.toLowerCase();
                for (Employee e : empList) {
                    String text = e.reportTo.toLowerCase();
                    if (text.endsWith(Ename))
                        Eresults.add(e);
                }
                processSearchResults(empList, Eresults);
                break;

            case 5:
                System.out.print("Enter ReportTo Name that Contains: ");
                String Cname = sc.nextLine();
                ArrayList<Employee> Cresults = new ArrayList<>();
                Cname = Cname.toLowerCase();
                for (Employee e : empList) {
                    String text = e.reportTo.toLowerCase();
                    if (text.contains(Cname))
                        Cresults.add(e);
                }
                processSearchResults(empList, Cresults);
                break;
            case 6:
                return;

            default:
                break;
        }
    }

    private static void processSearchResults(ArrayList<Employee> empList, ArrayList<Employee> results) {
        if (results.isEmpty()) {
            System.out.println("No records found.");
            return;
        }

        while (true) {
            System.out.println("\n--- Search Results ---");
            showAllRecords(results);

            System.out.println("\nSelect an option:");
            System.out.println("1. Add Another Criteria");
            System.out.println("2. Update");
            System.out.println("3. Exit to Main Menu");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addAnotherCriteria(empList, results);
                    break;
                case 2:
                    updateEmployee(empList, results);
                    break;
                case 3:
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void addAnotherCriteria(ArrayList<Employee> empList, ArrayList<Employee> currentResults) {
        search(currentResults);
    }

    private static void updateEmployee(ArrayList<Employee> empList, ArrayList<Employee> result) {
        System.out.println("\nUpdate:");
        System.out.println("1. Name");
        System.out.println("2. Age");
        System.out.println("3. Department");
        System.out.println("4. Designation");
        System.out.println("5. ReportTo");
        System.out.println("6. Back");
        System.out.print("Enter choice: ");

        int opt = sc.nextInt();
        sc.nextLine();

        switch (opt) {
            case 1:
                System.out.print("Enter new name: ");
                String name = sc.nextLine();
                for (Employee emp : result) {
                    emp.name = name;
                }
                System.out.println("Name Updated Successfully");
                break;
            case 2:
                System.out.print("Enter new Age: ");
                int age = sc.nextInt();
                sc.nextLine();
                for (Employee emp : result) {
                    emp.age = age;
                }
                System.out.println("Age Updated Successfully");
                break;
            case 3:
                System.out.print("Enter new name: ");
                String Dname = sc.nextLine();
                for (Employee emp : result) {
                    emp.department = Dname;
                }
                System.out.println("Department Updated Successfully");
                break;
            case 4:
                System.out.print("Enter new Designation: ");
                String dname = sc.nextLine();
                for (Employee emp : result) {
                    emp.designation = dname;
                }
                System.out.println("Designation Updated Successfully");
                break;
            case 5:
                System.out.print("Enter new ReportTo name: ");
                String Rname = sc.nextLine();
                for (Employee emp : result) {
                    emp.reportTo = Rname;
                }
                System.out.println("ReportTo Name Updated Successfully");
                break;
            case 6:
                return;

            default:
                System.out.println("Invalid choice");
        }
        System.out.println("Employee updated successfully.");
    }

    public static void removeEmployee(ArrayList<Employee> empList) {
        System.out.print("Enter Employee ID to remove: ");
        int id = sc.nextInt();
        sc.nextLine();

        Employee target = null;
        for (Employee e : empList) {
            if (e.id == id) {
                target = e;
                break;
            }
        }

        if (target == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.print("Replace this employee in reporting tree? (yes/no): ");
        String option = sc.nextLine();

        String replacement = target.reportTo;
        if (option.equalsIgnoreCase("yes")) {
            System.out.print("Enter replacement name: ");
            replacement = sc.nextLine();
        }

        empList.remove(target);
        for (Employee e : empList) {
            if (e.reportTo.equalsIgnoreCase(target.name)) {
                e.reportTo = replacement;
            }
        }
        System.out.println("Employee removed successfully.");
    }

    public static void reportTree(ArrayList<Employee> empList) {
        System.out.println("Enter the Name to Find Report Tree : ");
        String name = sc.nextLine();

        System.out.print(name);

        while (!name.equalsIgnoreCase("---")) {
            boolean found = false;

            for (Employee emp : empList) {
                if (emp.name.equalsIgnoreCase(name)) {
                    if (!emp.reportTo.equalsIgnoreCase("---")) {
                        System.out.print("->" + emp.reportTo);
                        name = emp.reportTo;
                    } else {
                        name = "---";
                    }
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println(" Not Found!");
                break;
            }
        }
    }

    public static void departmentSummary(ArrayList<Employee> empList) {
        System.out.println("Department summary feature is under construction.");
    }
}
