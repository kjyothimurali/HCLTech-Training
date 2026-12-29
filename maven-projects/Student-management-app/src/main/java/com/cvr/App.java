package com.cvr;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "-----Student Details-----" );
        Student s1=new Student("KJM","CSE");
        Student s2=new Student("Tharun","ECE");
        System.out.println(s1);
        System.out.println(s2);
        FindFactorial f=new FindFactorial();
        System.out.println(f.factorial((5)));
    }
}
