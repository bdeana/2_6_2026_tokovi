import java.io.*;

public class Datoteke {
    public static void main(String[] args) {

        BufferedReader ulaz = new BufferedReader(new InputStreamReader(System.in));

        try {

            int izbor;

            do {
                System.out.println("Odaberite broj: 1. Provjera postojanja datoteke, 2. Kopiranje datoteke, 3. Brisanje datoteke, 4. Izlaz");

                izbor = Integer.parseInt(ulaz.readLine());

                switch (izbor) {

                    case 1:

                        System.out.print("Unesite putanju (npr. C:/temp/test.txt): ");
                        String ulazniFile = ulaz.readLine();

                        File datoteka = new File(ulazniFile);

                        if (datoteka.exists()) {
                            System.out.println("Datoteka postoji.");
                        } else {
                            System.out.println("Datoteka ne postoji.");
                        }

                        break;

                    case 2:

                        System.out.print("Unesite originalnu datoteku (npr. C:/temp/original.txt): ");
                        String original = ulaz.readLine();

                        System.out.print("Unesite datoteku za kopiranje (npr. C:/temp/kopija.txt): ");
                        String kopija = ulaz.readLine();

                        try (FileInputStream fis = new FileInputStream(original);
                             FileOutputStream fos = new FileOutputStream(kopija)) {

                            int c;

                            while ((c = fis.read()) != -1) {
                                fos.write(c);
                            }

                            System.out.println("Datoteka je uspješno kopirana.");

                        } catch (FileNotFoundException e) {
                            System.out.println("Izvorna datoteka ne postoji.");
                        } catch (IOException e) {
                            System.out.println("Greška prilikom kopiranja.");
                        }

                        File kopiranaDatoteka = new File(kopija);

                        if (kopiranaDatoteka.exists()) {
                            System.out.println("Kopija je uspješno napravljena.");
                        } else {
                            System.out.println("Kopija nije napravljena.");
                        }

                        break;

                    case 3:

                        System.out.print("Unesite putanju datoteke za brisanje (npr. C:/temp/test.txt): ");
                        String brisanje = ulaz.readLine();

                        File obrisaniFile = new File(brisanje);

                        if (!obrisaniFile.exists()) {
                            System.out.println("Datoteka ne postoji.");
                        } else {

                            if (obrisaniFile.delete()) {
                                System.out.println("Datoteka je uspješno obrisana.");
                            } else {
                                System.out.println("Datoteku nije moguće obrisati.");
                            }
                        }

                        break;

                    case 4:
                        System.out.println("Kraj programa.");
                        break;

                    default:
                        System.out.println("Pogrešan odabir!");
                }

            } while (izbor != 4);

            ulaz.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}