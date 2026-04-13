import java.util.Scanner;
public class Process{
int id,bt,priority;
}
 public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("enter number of processes:");
int n=sc.nextInt();
Process[] P=new Process[n];
for(int i=0;i<n;i++){
p[i]=new Process();
p[i].id=i+1;
System.out.println("enter burst time for each process+(i+1)+":");

p[i].bt=sc.nextInt();

}
for(int i=0;i<n-1;i++){
for(int i=0;i<n;i++)







System.out.println("enter time quantum:");
int quantum=sc.nextInt();1
int time=0;
boolean done;
do{
done=true;
for(int i=0;i<n;i++){
if((rt[i]>0)){
done=false;
if(rt[i]>quantum){
time+=quantum;
rt[i]-=quantum;
}
else
{
time+=rt[i];
wt[i]=time-bt[i];
rt[i]=0;
}
}
}
}while(!done);
for(int i=0;i<n;i++){
tat[i]=bt[i]+wt[i];
}
System.out.println("\n P \tBT\tWT\tTAT");
for(int i=0;i<n;i++){
System.out.println((i+1)+"\t\t"+bt[i]+"\t\t"+wt[i]+"\t\t"+tat[i]);
}
sc.close();
}
}

