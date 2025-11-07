package h3;

public class H3_main {
	static int max = 5;
	static int fix = 2;
	static int wartend = 12;
	static boolean istVoll = false;
	public static void main(String[] args) {
		while(wartend>0 && (max-fix)>0) {
			wartend = wartend-1;
			fix = fix+1;
		}
	if(max==fix) {
		istVoll = true;
	}
	else {
		istVoll = false;
	}
	System.out.println("wartend:" + wartend);
	System.out.println("istVoll?" + istVoll);
	System.out.println("max : " + max);
	System.out.println("fix : " + fix);
	}
}
