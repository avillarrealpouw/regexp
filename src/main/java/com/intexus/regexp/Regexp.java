/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.intexus.regexp;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author avillarr
 */
public class Regexp{

  public static void main(String[] args){
    Pattern p5=Pattern.compile("(</|<)([a-zA-Z]+) *([^>]*?)(/>|>)");
    Pattern p4=Pattern.compile("([a-zA-Z]+)=\"([^\"]*)\" *",Pattern.DOTALL);
    String s5="<command name=\"reset\" parm=\"xx\" parmx=\"zzzzzz\"/><command name=\"feed\" parmfeed=\"yyyy\" parmfeedx=\"33333\"/>";
    Matcher m5=p5.matcher(s5);
    boolean end5=false;
    int j5=0;
    boolean found5;
    while(found5=m5.find(j5)){
      int count5=m5.groupCount();
      for(int i5=0;i5<=count5;i5++){
        String str5=m5.group(i5);
        System.out.println(str5);
      }
      String tagname=m5.group(2);
      int tagtype=0;
      if(m5.group(1).equals("</")&&m5.group(4).equals(">")){
        tagtype=1;
      }else if(m5.group(1).equals("<")&&m5.group(4).equals("/>")){
        tagtype=2;
      }else if(m5.group(1).equals("<")&&m5.group(4).equals(">")){
        tagtype=3;
      }
      System.out.println("tagname: "+tagname);
      System.out.println("tagtype: "+tagtype);
      Matcher m4=p4.matcher(m5.group(3));
      System.out.println("will parse "+m5.group(3));
      int j=0;
      while(m4.find(j)){
        int count4=m4.groupCount();
        System.out.println("items: "+count4);
        for(int i=1;i<=count4;i++){
          String s4=m4.group(i);
          System.out.print("m4.group("+i+") "+s4+" ");
        }
        System.out.println();
        j=m4.end();
      }
      j5=m5.end();
    }
  }
}
//        String hay="<command name=\"reset\" other=\"something\" more=\"more and more\"/>\r\n";
//        Matcher m=p3.matcher(hay);
//        boolean found=m.find(0);
//        System.out.println(found?"yes":"no");
//        int count = m.groupCount();
//        System.out.println(count);
//        for(int i=0;i<=count;i++){
//          System.out.println(m.group(i));
//        }
