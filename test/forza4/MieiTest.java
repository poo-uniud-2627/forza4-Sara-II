// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * I vostri test: almeno cinque, scritti da voi PRIMA del codice di Forza4, partendo dal contratto
 * nei commenti di Forza4 (prepara, chiama, controlla).
 *
 * Sopra ogni test, una riga di commento, da sola, che comincia con «// Perché:» e dice quale errore
 * troverebbe nel codice di Forza4. La forma:
 *
 *     // Perché: un codice che … farebbe … invece di …
 *     @Test
 *     void unNomeCheDiceIlCaso() {
 *         Forza4 p = new Forza4();          // prepara
 *         …                                 // chiama
 *         assertEquals(…, …);               // controlla
 *     }
 *
 * Non copiate i test di Forza4Test: scrivete i vostri.
 *
 * Questo file è vostro: i test ufficiali non lo toccano. ConsegnaTest controlla che qui dentro ci
 * siano almeno cinque test, ognuno con il suo «Perché:».
 */
class MieiTest {

    /**
     * Un aiuto, se vi serve: gioca le colonne date, una dopo l'altra (comincia ROSSO), in una
     * partita nuova. Per esempio: Forza4 p = giocaTutte(new int[] {0, 0, 1});
     */
    private static Forza4 giocaTutte(int[] colonne) {
        Forza4 p = new Forza4();
        for (int c : colonne) {
            p.gioca(c);
        }
        return p;
    }

      // Perché: un giocatore non può passare il turno senza giocare un disco.
    @Test 
    void giocataObbligatoria(){
        Forza4 p = new Forza4();
        assertEquals(Disco.ROSSO, p.getTurno());
        p.gioca(0);
        assertEquals(Disco.GIALLO, p.getTurno());
    }


    // Perché: controllo che un giocatore non giochi due turni di fila.

    @Test 
    void nienteDoppiTurni(){
        Forza4 p = new Forza4();
        assertEquals(Disco.ROSSO, p.getTurno());
        p.gioca(0);
        assertEquals(Disco.GIALLO, p.getTurno());
        p.gioca(1);
        assertEquals(Disco.ROSSO, p.getTurno());
    }

      // Perché: una volta inserito, un disco non può essere tolto.
    @Test 
    void discoInseritoNonSiToglie(){
        Forza4 p = new Forza4();
         p.gioca(0); // ROSSO inserisce un disco
        assertEquals(Disco.ROSSO, p.get(0,0));
    };

    // Perché: controllo che una disco non si sovrapponga né si sostituisca a un disco già presente in una casella.
    @Test 
    void casellaOccupataNonSiModifica(){
        Forza4 p = new Forza4();
        p.gioca(0); // ROSSO inserisce un disco
        p.gioca(0); // GIALLO inserisce un disco nella stessa colonna.

        assertEquals(Disco.ROSSO, p.get(0,0));
        assertEquals(Disco.GIALLO, p.get(1,0));
    };


    //Perché: con una nuova partita, si svuota la griglia della partita precedente.

    @Test 
    void aNuovaPartitaLaGrigliaSiSvuota(){
        Forza4 p = new Forza4();
        
        
        p.gioca(0);
        p.gioca(1);

        Forza4 nuova = new Forza4(); // nuova partita Forza4

        for (int r = 0; r < Forza4.RIGHE; r++) {

            for(int c = 0; c < Forza4.COLONNE; c++) {
                assertNull(nuova.get(r, c));
            }
        }

        assertEquals(Disco.ROSSO, nuova.getTurno());

    }

}

  