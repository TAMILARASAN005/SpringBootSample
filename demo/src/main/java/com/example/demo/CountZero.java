package com.example.demo;

import java.util.*;

public class CountZero {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String num=sc.nextLine();
        int countZero=0;
        for(int i=0;i<num.length()-1;i++){
            char c=num.charAt(i);
            if(c=='0'){
                countZero++;
                num+=num.replace('0','k');

            }

        }
    }

}
