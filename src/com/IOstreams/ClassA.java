package com.IOstreams;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
public class ClassA {
    //ByteStream
    void fileOperation1() throws Exception {
      FileInputStream fis =new FileInputStream("D:\\file1.txt");
      System.out.println("Connection created");
      int i=0;
      while ((i= fis.read())!=-1){
          System.out.print((char)i);
      }
      fis.close();
    }
    //ByteStream

void fileOperation2() throws Exception{
      FileOutputStream fop= new FileOutputStream("D:\\file2.txt",true);
    System.out.println("Connection created");
    String msg="\nShrikant is awesome and handsome";
    byte arr[]=msg.getBytes();
    fop.write(arr);
    System.out.println("Data Transfered completed");
fop.close();
}
    //ByteStream

void  fileOperation3() throws Exception{
      FileInputStream fis=new  FileInputStream("D:\\image1.png");
   FileOutputStream fos =new FileOutputStream("D:\\image2.png");
    System.out.println("Connection created");

    int i=0;
   while((i=fis.read())!=-1){
       fos.write(i);
   }
   System.out.println("Copying Completed");
   fos.close();
   fis.close();
}
//characterStream
void fileOperarion4()throws Exception{
      FileReader fr=new FileReader("D:\\file1.txt");
   FileWriter fw =new FileWriter("D:\\file4.txt");
   int i=0;
   while((i=fr.read())!=-1){
       fw.write(i);
   }
}

    public static void main(String[] args) throws Exception{
        new ClassA().fileOperation3();
    }
}
