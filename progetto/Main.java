package progetto;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
	static final String FILE = "rubrica.txt";
	
	//scrivere i contatti su un file
	static void salva(ArrayList<Contatto> rubrica) {
		try {
			PrintWriter pw = new PrintWriter(FILE);
			for(Contatto c : rubrica) {
				pw.println(c.getNome() + " - " + c.getTelefono());
			}
			pw.close();
		}catch (FileNotFoundException e) {
			System.out.println("Errore nel salvataggio del file");
		}
	}
	
	//Legge i contatti dal file e compila la lista
	static void carica(ArrayList<Contatto> rubrica) {
		File f = new File(FILE);
		if(!f.exists()) {
			return; //prima esecuzione il file non c'è ancora
		}
		try {
			Scanner lettore = new Scanner(f);
			while(lettore.hasNextLine()) {
				String riga = lettore.nextLine();
				String[] parti = riga.split(" - ");
				if(parti.length == 2) {
					rubrica.add(new Contatto(parti[0], parti[1]));
				}
			}
			lettore.close();
		}catch (FileNotFoundException e) {
			System.out.println("Errore nella lettura del file");
		}
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		ArrayList<Contatto> rubrica = new ArrayList<>();
		carica(rubrica);
		boolean continua = true;
		
		while(continua) {
			System.out.println();
			System.out.println("=== RUBRICA ===");
			System.out.println("1. Mostra contatti");
			System.out.println("2. Aggiungi contatto");
			System.out.println("3. Cancella contatto");
			System.out.println("4. Esci");
			System.out.print("Scelta: ");
		
		
		int scelta = scanner.nextInt();
		scanner.nextLine();
		
		switch(scelta) {
		case 1:
			if(rubrica.isEmpty()) {
				System.out.println("La rubrica è vuota");
			}else {
				System.out.println("Elenco contatti: ");
				for(int i = 0; i < rubrica.size(); i++) {
					Contatto x = rubrica.get(i);
					System.out.println((i + 1) + ". " + x.getNome() + " - " + x.getTelefono());
				}
			}
			break;
			
		case 2:
			System.out.print("Nome: ");
			String nome = scanner.nextLine();
			System.out.print("Telefono: ");
			String telefono = scanner.nextLine();
			
			Contatto c = new Contatto(nome, telefono);
			rubrica.add(c);
			salva(rubrica);
			System.out.println("Contatto aggiunto.");
			break;
			
		case 3:
			if(rubrica.isEmpty()) {
				System.out.println("Nessun contatto da eliminare");
			}else {
				for(int i = 0; i < rubrica.size(); i++) {
					System.out.println((i + 1) + ". " + rubrica.get(i).getNome());
				}
				System.out.print("Numero del contatto da cancellare: ");
				int numero = scanner.nextInt();
				scanner.nextLine();
				
				if(numero >= 1 && numero <= rubrica.size()) {
					rubrica.remove(numero - 1);
					salva(rubrica);
					System.out.println("Contatto cancellato");
				}else {
					System.out.println("Numero non valido");
				}
			}
			break;
			
		case 4:
			continua = false;
			System.out.println("Chiusura rubrica...");
			break;
			
		default:
			System.out.println("Scelta non valida.");
			}
		}
		
		
		}
	}			
