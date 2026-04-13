import java.util.Scanner;
import java.util.concurrent.Semaphore;
public class DiningPhilosphersSemaphore{
static int n=5;
static Semaphore[] Fork=new Semaphore[n];
static void takeFork(int i){
try{
Fork[i].acquire();
Fork[(i+1)%n].acquire();
System.out.println("philosphere"+(i+1)+"is eating");
}catch(InterruptedException e){
e.printStackTrace();
}
}
static void putFork(int i){
Fork[i].release();
Fork[(i+1)%n].release();
System.out.println("Philosphere"+(i+1)+"finished eating and released fork");
}
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
for(int i=0;i<n;i++){
Fork[i]=new Semaphore(1);
}
int choice,p;
while(true){
System.out.println("\n*****dining philosphere menu****");
System.out.println("\n 1.philospher want to eat ");
System.out.println("\n 2.philospher finished eating ");
System.out.println("3.exit");
System.out.println("enter your choice:");
choice=sc.nextInt();
switch(choice){
case 1:
System.out.println("enter philospher number (1-5):");
p=sc.nextInt()-1;
takeFork(p);
break;
case 2:
System.out.println("enter philospher number (1-5):");
p=sc.nextInt()-1;
putFork(p);
break;
case 3:
System.out.println("exiting program..........");
System.exit(0);
default:
System.out.println("invalid choice!");
}
}
}
}