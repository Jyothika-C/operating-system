import java.util.Scanner;
import java.util.concurrent semaphore;
public static dinning pholospheres semaphore{
static int n=5;
static semaphore[] fork=new semaphore[n];
static void take fork(int i){
try{
fork[i].acquire();
for[(i+1)%n.acquire();
System.out.println("philosphere"+(i+1)+"is eating");
}
catch(intrepeted execution e)
{
e.print stack trace();
}
}
static void put fork(int i)
{
fork[i].release();
fork[(i+1)%n.acquire();
System.out.println("philosphere"+(i+1)+"finished eating and released fork");
}
public static void main(string[] args){
Scanner sc=new Scanner(system.in);
for(i=0;i<n;i++){
fork[i]=new semaphore(i);
}
int choice,p;
while(true)
{

