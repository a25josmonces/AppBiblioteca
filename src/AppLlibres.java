import model.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class AppLlibres {
    static Scanner sc = new Scanner(System.in);
    static HashMap<Usuari, Prestec> prestecs = new HashMap<>();
    static HashMap<String, Usuari> usuaris = new HashMap<>();
    static ArrayList<Llibre> llibres = new ArrayList<>();

    static String[] titol =     {"La bassa",         "La ciutat destrempada", "Temps per a l'escola", "Àfer Tornasol", "Cendres a la piscina"};
    static String[] autor =     {"Meritxell Benedí", "Maria Altimira"       , "Montse Vila",           "Hergé" ,       "Laura Gost"};
    static String[] categoria = {"Novela",           "Novela",                 "Assaig",               "Cómic",        "Novela"};

    static String[] opcions = {"Finalitzar aplicació", "Llistar catàleg", "Llogar llibre", "Retornar llibre", "Llistar usuaris", "Crear usuari"};


    static void main(){

        carregarDadesInicials();
        int op ;
        do {
            System.out.println("Quina opció vols dur a terme?");

            int i = 0;
            for (String s : opcions){
                System.out.println(i + " - " + s);
                i++;
            }
            System.out.println();

            op = llegirInt(sc, "Introdueix el valor: ", 0, opcions.length-1);
            executarOpcions(op);

        }while (op!=0);

        sc.close();
    }

    /*
___________________________________________________________________________
    |
    | FUNCIONS
    |
___________________________________________________________________________
     */

    private static void carregarDadesInicials() {
        for (int i = 0; i < titol.length; i++) {
            Llibre aux = new Llibre(titol[i], autor[i], categoria[i], true);
            llibres.add(aux);

        }
    }

    public static void executarOpcions(int accio){
        switch (accio){
            case 1:
                llistarCataleg();
                break;

            case 2:
                llogarLlibre();
                break;

            case 3:
                retornarLlibre();
                break;

            case 4:
                llistarUsuaris();
                break;

            case 5:
                crearUsuari();
                break;

            case 0:
                System.out.println("Aplicació finalitzada");
                break;

        }
    }

    public static void retornarLlibre(){
        System.out.println("Iniciant sessió...");
        System.out.println();

        if (hiHaUsuaris()) {
            String[] iniciSessio = inciarSessio();
            String user = iniciSessio[1];
            Usuari currentUser = usuaris.get(user);

            if (iniciSessio[0].equals("true")) {
                if (!currentUser.getTePrestec()){
                    System.out.println("No tens llibres a retornar. ");
                    System.out.println();

                }else {
                    Llibre aRetornar = prestecs.get(currentUser).getLlibre();

                    System.out.println("Estàs retornant: ");

                    System.out.println(aRetornar.getTitol());
                    System.out.println();

                    aRetornar.setDispo(true);
                    prestecs.remove(currentUser);
                    currentUser.setTePrestec(false);

                    System.out.println("Llibre retornat correctament, moltes gràcies :)");
                    System.out.println();


                }
            }

        }
    }

    public static void llogarLlibre(){

        System.out.println("Iniciant sessió...");
        System.out.println();

        if (hiHaUsuaris()){
            String[] iniciSessio = inciarSessio();
            String user = iniciSessio[1];
            Usuari currentUser = usuaris.get(user);

            if(iniciSessio[0].equals("true")){
                if (currentUser.getPenalitzacio()){
                    System.out.println("No pots llogar llibres, no vas tornar l'últim a temps");
                    System.out.println();

                }else if (currentUser.getTePrestec()){
                    System.out.println("Ja tens un llibre en prèstec");
                    System.out.println();

                }else {
                    System.out.println("Quin llibre vols llogar? (0 per sortir): ");
                    llistarCataleg();

                    int op = llegirInt(sc, "Llibre a llogar: ", 0, titol.length );

                    if (op==0) {
                        System.out.println("Sortint del lloguer de llibres...");
                        System.out.println();
                        return;
                    }

                    Llibre aLlogar = llibres.get(op-1);
                    while (!aLlogar.getDispo()){
                        System.out.println("Aquest llibre no està disponible. ");
                        System.out.println();
                        op = llegirInt(sc, "Llibre a llogar: ", 0, titol.length );
                        if (op==0) {
                            System.out.println("Sortint del lloguer de llibres...");
                            System.out.println();
                            return;
                        }
                        aLlogar = llibres.get(op-1);

                    }

                    aLlogar.setDispo(false);
                    prestecs.put(currentUser, new Prestec(aLlogar, currentUser));
                    currentUser.setTePrestec(true);

                    System.out.println("Gaudeix de la teva lectura :)");
                    System.out.println();

                }
            }

        }
    }

    public static String[] inciarSessio (){

        String[] values = new String[2];
        values[0] = "false";

        for (int intents = 0; intents < 3; intents++){
            System.out.println("Introdueix el teu nom d'usuari: ");
            String nomUsuari = sc.nextLine().trim();
            System.out.println("Contrasenya: ");
            String contra = sc. nextLine().trim();

            if (comprovarUsuari(nomUsuari, contra)){
                values[0]="true";
                values[1]=nomUsuari;
                return values;

            }else {
                System.out.println("Usuari o contrassenya incorrectes...");
                System.out.println();
            }
        }
        System.out.println("3 intents fallits, sortint de l'inici de sessió...");
        System.out.println();

        return values;
    }

    public static boolean comprovarUsuari(String user, String contra){

        boolean correcte = false;

        for (String s : usuaris.keySet()){
            if (s.equals(user)){
                if (usuaris.get(user).getContrasenya().equals(contra)){
                    return true;
                }
            }
        }
        return correcte;
    }

    public static void llistarCataleg(){
        System.out.println("Catàleg llibreria: ");
        for (int i = 0; i < llibres.size(); i++) {
            Llibre aux = llibres.get(i);
            System.out.println(i+1 + " - " + aux.getTitol() + ". Autor(a): " + aux.getAutor() + ". Disponible: " + (aux.getDispo() ? "SI" : "NO"));
        }
        System.out.println();
    }

    public static void crearUsuari(){
        System.out.println("Introdueix el teu nom d'usuari: ");
        String nomUsuari = sc.nextLine().trim();

        while (usuaris.containsKey(nomUsuari)){
            System.out.println("Aquest nom d'usuari ja existeix, crea'n un d'original: ");
            nomUsuari = sc.nextLine().trim();

        }

        System.out.println("Introdueix una contrasenya: ");
        String contra = sc.nextLine();
        usuaris.put(nomUsuari, new Usuari(nomUsuari, contra, false, false));
        System.out.println("Usuari creat correctament");
        System.out.println();

    }

    public static void llistarUsuaris(){
        System.out.println("LListat d'usuaris: ");
        if (hiHaUsuaris()){
            for(String u : usuaris.keySet()){
                System.out.print("Nom usuari: " + usuaris.get(u).getNomUsuari() + ". Penalització: ");
                String p = usuaris.get(u).getPenalitzacio() ? "SI" : "NO";
                System.out.println(p);

            }
            System.out.println();
        }
    }

    public static boolean hiHaUsuaris(){
        if (usuaris.isEmpty()){
            System.out.println("No hi ha usuaris registrats, crea un usuari a continuació: ");
            System.out.println();
            return false;
        }else {
            return true;
        }
    }

    public static int llegirInt(Scanner scanner, String s) {
        int numero;
        while(true){
            System.out.println(s);
            if(scanner.hasNextInt()){
                numero = scanner.nextInt();
                scanner.nextLine();
                return numero;
            }else{
                System.out.println("ERROR: Si us plau, introdueixi un número enter vàlid.");
                scanner.next();
            }
        }
    }

    public static int llegirInt(Scanner scanner, String s, int min, int max ) {
        int numero;
        while(true){
            numero = llegirInt(scanner,s);
            if (numero >= min && numero <= max){
                return numero;
            }else{
                System.out.println("ERROR: Si us plau, introdueixi un número entre " + min + " i " + max+".");
            }
        }
    }

}


