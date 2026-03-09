class SortingEmployee {
    String name;
    int salary;

    SortingEmployee(String name, int salary){
        this.name=name;
        this.salary=salary;

    }

}

public class Main{
    public static void main(String[] args) {
        SortingEmployee[] employees={new SortingEmployee("manish", 3000),
                                     new SortingEmployee("akash", 1000),
                                     new SortingEmployee("charan", 2500),
                                     new SortingEmployee("kalyan", 6000)};

                                     for(int i=0;i<employees.length;i++){
                                        for(int j=i;j<employees.length;j++){
                                            if(employees[i].salary>employees[j].salary){
                                                SortingEmployee temp=employees[i];
                                                employees[i]=employees[j];
                                                employees[j]=temp;

                                              /*  String tempName = employees[i].name;
                                                employees[i].name = employees[j].name;
                                                employees[j].name = tempName; */

                                            }
                                        }
                                     }

for (SortingEmployee emp : employees) {
System.out.println(emp.name + " " + emp.salary);
                                  
     }
    }
}
