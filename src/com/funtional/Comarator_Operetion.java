package com.funtional;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Comarator_Operetion {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		List<String> name=Arrays.asList("varun","kiran","raj","suresh","ravi","vinay","manoj","sumanth","darshan");
		Collections.sort(name, (a,b)->a.compareTo(b));
		System.out.println(name);

	}

}
