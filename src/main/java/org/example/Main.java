package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.TreeSet;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        TreeSet<Judet> judet=new TreeSet<>();

        try(Scanner sc=new Scanner(new File("judete.txt"))){
            while(sc.hasNextLine()){
                String[] line=sc.nextLine().split(" ");
                String code=line[0];
                String name=line[1];
                String region=line[2];
                int nrLoc=Integer.parseInt(line[3]);
                int surface=Integer.parseInt(line[4]);
                judet.add(new  Judet(code,name,region,nrLoc,surface));
            }
        }
        catch(FileNotFoundException e){
            System.out.println("File not found");
        }
        afisare(judet);
        try(PrintWriter pw=new PrintWriter("output.txt")){
        for(Judet j:judet) {
            pw.println(j.toString());
            pw.println();
        }

        }
        catch(FileNotFoundException e){
            System.out.println("File not found");
        }
        try(Scanner sc=new Scanner(new File("search.txt"))){
        //PrintWriter pw=new PrintWriter("output.txt")){
            while(sc.hasNextLine()){
                String sir=sc.nextLine();
                for(Judet j:judet){
                    if(j.getCod().toLowerCase().contains(sir) || j.getNume().toLowerCase().contains(sir) || j.getRegiune().toLowerCase().contains(sir)){
                      // pw.println(j);
                     //  pw.println();
                    }
                }
            }
        }
        catch (FileNotFoundException e){
            System.out.println("File not found");
        }
    }
    static void ScrieFisier(Judet j){
        try(PrintWriter pw=new PrintWriter("output.txt")){

                pw.println(j);
                pw.println();

        }
        catch(FileNotFoundException e){
            System.out.println("File not found");
        }
    }
    static void afisare(TreeSet<Judet> treeSet){
        for(Judet j:treeSet){
            System.out.println(j);
        }
    }
}
