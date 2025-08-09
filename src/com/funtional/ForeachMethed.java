package com.funtional;

import java.util.Arrays;
import java.util.List;

public class ForeachMethed {
	public static void main(String[] args) {
		List<String> movie=Arrays.asList("sdfb","iefh","iufh","asiufh","siegn","uyefawe","eifuh","ehrf","awieufh");
		movie.forEach(System.out::println);
		System.out.println(" ");
		movie.forEach(m->System.out.println(m));
	}
}
