/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.intexus.regexp;

import java.util.ArrayList;

/**
 *
 * @author avillarr
 */
public class Tag{

  /**
   * Type of tag
   */
  public enum tagType{ ERROR,START,END,STANDALONE};
  public String tagName;
  public tagType tagType1;
  public ArrayList<String>parmName;
  public ArrayList<String>parmValue;
  public Tag(){
    this.tagType1=tagType.ERROR;
    this.tagName="";
    this.parmName=new ArrayList<>(10);
    this.parmValue=new ArrayList<>(10);
  }
  
  public String formattedTag(){
    StringBuilder s=new StringBuilder();
    if(this.tagType1!=tagType.END){
      s.append("<");
    }else{
      s.append("</");
    }
    s.append(this.tagName);
    if(!this.parmName.isEmpty()){
      s.append(" ");
    }
    int size1=this.parmName.size();
    for(int i=0;i<size1-1;i++){
      s.append(this.parmName.get(i));
      s.append("=\"");
      s.append(this.parmValue.get(i));
      s.append("\" ");
    }
    if(size1>0){
      String s1=this.parmName.get(size1-1);
      s.append(s1);
      s.append("=\"");
      s.append(this.parmValue.get(size1-1));
      s.append("\"");
    }
    if(this.tagType1!=tagType.STANDALONE){
      s.append(">");
    }else{
      s.append("/>");
    }
    return s.toString();
  }
}
