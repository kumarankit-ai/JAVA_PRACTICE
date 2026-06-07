import java.util.Scanner;

public class First {
public static void main(String[]args){
    Scanner sc= new Scanner(System.in);
    int N= sc.nextInt();
double sum = 0;
int count = 0;
for (int i=0;i<N;i++){
    int r = sc.nextInt();
    
    if(r>=0){
        sum += r;
        count++;
    }
}    if(count != 0){
System.out.printf("%.1f",sum / count);
}
else {
    System.out.println("0.0");
}
}
 
}
