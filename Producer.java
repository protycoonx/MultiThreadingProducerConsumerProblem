package com.MultiThreading.ProducerConsumer;

public class Producer  extends Thread{
	Resource resource;
	Producer(Resource resource){
		this.resource=resource;
	}
	
	
	
	
	public void run() {
		for(int i=1;i<=10;i++) {
			try {
			resource.produce(i);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}
