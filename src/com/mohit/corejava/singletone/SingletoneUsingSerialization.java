package com.mohit.corejava.singletone;

//Java code to explain effect of
//Serialization on singleton classes
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class SingletonTest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	// public instance initialized when loading the class
	public static SingletonTest instance = new SingletonTest();

	private SingletonTest() {
		// private constructor
	}
	
	// to over come serialiaztion singletone breaking 
	// implement readResolve method
    protected Object readResolve() { return instance; }

}

/*
 * Java creates a new object during deserialization,
 *  ignoring your original static singleton instance.
 *  So even if you started with Singleton.instance,
 *   after deserialization you’ll have a new instance, breaking the Singleton pattern.
 * ------
 * This method is called after the object is deserialized,
 *  but before it's returned to the caller. If readResolve() is present,
 *   Java uses its return value instead of the newly created object.
 */
 /*
	Without readResolve():
	[Singleton.instance] --serialize--> "file.txt"
	"file.txt" --deserialize--> [New Singleton object]
	
	With readResolve():
	
	[Singleton.instance] --serialize--> "file.txt"
	"file.txt" --deserialize--> [New object] --readResolve()--> [Singleton.instance]
*/

public class SingletoneUsingSerialization {

	public static void main(String[] args) {
		try {
			SingletonTest instance1 = SingletonTest.instance;
			ObjectOutput out = new ObjectOutputStream(new FileOutputStream("file.text"));
			out.writeObject(instance1);
			out.close();

			// deserialize from file to object
			ObjectInput in = new ObjectInputStream(new FileInputStream("file.text"));
			SingletonTest instance2 = (SingletonTest) in.readObject();
			in.close();

			System.out.println("instance1 hashCode:- " + instance1.hashCode());
			System.out.println("instance2 hashCode:- " + instance2.hashCode());
		}

		catch (Exception e) {
			e.printStackTrace();
		}
	}
}