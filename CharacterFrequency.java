import java.util.HashMap;
public class CharacterFrequency{
	public static void main(String[]args){
		 String s = "abracadabra";
		 
		 HashMap<Character, Integer> map = new HashMap<>();
		 for( char c:s.toCharArray()){
		 	map.put(c, map.getOrDefault(c,0)+1);
		 }
		 System.out.println(map);
	}}

