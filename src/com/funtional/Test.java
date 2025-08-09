package com.funtional;

@FunctionalInterface
interface Demo{
	void display(int a,int b);
}
public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Demo d1=new Demo(){
    	  @Override
    	  public void display(int a,int b) {
    		  System.out.println("happy frinds");
    		  System.out.println(a-b);
    	  }
      };
      
      
      
      Demo d2=(a,b)->{
    	 System.out.println("hiiii");
    	 System.out.println(a+b);
      };
      d1.display(20,10);
      d2.display(30,10);
	}
    
}
