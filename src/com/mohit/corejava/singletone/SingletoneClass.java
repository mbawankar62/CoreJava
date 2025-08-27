package com.mohit.corejava.singletone;

class Singleton {

	//Static variable reference of single_instance of type Singleton
	//private static Singleton single_instance = new Singleton();//eager loading
    private volatile static Singleton single_instance = null ;
  
   // public String s;
  
    private Singleton()
    {
    	//s = "Hello I am a string part of Singleton class";
        System.out.println("inside private Constructor");
    }
  
    // Static method
    // Static method to create instance of Singleton class
    /***
     * method is not syncronized so if new thread coming to getInstance()
     * everytime it will be new object for every thread
    */
    /*
     *it will be performance issue because we are blocking complete method
     *so T1 go t2 will wait
     */
    //public synchronized  Singleton  getInstance() 
    public static  Singleton  getInstance()
    {
    	/*
    	 * this 2 lines is causing issue for multiple thread if it is not synchronized ,
    	 * that t1 and t2 comes ,t1 is creating object while t2 will create object like that
    	 * to overcome we need to synchronized method, but it will be performance issue.
    	 * So, we can synchronized this block by double check.
    	 * https://www.youtube.com/watch?v=p4UbfBRpke0&ab_channel=CodeDecode
    	 */
    	
    	/*
		 * now t1,t2 will come ,but lets see t1 already created object but still t2,t3,t4 ...
		 * need to go this method/block to check
		 */
        if (single_instance == null) 
        	
        	//synchronized is required only first time when application is running after that none of thred
        	//will create object 
        	synchronized (Singleton.class) {
        		/*
        		 * now t1,t2 will come t1 will excecute and when t2 will come
        		 * it will see instance is already created , so it will come out of this block
        		 */
        		/*
        		 * But still it will break singletone pattern 
        		 * consider t1 come it was excecuting this if condition but t2 come and snach the cpu from t1
    
        		 * so t2 come and created the object , and after that t1 come and took controll from t2 and created
        		 * the object as object creation happens on cache and might not updated in db
        		 * so to overcome this we need to use volatile modifier so write will happen , then read will happen.
        		 */
        		if (single_instance == null) {
        			single_instance = new Singleton();
        		}
			}
        return single_instance;
    }
    
    public void showMessage() {
        System.out.println("Hello from Singleton!");
    }
}

public class SingletoneClass {
	
    // Main driver method
    public static void main(String args[])
    {
        /*
    	Thread t1 = new Thread(new Runnable() {

			@Override
			public void run() {
				 Singleton x = Singleton.getInstance();
			}
    		
    	});
    	
    	Thread t2 = new Thread(new Runnable() {

			@Override
			public void run() {
				 Singleton x = Singleton.getInstance();
			}
    		
    	});
    	
    	t1.start();
    	t2.start(); */
    	
 
    	//1st way ::
    	Runnable r1 =()->{
			System.out.println("inside runnable r1 thread run method");
			 Singleton x1 = Singleton.getInstance();
			 System.out.println("Hashcode of r1 is " + x1.hashCode());
		};
		
		Runnable r2 =()->{
			System.out.println("inside runnable r2 thread run method");
			 Singleton x2 = Singleton.getInstance();
			 System.out.println("Hashcode of r2 is " + x2.hashCode());
		};
		
		Thread th1 = new Thread(r1);
		th1.start();
		Thread th2 = new Thread(r2);
		th2.start();
    	
		//2nd Way
        Singleton x = Singleton.getInstance();
        Singleton y = Singleton.getInstance();
        Singleton z = Singleton.getInstance();
  
        // Printing the hash code for above variable as declared
       System.out.println("Hashcode of x is " + x.hashCode());
       System.out.println("Hashcode of y is " + y.hashCode());
       System.out.println("Hashcode of z is " + z.hashCode());
  
        // Condition check
        if (x == y && y == z) {
            System.out.println("Three objects point to the same memory location on the heap i.e,"
            		+ " to the same object");
        }
  
        else {
            System.out.println("Three objects DO NOT point to the same memory location on the heap");
        }
        
        Singleton s1 = Singleton.getInstance();
        s1.showMessage();

        Singleton s2 = Singleton.getInstance();
        System.out.println(s1 == s2); // Output: true (same instance)
    }
    
}
