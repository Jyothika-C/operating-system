import java.util.Scanner;
public class MFT{
public static void main(String[] args){
int totalMemory,blockSize,noOfBlocks,noOfProcess;
int processSize;
Scanner sc=new Scanner(System.in);

System.out.print("enter total memory size:");
totalMemory=sc.nextInt();

System.out.print("enter block size:");
blockSize=sc.nextInt();

noOfBlocks=totalMemory/blockSize;

System.out.print("total number of blocks:\n"+noOfBlocks);

System.out.print("enter  number of processes:");
noOfProcess=sc.nextInt();

for(int i=1;i<=noOfProcess;i++){
System.out.print("enter memory required for procesS" +1+ ":");
processSize=sc.nextInt();

if(processSize<=blockSize && noOfBlocks>0)
{
System.out.println("process"+i+"is allocated memory.");
noOfBlocks--;
}else{
System.out.println("process"+i+" cannot be allocated memory.");
}
}
sc.close();
}
}