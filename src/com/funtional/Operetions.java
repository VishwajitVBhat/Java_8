package com.funtional;
@FunctionalInterface
interface Calculotion{
	int calulation(int a,int b);

}
public class Operetions {
 public static void main(String[] args) {
	 Calculotion add=(x,y)->x+y;
	 Calculotion sub=(o,p)->o-p;
	 Calculotion mul=(e,f)->e*f;
	 Calculotion div=(j,k)->j/k;
	 System.out.println(add.calulation(10, 20));
	 System.out.println(sub.calulation(100, 50));
	 System.out.println(mul.calulation(110, 100));
	 System.out.println(div.calulation(100, 20));
}
}
