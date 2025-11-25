public class PalindromCheck{
		public static void main(String[]args){
		 String val= "leveewfl";
		 boolean flag=false;
		 for(int i =0; i< val.length()/2;i++){
		 	if (val.charAt(i) == val.charAt(val.length()-1-i)){
		 	  flag=true;
		 	  System.out.println("the value is palindrom");
		 	  break;
		 	}
		 	else{
		 	System.out.println("the value is nott palindrom");}
		 } 
		}
}
