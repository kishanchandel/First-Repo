package org.example;

public class Freq {
    public static void main(String[] args){
        String str="aaabbcc";
        StringBuilder sb = new StringBuilder();
        int i=0;
        while(i<str.length()){
            char ch = str.charAt(i);
            int count=0;
            while(i<str.length()&&str.charAt(i)==ch){
                count++;
                i++;
            }
            sb.append(ch).append(count);
        }
        System.out.println(sb.toString());
    }
}
