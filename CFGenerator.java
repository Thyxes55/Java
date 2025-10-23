import java.io.File;
import java.util.Arrays;
import java.util.Scanner;

/**
 * Classe per la generazione del Codice Fiscale.
 * Autore: Pietro Calamusa
 */
public class CFGenerator 
{
  // ============================
  // Variabili di istanza
  // ============================
  public String nome, cognome, comune, m, sesso;
  public int anno, giorno;

  // ============================
  // Array statici utilizzati nei calcoli
  // ============================

  // Caratteri validi per le posizioni pari (usati per il calcolo del codice di controllo)
  private final char[] elencoPari = {
    '0','1','2','3','4','5','6','7','8','9','A','B',
    'C','D','E','F','G','H','I','J','K','L','M','N',
    'O','P','Q','R','S','T','U','V','W','X','Y','Z'
  };

  // Valori associati ai caratteri in posizioni dispari (per il codice di controllo)
  private final int[] elencoDispari = {
    1, 0, 5, 7, 9, 13, 15, 17, 19, 21, 1, 0, 5, 7, 9, 13,
    15, 17, 19, 21, 2, 4, 18, 20, 11, 3, 6, 8, 12, 14, 16,
    10, 22, 25, 24, 23
  };

  // Codici associati ai mesi per il codice fiscale
  private final String[][] mese = {
    {"Gennaio","A"}, {"Febbraio","B"}, {"Marzo","C"}, {"Aprile","D"},
    {"Maggio","E"}, {"Giugno","H"}, {"Luglio","L"}, {"Agosto","M"},
    {"Settembre","P"}, {"Ottobre","R"}, {"Novembre","S"}, {"Dicembre","T"}
  };

  // ============================
  // Metodi pubblici (accessibili dall'esterno)
  // ============================

  // Calcola la parte del codice fiscale relativa al nome
  public String getNome(String nome) {
    return modificaNC(nome, true);
  }

  // Calcola la parte del codice fiscale relativa al cognome
  public String getCognome(String cognome) {
    return modificaNC(cognome, false);
  }

  // Restituisce la lettera associata al mese
  public String getMese(String m) {
    return modificaMese(m);
  }

  // Ricava il codice catastale del comune
  public String getComune(String comune) {
    return elaboraCodiceComune(comune);
  }

  // Calcola il giorno (aggiungendo +40 se il sesso è femminile)
  public String getGiorno(String giorno, char csesso) {
    int temp;
    if (csesso == 'F' || csesso == 'f') {
      temp = Integer.parseInt(giorno) + 40;
      giorno = "" + temp;
    }
    return giorno;
  }

  // Calcola il carattere di controllo finale del codice fiscale
  public String getCodice(String cod) {
    return calcolaCodice(cod);
  }

  // ============================
  // Metodi privati (utilizzati internamente)
  // ============================

  /**
   * Restituisce le tre lettere del nome o cognome
   * cod == true -> nome | cod == false -> cognome
   */
  private String modificaNC(String stringa, boolean cod) {
    String nuovastringa = "";
    stringa = stringa.replaceAll(" ", "").toLowerCase();

    String consonanti = getConsonanti(stringa);
    String vocali = getVocali(stringa);

    if (consonanti.length() == 3) {
      nuovastringa = consonanti;
    } else if (consonanti.length() < 3 && stringa.length() >= 3) {
      nuovastringa = aggiungiVocali(consonanti, vocali);
    } else if (consonanti.length() < 3 && stringa.length() < 3) {
      nuovastringa = aggiungiX(consonanti + vocali);
    } else if (consonanti.length() > 3) {
      if (!cod) { // cognome
        nuovastringa = consonanti.substring(0, 3);
      } else { // nome -> 1ª, 3ª e 4ª consonante
        nuovastringa = "" + consonanti.charAt(0) + consonanti.charAt(2) + consonanti.charAt(3);
      }
    }

    return nuovastringa.toUpperCase();
  }

  // Estrae le vocali dalla stringa
  private String getVocali(String stringa) {
    return stringa.replaceAll("[^aeiou]", "");
  }

  // Estrae le consonanti dalla stringa
  private String getConsonanti(String stringa) {
    return stringa.replaceAll("[aeiou]", "");
  }

  // Aggiunge vocali fino ad arrivare a 3 lettere
  private String aggiungiVocali(String stringa, String vocali) {
    int index = 0;
    while (stringa.length() < 3 && index < vocali.length()) {
      stringa += vocali.charAt(index++);
    }
    return aggiungiX(stringa); // Se ancora corta, completa con X
  }

  // Aggiunge X fino a raggiungere 3 lettere
  private String aggiungiX(String stringa) {
    while (stringa.length() < 3) {
      stringa += "x";
    }
    return stringa;
  }

  // Restituisce il codice del mese in formato singola lettera
  private String modificaMese(String m) {
    for (int i = 0; i < mese.length; i++) {
      if (mese[i][0].equalsIgnoreCase(m)) {
        return mese[i][1];
      }
    }
    return null;
  }

  /**
   * Legge un file di comuni e restituisce il codice catastale
   */
  public String elaboraCodiceComune(String comune) {
    String codiceCatastale = "";
    try {
      File file = new File("listacomuniita.txt");
      if (!file.exists()) {
        System.out.println("Errore: File 'listacomuniita.txt' non trovato.");
        return "";
      }

      Scanner scanner = new Scanner(file);
      if (scanner.hasNextLine()) {
        scanner.nextLine(); // Salta intestazione
      }

      while (scanner.hasNextLine()) {
        String line = scanner.nextLine();
        String[] campi = line.split(";");
        if (campi.length == 2) {
          String nomeComune = campi[0].trim();
          String codice = campi[1].trim();
          if (nomeComune.equalsIgnoreCase(comune.trim())) {
            codiceCatastale = codice;
            break;
          }
        }
      }
      scanner.close();
    } catch (Exception e) {
      System.out.println("Errore nella lettura del file dei comuni.");
      e.printStackTrace();
    }
    return codiceCatastale;
  }

  /**
   * Calcola il carattere di controllo del codice fiscale (16° carattere)
   */
  private String calcolaCodice(String cod) {
    int pari = 0, dispari = 0;

    for (int i = 0; i < cod.length(); i++) {
      char ch = cod.charAt(i);
      int index = Arrays.binarySearch(elencoPari, ch);

      if ((i + 1) % 2 == 0) { // posizione pari (1-based)
        pari += (index >= 10) ? index - 10 : index;
      } else { // posizione dispari
        dispari += elencoDispari[index];
      }
    }

    int controllo = (pari + dispari) % 26;
    controllo += 10; // per allineare all'indice corretto nell'array elencoPari

    return elencoPari[controllo] + "";
  }

}
