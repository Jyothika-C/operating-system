import java.util.*;
public class ProducerConsumer{
public static void main(String[] args){
Scanner scan=new Scanner(System.in);
int[] buffer=new int[10];
int bufsize,in,out,produce,consume,choice=0;
in=0;
out=0;
bufsize=10;
do{
System.out.println("1.Produce\t2.consume\t3.exit");
System.out.print("Enter your choice: ");
choice=scan.nextInt();
switch(choice){
case 1:
if((in+1)%bufsize==out){
System.out.println("\nBuffer is Full");
}
else{
System.out.println("\nEnter the value");
produce=scan.nextInt();
buffer[in]=produce;
in=(in+1)%bufsize;
}
break;
case 2:
if(in==out){
System.out.println("\nBuffer is empty");
}
else{
consume=buffer[out];
System.out.println("\nthe consumed value is: "+consume);
out=(out+1)%bufsize;
}
break;
}
}while(choice!=3);
}
}

	

