package NumberProgram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Practice {
	public static void main(String[] args) {
		
System.out.println(rm(30,5));
	}

public static int rm(int max,int min) {
	Random r=new Random();
	return r.nextInt(max-min+1)+min;

}}
