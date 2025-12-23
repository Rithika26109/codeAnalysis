package com.example.codeanalysis;


public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome to the Maven code analysis sample project!");

        SmellyExample example = new SmellyExample();
        example.addName(" Alice ");
        example.addName("");
        example.overlyComplexMethod();

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
        }

        NullHandlingExample nullExample = new NullHandlingExample();
        int result = nullExample.countNames(null);
        System.out.println("Result for null list: " + result);

        CollectionsExample collectionsExample = new CollectionsExample();
        collectionsExample.add("  first ");
        collectionsExample.add("");
        System.out.println("Internal list size: " + collectionsExample.getInternalListDirectly().size());

        ResourceLeakExample resourceLeakExample = new ResourceLeakExample();
        try {
            int lines = resourceLeakExample.countLines("pom.xml");
            System.out.println("Lines in pom.xml: " + lines);
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}

