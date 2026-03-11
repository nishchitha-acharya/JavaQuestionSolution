
public class CheckFrequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      String str ="automation";
     String checked ="";
     
     for(int i=0;i<str.length();i++)
     {
    	 char ch = str.charAt(i);
    	 if(checked.indexOf(ch)==-1) {
    		 int count=0;
    	
    	 for(int j=0;j<str.length();j++)
    	 {
    		
    		 if(ch==str.charAt(j))
    		 
    			 count++;
    			// break;
    		 
    	 }
    	 System.out.println(ch+"and "+count);
    	 checked=checked+ch;
    		 
    	 }
    	
    	 
     }
     
	
		
		
	}

}
