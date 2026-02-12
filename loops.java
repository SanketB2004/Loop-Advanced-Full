import java.util.Scanner;

public class loops {

    public static void main(String[] args) {

        // sc = new Scanner(System.in);

        // int a = sc.nextInt();
        // int ntimesnumberprint = sc.nextInt();

        // int i ;

        // for ( i = 19 ; i <= 190; i++) {

        // if(i%19 == 0) System.out.println(i);
        // }
        // System.out.println(i);
        // int i;
        // for ( i = 19; i <= 190; i+=19) {
        // System.out.println(i);
        // }
        // System.out.println(i);
        // int count = 1;
        // for (int i = 4; count <= 9; i+=3) {
        // System.out.println(i);
        // count++;
        // }

        // q gemotrical progration

        // int count = 1 ;

        // int store = 2;

        // int a = 9;

        // for (int i = 1; i <= a; i++) {

        // System.out.println(count);

        // count *= store;

        // }

        // Break Stetament

     // FACTOR QUESTION highest factor check example this is 
//      int high = 1;
// int n = sc.nextInt();
// for (int i = n-1; i >= 1; i--) {
//     if (n % i == 0) {
//         high = i ;
//         break ;
// }
// }

// System.out.println(high); 
// continuee statement 

// 2 3 4 6 8 9 .......

// for (int i = 1; i <= 100; i++) {
    
//     if (i == 14 || i == 27) continue;
    
//     if(i%2==0 || i%3==0)

//         System.out.println(i);
    

        
    
// }

// while loop

// int i = 1;
// while (i<=10) {
//     System.out.print(i+" ");
//     i++;
// }

//Do-While Loop // Note : One Time Print Any Condition
// int i = 1;
// do {
//     System.out.print(i+" ");
//     i++;
// } while (i<=0);
// predict the output
int x = 4, y=0;

while (x>=0) {
    x--;
    y++;
    if(x==y)
        continue;
    else
        System.out.println(x+""+y);
}
    }

}