package JavaTest;

import java.util.Arrays;
import java.util.List;

import org.testng.annotations.Test;

public class testStream {
	
	@Test
	public void streammap() {
		
		String[] names = {"Rohit","Alekha","Ram","Adam","Aakash"};
		
		List<String> name1=Arrays.asList(names) ;
		
//		name1.stream().filter(s->s.startsWith("A")).forEach(s->System.out.println(s));
		
	
		name1.stream().filter(s->s.startsWith("A")).sorted().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		
		

}
}