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
      Tag tag1=new Tag();
      int count5=m5.groupCount();
      if(count5!=4){
        System.out.println("error parsing "+m5+" at "+j5);
      }
      String tagname=m5.group(2);
      Tag.tagType tagtype=Tag.tagType.ERROR;
      if(m5.group(1).equals("</")&&m5.group(4).equals(">")){
        tagtype=Tag.tagType.END;
      }else if(m5.group(1).equals("<")&&m5.group(4).equals("/>")){
        tagtype=Tag.tagType.STANDALONE;
      }else if(m5.group(1).equals("<")&&m5.group(4).equals(">")){
        tagtype=Tag.tagType.START;
      }
      tag1.tagName=tagname;
      tag1.tagType1=tagtype;
      System.out.println("tagname: "+tagname);
      System.out.println("tagtype: "+tagtype);
      Matcher m4=p4.matcher(m5.group(3));
      System.out.println("will parse "+m5.group(3));
      int j=0;
      while(m4.find(j)){
        int count4=m4.groupCount();
        if(count4!=2){
          System.out.println("error parsing "+m5.group(3)+" at position "+j);
        }
        tag1.parmName.add(m4.group(1));
        tag1.parmValue.add(m4.group(2));
        System.out.println(m4.group(1)+" "+m4.group(2));
        j=m4.end();
      }
      String printstring=tag1.formattedTag();
      System.out.println("Reconstituted tag: "+printstring);
      j5=m5.end();
    }
  }
}
