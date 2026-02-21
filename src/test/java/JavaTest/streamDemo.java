package JavaTest;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.Assert;
import org.testng.annotations.Test;

public class streamDemo {
	

	@Test
	public void test1() {
		
		ArrayList<String> names = new ArrayList<String>();
		names.add("rohit");
		names.add("Adam");
		names.add("Akash");
		names.add("sagar");
		names.add("payal");

		int count =0;
		for (int i = 0; i < names.size(); i++) {
			String actual = names.get(i);
			if(actual.startsWith("A")) {
					
				count++;
			}
			
		}
		
		System.out.println(names);
		System.out.println(count);
		
	}
	
	
	@Test
	public void s_stream() {
		
		ArrayList<String> names = new ArrayList<String>();
		names.add("rohit");
		names.add("Adam");
		names.add("Akash");
		names.add("sagar");
		names.add("payal");
		
		Long c = names.stream().filter(s->s.startsWith("A")).count();
		System.out.println(c);
		
		names.stream().filter(s->s.startsWith("A")).forEach(s->System.out.println(s));
		
	}
	
	
	
	@Test
	public void nameUpper() {
		
		
		
		Stream.of("Rohit","Anjali","Ram","Akash","Perinba","Balaji").filter(s->s.startsWith("A")).map(s->s.toUpperCase())
		.forEach(s->System.out.println(s));
	}
	
	 @Test
	public void nameArrayL() {
		 
		 ArrayList<String> names = new ArrayList<String>();
			names.add("Rohith");
			names.add("Adam");
			names.add("Akshay");
			names.add("sagar");
			names.add("payal"); 
		 
		List<String> names1= Arrays.asList("Rohit","Anjali","Ram","Akash","Perinba","Balaji");
		
//		names1.stream().filter(s->s.startsWith("A")).sorted().forEach(s->System.out.println(s));
		
		
		Stream<String> name2= Stream.concat(names.stream(), names1.stream());
		
//		name2.sorted().forEach(s->System.out.println(s));
		
		boolean flag =name2.anyMatch(s->s.equalsIgnoreCase("Balaji"));
		
		System.out.println(flag);

		Assert.assertTrue(flag);
		
		}
	 
	 @Test
	 public void name() {
		
	List<String> ls=  Stream.of("Rohit","Anjali","Ram","Akash","Perinba","Balaji","Adam","Abay").filter(s->s.startsWith("A")).sorted().map(s->s.toUpperCase())
	.collect(Collectors.toList());
	
	System.out.println(ls.get(1));
	

	}
	 
	 
}
 
	
