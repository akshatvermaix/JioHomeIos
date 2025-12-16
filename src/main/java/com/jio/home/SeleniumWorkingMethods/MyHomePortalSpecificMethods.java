package com.jio.home.SeleniumWorkingMethods;

public class MyHomePortalSpecificMethods {

    public static void main(String[] args){
        String s="[[XmlClass class=com.jio.home.Setup.BaseClass]]";
        String[] sa=s.split("\\.");
        String k=sa[sa.length-1].replaceAll("]","");
        System.out.println(k);
    }
}
