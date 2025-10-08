package com.Demo;

interface vehicle {
	int gear=1;
	int speed =30;
	int breaks =0;
	void speedUp(int b);
	void gearChange(int a);
	void applyBreak();
}


class Bicycle implements vehicle{

	
	@Override
	public void gearChange(int a) {
		
		System.out.println("gear change : "+gear+a);
	}

	@Override
	public void applyBreak() {
		System.out.println("applying breaks : "+breaks);
		
	}

	@Override
	public void speedUp(int b) {
		System.out.println("Speed up : "+speed+b);
		
	}
	
}
class car implements vehicle{

	@Override
	public void speedUp(int b) {
		System.out.println("speed up "+(speed+b));
		
	}

	@Override
	public void gearChange(int a) {
		System.out.println("gear change : "+ gear+a);
		
	}

	@Override
	public void applyBreak() {
		System.out.println("applying the breaks");
		
	}
	
}

public class Interface_Assinment4 {
	public static void main(String[] args) {
		
		car c=new car();
		c.speedUp(20);
		
	}

}
