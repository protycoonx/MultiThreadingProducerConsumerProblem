package com.MultiThreading.ProducerConsumer;

public class Consumer extends Thread{
	Resource resource;
	Consumer(Resource resource){
		this.resource=resource;
	}
	
	
	
	public void run()  {
		for(int i=1;i<=10;i++) {
				try {
					resource.consume();
				} catch (InterruptedException e) {
					
					e.printStackTrace();
				}
	
		}
	}
}
