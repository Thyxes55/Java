import java.io.*;
/**
   @author pietro calamusa
*/
public class CodiceFiscale
{
   public static void main(String[] args) 
   {
      // Creo un oggetto della classe CFGenerator
      CFGenerator CF = new CFGenerator();
      
      // Uso InputStreamReader per leggere l'input da System.in
      InputStreamReader input= new InputStreamReader(System.in);
      // Creo un oggetto BufferedReader per leggere l'input da tastiera
      BufferedReader tastiera = new BufferedReader(input); 
      
      String cod = "", nome = null, cognome = null , anno = null, comune = null, mese = null, giorno = null;
      String sesso = null, nomepulito, cognomepulito;
      char csesso;
      int ripeti = 0;

      System.out.println("Programma per Generare il Codice Fiscale");

      do
      {  
         cod = "";  // Inizializzo la variabile codice fiscale nel caso in cui si ripeta il ciclo
         // Chiedo il cognome
         System.out.println("Inserisci il Cognome");
         try
         {
            cognome = tastiera.readLine();
         }
         catch (Exception e)
         {
            System.out.println("Errore nella lettura del cognome");
         }

         // Pulisce il cognome e lo converte in maiuscolo
         cognomepulito = CF.getCognome(cognome);
         cognomepulito = cognomepulito.toUpperCase();

         // Aggiungo il cognome al codice fiscale e lo stampo
         cod += cognomepulito;
         System.out.println("Codice Fiscale: " + cod);
            
         //  Chiedo il nome   
         System.out.println("Inserisci il Nome");
         try
         {
            nome = tastiera.readLine();
         }
         catch (Exception e)
         {
            System.out.println("Errore nella lettura del nome");
         }

         // Pulisce il nome e lo converte in maiuscolo
         nomepulito = CF.getNome(nome);
         nomepulito = nomepulito.toUpperCase();

         // Aggiungo il nome al codice fiscale e lo stampo
         cod += nomepulito;
         System.out.println("Codice Fiscale: " + cod);

         //  Chiedo il sesso
         System.out.println("Inserisci il Sesso (M or F)");
         try
         {
            sesso = tastiera.readLine();
         }
         catch (Exception e)
         {
            System.out.println("Errore nella lettura del sesso");
         }
         // Controllo il sesso inserito (prendo solo il primo carattere) e lo stampo
         csesso =  sesso.charAt(0);
         System.out.println(csesso);
         
         //  Chiedo l'anno di nascita
         System.out.println("Inserisci l'Anno di Nascita");
         try
         {
            anno = tastiera.readLine();
         }
         catch (Exception e)
         {
            System.out.println("Errore nella lettura dell'anno di nascita (aaaa)");
         }
         // Prendo solo le ultime due cifre dell'anno
         anno = anno.substring(2,4);

         // Aggiungo l'anno al codice fiscale e lo stampo
         cod += anno;
         System.out.println("Codice Fiscale: " + cod);

         //  Chiedo il mese di nascita
         System.out.println("Inserisci il Mese di Nascita (in Lettere)");
         try
         {
            mese = tastiera.readLine();
         }
         catch (Exception e)
         {
            System.out.println("Errore nella lettura del mese di nascita (in Lettere)");
         }

         // Pulisco il mese e lo converto in maiuscolo
         mese = CF.getMese(mese);

         // Aggiungo il mese al codice fiscale e lo stampo
         cod += mese;
         System.out.println("Codice Fiscale: " + cod);

         //  Chiedo il giorno di nascita
         System.out.println("Inserisci il Giorno di Nascita (gg)");
         try
         {
            giorno = tastiera.readLine();
         }
         catch (Exception e)
         {
            System.out.println("Errore nella lettura del giorno di nascita (gg)");
         }

         // Controllo il giorno inserito e lo converto in un formato corretto
         giorno = CF.getGiorno(giorno, csesso);

         // Aggiungo il giorno al codice fiscale e lo stampo
         cod += giorno;
         System.out.println("Codice Fiscale: " + cod);


         // Chiedo comune e gestisco il file con i codici catastali
         System.out.println("Inserisci Comune di Nascita");
         try
         {
            comune = tastiera.readLine();
         }
         catch (Exception e)
         {
            System.out.println("Errore nella lettura del comune di nascita");
         }  
         
         // Prendo il codice catastale del comune inserito
         comune = CF.getComune(comune);

         // Aggiungo il comune al codice fiscale e lo stampo
         cod += comune;
         System.out.println("Codice Fiscale: " + cod);

         // Calcolo il codice di controllo e lo aggiungo al codice fiscale
         String controllo = CF.getCodice(cod);
         // System.out.println("Codice Controllo: " + controllo);
         cod += controllo;

         // Stampo il codice fiscale completo
         System.out.println("Codice Fiscale Completo: " + cod);

         // Chiedo se l'utente vuole determinare un altro codice fiscale
         System.out.println("Vuoi determinare un altro codice fiscale (1 X SI / 0 X NO)");
         try
         {
            cod = tastiera.readLine();
            ripeti = Integer.valueOf(cod).intValue();
         }
         catch (IOException e)
         {
            System.out.println(" Scelta ERRATA Vuoi determinare un altro codice fiscale (1 X SI / n)");  
         }
      }
      while (ripeti == 1);    
   }   // Fine Main
}   // Fine Classe
