import java.util.Scanner;
class Process{
int id,bt,priority;
}
public class PriorityScheduling{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.print("Enter no.of processes:");
int n=sc.nextInt();
Process[] p=new Process[n];
for(int i=0;i<n;i++){
p[i]=new Process();
p[i].id=i+1;
System.out.print("Enter burst time for each process"+(i+1)+":");
p[i].bt=sc.nextInt();
System.out.print("Enter Priority time for each process"+(i+1)+":");
p[i].priority=sc.nextInt();

}
for(int i=0;i<n-1;i++){
for( int j=i+1;j<n;j++){
if(p[i].priority>p[j].priority){
Process temp=p[i];
p[i]=p[j];
p[j]=temp;
}
}
}
int[] wt=new int[n];
int[] tat=new int[n];
wt[0]=0;
for(int i=1;i<n;i++){
wt[i]=p[i-1].bt+wt[i-1];
}
for(int i=0;i<n;i++)
{
tat[i]=wt[i]+p[i].bt;
}
System.out.println("\nProcess \tPriority \tBursttime \tWaitingtime \tTurnaround\t");
for(int i=0;i<n;i++){
System.out.println(p[i].id+"\t\t"+p[i].priority+"\t\t"+p[i].bt+"\t\t"+wt[i]+"\t\t"+tat[i]);
}
sc.close();
}
}



