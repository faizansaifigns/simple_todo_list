import com.sun.security.jgss.GSSUtil;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        TaskDAO dao=new TaskDAO();
        while (true){
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4. Mark as Completed");
            System.out.println("5. Exit");
            int choice= sc.nextInt();
            sc.nextLine(); // Consume newline
            switch (choice){
                case 1:
                    System.out.print("Enter Task Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Task Description: ");
                    String description = sc.nextLine();
                    dao.addTask(new Task(title, description));
                    break;
                case 2:
                    dao.viewTasks();
                    break;
                case 3:
                    System.out.print("Enter Task ID to delete: ");
                    int deleteId = sc.nextInt();
                    dao.deleteTask(deleteId);
                    break;
                case 4:
                    System.out.print("Enter Task ID to mark as completed: ");
                    int completeId = sc.nextInt();
                    dao.markAsCompleted(completeId);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

}
