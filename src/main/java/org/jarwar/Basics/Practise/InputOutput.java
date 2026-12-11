package org.jarwar.Basics.Practise;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class InputOutput {

    public static void main(String[] args) throws IOException {
        System.out.println("Hello Thuppas!!");

        //scanner
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s2 = br.readLine();



        System.out.println(s + s2);


    }

}

