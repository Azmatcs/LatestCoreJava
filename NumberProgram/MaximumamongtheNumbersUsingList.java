package NumberProgram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MaximumamongtheNumbersUsingList {

	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(3,6,9,10);
		System.out.println(Collections.max(list));
		 
		List<Integer> li=new ArrayList();
		li.add(6);
		li.add(8);
		li.add(11);
		
		System.out.println(Collections.max(li));
	}

}
