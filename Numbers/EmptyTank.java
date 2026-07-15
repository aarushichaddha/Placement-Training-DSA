// Given a tank with capacity C liters which is completely filled in starting. Everyday the tank is filled with l liters of water and in case of overflow extra water is thrown out. Now on i-th day i liters of water is taken out for drinking. We need to find out the day at which tank will become empty the first time.


package Numbers;

import java.util.Scanner;

public class EmptyTank {

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int capacity = sc.nextInt();
        int l = sc.nextInt();
        int day=1;

        int tank=capacity;

        while(tank>0){

            tank+=l;

            if(tank>capacity)
                tank=capacity;
            tank-=day;
            if (tank <= 0) {
                break;
            }
            day++;
        }

        System.out.println(day);


    }
    
}
