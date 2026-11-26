package com.example.oops;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class buffered {
    public static void main(String[] args) throws IOException {
        //InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String name = br.readLine();
        System.out.println(name);
    }
}

/*
1. Aadarsh
2. OS Buffer (ASCCI value)
3. System.in (InputStream) recieves bytes
4. InputStreamReader --> Stream of bytes in to stream of  characters
    ('a','a','d','a','r','s','h')
5. BufferedReader -- > readLine --> Aadarsh --> name
6. Aadash -->o/p
*/
