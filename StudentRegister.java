import java.util.*;
import java.util.Scanner;

class Student {
    String name;
    int age;

   ArrayList<String> readData( int num) {
       Scanner sc = new Scanner(System.in);
        ArrayList<String> dataList = new ArrayList<>();
        for (int i = 0; i < num; i++) {
            System.out.println("Enter name and age of student");
            String name = sc.next();
            int age = sc.nextInt();
            dataList.add(name + " " + age);
        }
        System.out.println("Data is " + dataList);
        return dataList;
    }

    void check(ArrayList<String> dataList, Scanner sc) {
        while (true) {
            System.out.println("Press 1 to add, 2 to remove, 0 to exit:");
            int n = sc.nextInt();

            if(n==1) {
          
                    System.out.println("Enter number of students to add:");
                    int num1 = sc.nextInt();
                    for (int i = 0; i < num1; i++) {
                        System.out.println("Enter name and age of student:");
                        String name = sc.next();
                        int age = sc.nextInt();
                        dataList.add(name + " " + age);
                    }
                    System.out.println("New data added: " + dataList);
            
                }else if(n==2){
    
                    System.out.println("Enter index number to remove:");
                    int idx = sc.nextInt();
                    if (idx >= 0 && idx < dataList.size()) {
                        dataList.remove(idx);
                        System.out.println("Data after removal: " + dataList);
                    } else {
                        System.out.println("Invalid index!");
                    }
         }

                else if(n==0){
                    
                                    System.out.println("Exiting...");
                    return; 

                }
else{
    
                    System.out.println("Invalid option! Try again.");
}
            }
        }
    }


class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s1 = new Student();

        System.out.println("Enter number of students:");
        int num = sc.nextInt();

        ArrayList<String> student = s1.readData(num);
        s1.check(student, sc); 
    }
}
