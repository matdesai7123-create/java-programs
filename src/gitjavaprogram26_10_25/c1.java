package gitjavaprogram26_10_25;

import java.util.HashMap;
import java.util.Set;

public class c1 {
	
	public static void main(String[] args) {
		//occurance of each character
		
		String name="abcba";
		
		HashMap<Character, Integer> mp=new HashMap<Character, Integer>();
		
		for(int i=0; i<=name.length()-1; i++) {
			
		char s1 = name.charAt(i);
		if(mp.containsKey(s1)) {
			
			mp.put(s1, mp.get(s1)+1);
		}
		else {
			
			mp.put(s1, 1);
		}
		}
		Set<Character>Allkey =mp.keySet();
		for(Character key:Allkey) {
			
			System.out.println(key+" ="+mp.get(key));
		}
	}

}
