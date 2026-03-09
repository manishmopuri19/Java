package interview.java;

public class Employee {
    String name;
    int  salary;

    Employee(String name,int salary){
        this.name=name;
        this.salary=salary;

    }
  
    
}
 class Main{
    public static void main(String[] args) {
        
        Employee[] employee = {
            new Employee("Manish", 20000),
            new Employee("Kalyan", 50000),
            new Employee("Akash", 40000),
            new Employee("Varma", 3000)
        };
        int first_max=Integer.MIN_VALUE;
        int second_max=Integer.MIN_VALUE;
        int third_max=Integer.MIN_VALUE;

       for(Employee emp:employee){
        if(emp.salary>first_max){
            third_max=second_max;
            second_max=first_max;
            first_max=emp.salary;
        }
        else if(emp.salary<first_max && emp.salary>second_max){
            third_max=second_max;
            second_max=emp.salary;
        }
        else if(emp.salary<second_max && emp.salary>third_max){
            third_max=emp.salary;

        }
       }
       for(Employee emp:employee){
        if(emp.salary==third_max){
            System.out.println("the employee name is "+emp.name);
        }
       }
       for (Employee emp : employee) {
        System.out.println(emp.name + " " + emp.salary);
    }
    for(int i=0;i<employee.length;i++){
        System.out.println(employee[i]);
        

    }
        
    }
}
