package main;

public class builderProcess {
	
	public static void main(String[]args) {
		
		ProcessBuilder processo = new ProcessBuilder("notepad.exe");
		
		try {
			processo.start();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	
}
