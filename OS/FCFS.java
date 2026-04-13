import java.io.*;
import java.util.*;
import java.lang.*;
public class FCFS
{
public static void main(String[] args){
   int n=3;
   int bt[]={7,9,4};
   int wt[]=new int[n];
   int tat[]=new int[n];
   wt[0]=0;
   for(int i=1;i<n;i++) 
     wt[i]=wt[i-1]+bt[i-1];
   for(int i=0;i<n;i++)
     tat[i]=wt[i]+bt[i];
System.out.println("PID \t BT \t WT \t TAT");
for(int i=0;i<n;i++)
System.out.println((i+1)+"\t"+bt[i]+"\t"+wt[i]+"\t"+tat[i]);
}
}
