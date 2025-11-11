package pokemon;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class MenuPokemon {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int contador = 0;
		int opcionMenu = -1;
		
		try {
			
			File file = new File("C:\\Users\\1AWA-14\\eclipse-workspace\\ActividadPokemon\\src\\pokemon\\pokemons.csv");
			FileReader reader = new FileReader(file);
			BufferedReader buffer = new BufferedReader(reader);
			
			String linea = buffer.readLine();
			linea = buffer.readLine();
			while (linea != null) {
				linea = buffer.readLine();
				contador++;
			}
			
			reader.close();
			buffer.close();
			
			String[] nombres = new String[contador];
			String[] tipos = new String[contador];
			int[] lvl = new int[contador];
			int[] atq = new int[contador];
			int[] def = new int[contador];
			int[] vel = new int[contador];
			
			cargarDatos(nombres,tipos,lvl,atq,def,vel);
			
			System.out.println("-------------- | Pokemons | --------------");
			System.out.println("");
			System.out.println("1. Listar Pokemons");
			System.out.println("2. Guardar cambios");
			System.out.println("3. Consultar Pokemon");
			System.out.println("4. Modificar Pokemon");
			System.out.println("5. Buscar Pokemon");
			System.out.println("6. Pokemons rapidos");
			System.out.println("7. Buscar tipo");
			System.out.println("8. Lucha por eleccion");
			System.out.println("9. Lucha vs Pokemon aleatorio");
			System.out.println("0. SALIR");
			System.out.println("");
			System.out.println("-------------- | Pokemons | --------------");
			System.out.println("");
			
			while (opcionMenu != 0) {
				
				System.out.println("Elija que desea realizar: ");
				opcionMenu = Integer.parseInt(scan());
				
				switch (opcionMenu) {
				
					case 1:
						
						visualizarPokemons(nombres);
						
						break;
						
					case 2:
						
						guardarDatos(nombres,tipos,lvl,atq,def,vel);
						
						break;
						
					case 3:
						
						consultarPokemon(nombres,tipos,lvl,atq,def,vel);
						
						break;
						
					case 4:
						
						modificarPokemon(nombres,tipos,lvl,atq,def,vel);
						
						break;
						
					case 5:
						
						buscarCadena(nombres);
						
						break;
						
					case 6:
						
						pokemonsRapidos(nombres,vel);
						
						break;
						
					case 7:
						
						tiposPokemon(nombres,tipos);
						
						break;
						
					case 8:
						
						luchaEleccion(nombres,lvl,atq,def,vel);
						
						break;
						
					case 9:
						
						luchaAleatoria(nombres,lvl,atq,def,vel);
						
						break;
						
					default:
						
						if (opcionMenu != 0) {
							
							System.out.println("Opcion no valida, vuelva a intentarlo");
							
						} else {
							
							System.out.println("------------- | Menu cerrado | -------------");
							
						}
				
				}
				
			}
			
		} catch (Exception e){
			
			e.printStackTrace();
			
		}

	}
	
	public static String scan () {
		
		String valor = "";
		
		Scanner sc = new Scanner (System.in);
		
		valor = sc.nextLine();
		
		return valor;
		
	}
	
	public static void cargarDatos (String[] nombres, String[] tipos, int[] lvl, int[] atq, int[] def, int[] vel) {
		
		int contador = 0;
		String [] valores;
		
		try {
			
			File file = new File("C:\\Users\\1AWA-14\\eclipse-workspace\\ActividadPokemon\\src\\pokemon\\pokemons.csv");
			FileReader reader = new FileReader(file);
			BufferedReader buffer = new BufferedReader(reader);
			
			String linea = buffer.readLine();
			linea = buffer.readLine();
			
			while (linea != null) {
				
				valores = linea.split(",");
				
				nombres[contador] = valores[0];
				tipos[contador] = valores[1];
				lvl[contador] = Integer.valueOf(valores[2]);
				atq[contador] = Integer.valueOf(valores[3]);
				def[contador] = Integer.valueOf(valores[4]);
				vel[contador] = Integer.valueOf(valores[5]);

				
				linea = buffer.readLine();
				contador++;
			}
			
			reader.close();
			buffer.close();
			
			
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
		}
		
	}
	
	public static void visualizarPokemons (String[] nombres) {
		
		System.out.println("Lista de pokemons: \n");
		
		for (int i = 0;i < nombres.length;i++) {
			
			System.out.println(nombres[i]);
			
		}
		
		System.out.println("");
		
	}
	
	public static void guardarDatos (String[] nombres, String[] tipos, int[] lvl, int[] atq, int[] def, int[] vel) {
		
		String linea = "";
		
		try {
			
			File file = new File("C:\\Users\\1AWA-14\\eclipse-workspace\\ActividadPokemon\\src\\pokemon\\pokemons.csv");
			FileWriter writer = new FileWriter(file);
			BufferedWriter bw = new BufferedWriter (writer);
			
			bw.write("Nombre,Tipo,Nivel,Ataque,Defensa,Velocidad \n");
			bw.flush();
			
			for (int i = 0;i < nombres.length;i++) {
				
				linea = nombres[i] + "," + tipos[i] + "," + lvl[i] + "," + atq[i] + "," + def[i] + "," + vel[i];
				bw.write(linea + "\n");
				bw.flush();
				
			}
			
			bw.close();
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
		}
		
	}
	
	public static void consultarPokemon (String[] nombres, String[] tipos, int[] lvl, int[] atq, int[] def, int[] vel) {
		
		String pokemon = "";
		
		System.out.println("Escribe el nombre del pokemon que quieres consultar: ");
		pokemon = scan();
		
		for (int i = 0;i < nombres.length;i++) {
			
			if (nombres[i].equalsIgnoreCase(pokemon)) {
				
				System.out.println("Nombre: " + nombres[i]);
				System.out.println("Tipo: " + tipos[i]);
				System.out.println("Nivel: " + lvl[i]);
				System.out.println("Ataque: " + atq[i]);
				System.out.println("Defensa: " + def[i]);
				System.out.println("Velocidad: " + vel[i]);
				
				break;
				
			}
			
		}
		
		System.out.println("");
		
	}
	
	public static void modificarPokemon (String[] nombres, String[] tipos, int[] lvl, int[] atq, int[] def, int[] vel) {
		
		String pokemon = "";
		int newLvl = 0;
		int newAtq = 0;
		int newDef = 0;
		int newVel = 0;
		
		System.out.println("Escribe el nombre del pokemon que quieres modificar: ");
		pokemon = scan();
		System.out.println("Escribe el nuevo NIVEL del pokemon: ");
		newLvl = Integer.parseInt(scan());
		System.out.println("Escribe el nuevo ATAQUE del pokemon: ");
		newAtq = Integer.parseInt(scan());
		System.out.println("Escribe la nueva DEFENSA del pokemon: ");
		newDef = Integer.parseInt(scan());
		System.out.println("Escribe la nueva VELOCIDAD del pokemon: ");
		newVel = Integer.parseInt(scan());
		
		
		for (int i = 0;i < nombres.length;i++) {
			
			if (nombres[i].equalsIgnoreCase(pokemon)) {
				
				lvl[i] = newLvl;
				atq[i] = newAtq;
				def[i] = newDef;
				vel[i] = newVel;
				
				System.out.println("Datos actualizados: \n");
				
				System.out.println("Nombre: " + nombres[i]);
				System.out.println("Tipo: " + tipos[i]);
				System.out.println("Nivel: " + lvl[i]);
				System.out.println("Ataque: " + atq[i]);
				System.out.println("Defensa: " + def[i]);
				System.out.println("Velocidad: " + vel[i]);
				
				break;
				
			}
			
		}

		System.out.println("");
		
	}
	
	public static void buscarCadena (String[] nombres) {
		
		String cadena = "";
		
		System.out.println("Escribe que quieres buscar: ");
		cadena = scan();
		
		for (int i = 0;i < nombres.length;i++) {
			
			if (nombres[i].contains(cadena)) {
				
				System.out.println(nombres[i]);
				
			}
			
		}

		System.out.println("");
		
	}
	
	public static void pokemonsRapidos (String[] nombres, int[] vel) {
		
		double sumaVel = 0;
		double media = 0;
		
		System.out.println("Pokemons mas rapidos: \n");
		
		for (int i = 0;i < nombres.length;i++) {
			
			sumaVel += vel[i];
			
		}
		
		media = sumaVel / nombres.length;
		
		for (int i = 0;i < nombres.length;i++) {
			
			if (vel[i] > media) {
				
				System.out.println(nombres[i]);
				
			}
			
		}
		
		System.out.println("");
		
	}
	
	public static void tiposPokemon (String[] nombres, String[] tipos) {
		
		String tipoSeleccionado = "";
		String[] variosTipos;
		boolean comprobacion = false;
		
		System.out.println("Escriba un tipo: ");
		tipoSeleccionado = scan();
		
		for (int i = 0;i < nombres.length;i++) {
			
			variosTipos = tipos[i].split("/");
			
			for (int j = 0;j < variosTipos.length;j++) {
				
				if (tipoSeleccionado.equalsIgnoreCase(variosTipos[j])) {
					
					comprobacion = true;
					break;
					
				}
				
			}
			
		}
		
		if (comprobacion == true) {
			
			System.out.println("Pokemons de tipo " + tipoSeleccionado + ": \n");
			
			for (int i = 0;i < nombres.length;i++) {
				
				if (tipos[i].toLowerCase().contains(tipoSeleccionado.toLowerCase())) {
					
					System.out.println(nombres[i]);
					
				}
				
			}
			
		} else {
			
			System.out.println("El tipo seleccionado no existe");
			
		}
		
		System.out.println("");
		
	}
	
	public static void luchaEleccion (String[] nombres, int[] lvl, int[] atq, int[] def, int[] vel) {
		
		double mediaUno = 0;
		double mediaDos = 0;
		
		String pokemonUno = "";
		String pokemonDos = "";
		
		System.out.println("Escriba el nombre de su pokemon: ");
		pokemonUno = scan();
		
		System.out.println("Escriba el nombre del pokemon rival: ");
		pokemonDos = scan();
		
		for (int i = 0;i < nombres.length;i++) {
			
			if (nombres[i].equalsIgnoreCase(pokemonUno)) {
				
				mediaUno = (lvl[i] + atq[i] + def[i] + vel[i]) / 4;
				
			}
			
			if (nombres[i].equalsIgnoreCase(pokemonDos)) {
				
				mediaDos = (lvl[i] + atq[i] + def[i] + vel[i]) / 4;
				
				break;
				
			}
			
		}
		
		if (mediaUno == mediaDos) {
			
			System.out.println("EMPATE!!!!");
			
		} else if (mediaUno > mediaDos) {
			
			System.out.println(pokemonUno + " ha vencido");
			
		} else {
			
			System.out.println(pokemonDos + " ha vencido");
			
		}
		
		System.out.println("");
		
	}
	
	public static void luchaAleatoria (String[] nombres, int[] lvl, int[] atq, int[] def, int[] vel) {
		
		double mediaUno = 0;
		double mediaDos = 0;
		
		int statMaxima = Integer.MIN_VALUE;
		
		String pokemonUno = "";
		String pokemonDos = "";
		
		System.out.println("Escriba el nombre de su pokemon: ");
		pokemonUno = scan();
		
		pokemonDos = nombres[(int) (Math.random() * 20)];
		
		for (int i = 0;i < nombres.length;i++) {
			
			if (lvl[i] > statMaxima) {
				
				statMaxima = lvl[i];
				
			}
			
			if (atq[i] > statMaxima) {
				
				statMaxima = lvl[i];
				
			}

			if (def[i] > statMaxima) {
	
				statMaxima = lvl[i];
	
			}

			if (vel[i] > statMaxima) {
	
				statMaxima = lvl[i];
	
			}
			
		}
		
		System.out.println(statMaxima);
		
		for (int i = 0;i < nombres.length;i++) {
			
			if (nombres[i].equalsIgnoreCase(pokemonUno)) {
				
				mediaUno = (lvl[i] + atq[i] + def[i] + vel[i]) / 4;
				
			}
			
			if (nombres[i].equalsIgnoreCase(pokemonDos)) {
				
				mediaDos = (lvl[i] + atq[i] + def[i] + vel[i]) / 4;
				
				break;
				
			}
			
		}
		
		if (mediaUno == mediaDos) {
			
			System.out.println("EMPATE!!!!");
			
		} else if (mediaUno > mediaDos) {
			
			System.out.println(pokemonUno + " ha vencido");
			System.out.println(pokemonDos + "enemigo se ha marchado a entrenar");
			
			for (int i = 0;i < nombres.length;i++) {
				
				if (nombres[i].equalsIgnoreCase(pokemonDos)) {
					
					lvl[i] = (int) (Math.random() * (statMaxima + 1));
					atq[i] = (int) (Math.random() * (statMaxima + 1));
					def[i] = (int) (Math.random() * (statMaxima + 1));
					vel[i] = (int) (Math.random() * (statMaxima + 1));
					
				}
				
			}
			
		} else {
			
			System.out.println(pokemonDos + " enemigo ha vencido");
			System.out.println(pokemonUno + " se ha marchado a entrenar");
			
			for (int i = 0;i < nombres.length;i++) {
				
				if (nombres[i].equalsIgnoreCase(pokemonUno)) {
					
					lvl[i] = (int) (Math.random() * (statMaxima + 1));
					atq[i] = (int) (Math.random() * (statMaxima + 1));
					def[i] = (int) (Math.random() * (statMaxima + 1));
					vel[i] = (int) (Math.random() * (statMaxima + 1));
					
				}
				
			}
			
		}
		
		System.out.println("");

	}

}
