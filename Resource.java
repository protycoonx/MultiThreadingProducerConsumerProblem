package com.MultiThreading.ProducerConsumer;

public class Resource {
	int data;
	boolean status=false;
	
	synchronized public void produce(int produceddata) throws InterruptedException {
		if(status==true) {
			wait();
		}
		Thread.sleep(500);
		data=produceddata;
		System.out.println("produced:"+data);
		status=true;
		notify();
		
	}
	
	synchronized  public  void consume() throws InterruptedException {
		if(status==false) {
			wait();
		}
		Thread.sleep(500);
		System.out.println("consumed:"+data);
		status=false;
		notify();//Wakes up a single thread that is waiting on this object's monitor
	}
	
}
