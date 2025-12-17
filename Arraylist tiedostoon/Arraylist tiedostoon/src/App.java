
import java.io.*;
import java.util.ArrayList;

import data.Kala;
public class App {
    public static void main(String[] args) throws Exception 
        {
		tallennaOlio();
		lueOlio();
	}

	private static void tallennaOlio() {
		FileOutputStream fos=null;
		ObjectOutputStream oos=null;
		
		try {
			fos=new FileOutputStream("kalatdsto.dat");
			oos=new ObjectOutputStream(fos);
			
			
ArrayList<Kala> lista=new ArrayList<>();
Kala k=new Kala(1, "Hauki", 2000);
lista.add(k);
k=new Kala(2, "Siika", 1000);
lista.add(k);
k=new Kala(3, "Muikku", 70);
lista.add(k);
			oos.writeObject(k);
		} catch (IOException e) {
			e.printStackTrace();
		}
		finally {
			try {
				oos.close();
				fos.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

	private static void lueOlio() {
		FileInputStream fis=null;
		ObjectInputStream ois=null;
		try {
			fis=new FileInputStream("kalatdsto.dat");
			ois=new ObjectInputStream(fis);
			Kala k=(Kala) ois.readObject();
			System.out.println(k);
		}
		catch(IOException | ClassNotFoundException e){
			e.printStackTrace();
		}
		finally {
			try {
				fis.close();
				ois.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
    }}