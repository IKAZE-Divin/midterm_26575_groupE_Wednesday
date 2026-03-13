package _5.IkazeDivin.VehicleInsuranceManagementSystem.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.ELocationType;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Location;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.repository.LocationRepository;


@Component
public class LocationDataInitializer implements CommandLineRunner {

    @Autowired
    private LocationRepository locationRepo;

    @Override
    public void run(String... args) {
        if (locationRepo.existsByCode("KGL"))
            return; // already seeded

        // === PROVINCE ===
        Location kigali = save("KGL", "Kigali City", ELocationType.PROVINCE, null);

        // === DISTRICT: GASABO ===
        Location gasabo = save("GSB", "Gasabo", ELocationType.DISTRICT, kigali);
        seedGasabo(gasabo);

        // === DISTRICT: KICUKIRO ===
        Location kicukiro = save("KCK", "Kicukiro", ELocationType.DISTRICT, kigali);
        seedKicukiro(kicukiro);

        // === DISTRICT: NYARUGENGE ===
        Location nyarugenge = save("NYR", "Nyarugenge", ELocationType.DISTRICT, kigali);
        seedNyarugenge(nyarugenge);
    }

    // ==================== GASABO DISTRICT ====================
    private void seedGasabo(Location district) {
        // Bumbogo
        Location bumbogo = save("GSB-BMB", "Bumbogo", ELocationType.SECTOR, district);
        Location nyagasozi = save("GSB-BMB-NYG", "Nyagasozi", ELocationType.CELL, bumbogo);
        save("GSB-BMB-NYG-001", "Gasiza", ELocationType.VILLAGE, nyagasozi);
        save("GSB-BMB-NYG-002", "Kabeza", ELocationType.VILLAGE, nyagasozi);
        save("GSB-BMB-NYG-003", "Runyinya", ELocationType.VILLAGE, nyagasozi);
        Location nyankenke = save("GSB-BMB-NYK", "Nyankenke", ELocationType.CELL, bumbogo);
        save("GSB-BMB-NYK-001", "Kabuye", ELocationType.VILLAGE, nyankenke);
        save("GSB-BMB-NYK-002", "Murambi", ELocationType.VILLAGE, nyankenke);
        Location gasanze = save("GSB-BMB-GSZ", "Gasanze", ELocationType.CELL, bumbogo);
        save("GSB-BMB-GSZ-001", "Akabeza", ELocationType.VILLAGE, gasanze);
        save("GSB-BMB-GSZ-002", "Nyabishyamba", ELocationType.VILLAGE, gasanze);

        // Gatsata
        Location gatsata = save("GSB-GTS", "Gatsata", ELocationType.SECTOR, district);
        Location karuruma = save("GSB-GTS-KRR", "Karuruma", ELocationType.CELL, gatsata);
        save("GSB-GTS-KRR-001", "Ingenzi", ELocationType.VILLAGE, karuruma);
        save("GSB-GTS-KRR-002", "Ituze", ELocationType.VILLAGE, karuruma);
        save("GSB-GTS-KRR-003", "Urumuri", ELocationType.VILLAGE, karuruma);
        Location nyabikenke = save("GSB-GTS-NYB", "Nyabikenke", ELocationType.CELL, gatsata);
        save("GSB-GTS-NYB-001", "Amahoro", ELocationType.VILLAGE, nyabikenke);
        save("GSB-GTS-NYB-002", "Ubumwe", ELocationType.VILLAGE, nyabikenke);

        // Gikomero
        Location gikomero = save("GSB-GKM", "Gikomero", ELocationType.SECTOR, district);
        Location rukiri = save("GSB-GKM-RKR", "Rukiri", ELocationType.CELL, gikomero);
        save("GSB-GKM-RKR-001", "Nyagahinga", ELocationType.VILLAGE, rukiri);
        save("GSB-GKM-RKR-002", "Kamatene", ELocationType.VILLAGE, rukiri);
        Location gasave = save("GSB-GKM-GSV", "Gasave", ELocationType.CELL, gikomero);
        save("GSB-GKM-GSV-001", "Rebero", ELocationType.VILLAGE, gasave);
        save("GSB-GKM-GSV-002", "Nyarurama", ELocationType.VILLAGE, gasave);

        // Gisozi
        Location gisozi = save("GSB-GSZ", "Gisozi", ELocationType.SECTOR, district);
        Location umujyi = save("GSB-GSZ-UMJ", "Umujyi", ELocationType.CELL, gisozi);
        save("GSB-GSZ-UMJ-001", "Isangano", ELocationType.VILLAGE, umujyi);
        save("GSB-GSZ-UMJ-002", "Ubutwari", ELocationType.VILLAGE, umujyi);
        save("GSB-GSZ-UMJ-003", "Ikaze", ELocationType.VILLAGE, umujyi);
        Location ruhango = save("GSB-GSZ-RHG", "Ruhango", ELocationType.CELL, gisozi);
        save("GSB-GSZ-RHG-001", "Amajyambere", ELocationType.VILLAGE, ruhango);
        save("GSB-GSZ-RHG-002", "Urukundo", ELocationType.VILLAGE, ruhango);

        // Jabana
        Location jabana = save("GSB-JBN", "Jabana", ELocationType.SECTOR, district);
        Location gasagara = save("GSB-JBN-GSG", "Gasagara", ELocationType.CELL, jabana);
        save("GSB-JBN-GSG-001", "Nyarutarama", ELocationType.VILLAGE, gasagara);
        save("GSB-JBN-GSG-002", "Giticyinyoni", ELocationType.VILLAGE, gasagara);
        Location mubuga = save("GSB-JBN-MBG", "Mubuga", ELocationType.CELL, jabana);
        save("GSB-JBN-MBG-001", "Kibungo", ELocationType.VILLAGE, mubuga);
        save("GSB-JBN-MBG-002", "Kivumu", ELocationType.VILLAGE, mubuga);

        // Jali
        Location jali = save("GSB-JLI", "Jali", ELocationType.SECTOR, district);
        Location murama = save("GSB-JLI-MRM", "Murama", ELocationType.CELL, jali);
        save("GSB-JLI-MRM-001", "Gatare", ELocationType.VILLAGE, murama);
        save("GSB-JLI-MRM-002", "Ruhinga", ELocationType.VILLAGE, murama);
        Location kajevuba = save("GSB-JLI-KJV", "Kajevuba", ELocationType.CELL, jali);
        save("GSB-JLI-KJV-001", "Nyakabanda", ELocationType.VILLAGE, kajevuba);
        save("GSB-JLI-KJV-002", "Rwesero", ELocationType.VILLAGE, kajevuba);

        // Kacyiru
        Location kacyiru = save("GSB-KCR", "Kacyiru", ELocationType.SECTOR, district);
        Location kamatamu = save("GSB-KCR-KMT", "Kamatamu", ELocationType.CELL, kacyiru);
        save("GSB-KCR-KMT-001", "Ubwiyunge", ELocationType.VILLAGE, kamatamu);
        save("GSB-KCR-KMT-002", "Indatwa", ELocationType.VILLAGE, kamatamu);
        save("GSB-KCR-KMT-003", "Imena", ELocationType.VILLAGE, kamatamu);
        Location kamutwa = save("GSB-KCR-KMW", "Kamutwa", ELocationType.CELL, kacyiru);
        save("GSB-KCR-KMW-001", "Inkingi", ELocationType.VILLAGE, kamutwa);
        save("GSB-KCR-KMW-002", "Intego", ELocationType.VILLAGE, kamutwa);

        // Kimihurura
        Location kimihurura = save("GSB-KMH", "Kimihurura", ELocationType.SECTOR, district);
        Location rugando = save("GSB-KMH-RGD", "Rugando", ELocationType.CELL, kimihurura);
        save("GSB-KMH-RGD-001", "Ubumwe", ELocationType.VILLAGE, rugando);
        save("GSB-KMH-RGD-002", "Intsinzi", ELocationType.VILLAGE, rugando);
        Location kibagabaga = save("GSB-KMH-KBG", "Kibagabaga", ELocationType.CELL, kimihurura);
        save("GSB-KMH-KBG-001", "Urugwiro", ELocationType.VILLAGE, kibagabaga);
        save("GSB-KMH-KBG-002", "Ineza", ELocationType.VILLAGE, kibagabaga);

        // Kimironko
        Location kimironko = save("GSB-KMR", "Kimironko", ELocationType.SECTOR, district);
        Location kiboza = save("GSB-KMR-KBZ", "Kiboza", ELocationType.CELL, kimironko);
        save("GSB-KMR-KBZ-001", "Imena", ELocationType.VILLAGE, kiboza);
        save("GSB-KMR-KBZ-002", "Impano", ELocationType.VILLAGE, kiboza);
        save("GSB-KMR-KBZ-003", "Ingabo", ELocationType.VILLAGE, kiboza);
        Location bibare = save("GSB-KMR-BBR", "Bibare", ELocationType.CELL, kimironko);
        save("GSB-KMR-BBR-001", "Umwezi", ELocationType.VILLAGE, bibare);
        save("GSB-KMR-BBR-002", "Urumuli", ELocationType.VILLAGE, bibare);

        // Kinyinya
        Location kinyinya = save("GSB-KNY", "Kinyinya", ELocationType.SECTOR, district);
        Location gasharu = save("GSB-KNY-GSR", "Gasharu", ELocationType.CELL, kinyinya);
        save("GSB-KNY-GSR-001", "Indamutsa", ELocationType.VILLAGE, gasharu);
        save("GSB-KNY-GSR-002", "Impuhwe", ELocationType.VILLAGE, gasharu);
        Location kagugu = save("GSB-KNY-KGG", "Kagugu", ELocationType.CELL, kinyinya);
        save("GSB-KNY-KGG-001", "Urukundo", ELocationType.VILLAGE, kagugu);
        save("GSB-KNY-KGG-002", "Ibyishimo", ELocationType.VILLAGE, kagugu);

        // Ndera
        Location ndera = save("GSB-NDR", "Ndera", ELocationType.SECTOR, district);
        Location masoro = save("GSB-NDR-MSR", "Masoro", ELocationType.CELL, ndera);
        save("GSB-NDR-MSR-001", "Umurava", ELocationType.VILLAGE, masoro);
        save("GSB-NDR-MSR-002", "Amarembo", ELocationType.VILLAGE, masoro);
        Location kibenga = save("GSB-NDR-KBG", "Kibenga", ELocationType.CELL, ndera);
        save("GSB-NDR-KBG-001", "Ikigega", ELocationType.VILLAGE, kibenga);
        save("GSB-NDR-KBG-002", "Imbuga", ELocationType.VILLAGE, kibenga);

        // Nduba
        Location nduba = save("GSB-NDB", "Nduba", ELocationType.SECTOR, district);
        Location shyorongi = save("GSB-NDB-SHR", "Shyorongi", ELocationType.CELL, nduba);
        save("GSB-NDB-SHR-001", "Intego", ELocationType.VILLAGE, shyorongi);
        save("GSB-NDB-SHR-002", "Ingenzi", ELocationType.VILLAGE, shyorongi);
        Location cyaruzinge = save("GSB-NDB-CRZ", "Cyaruzinge", ELocationType.CELL, nduba);
        save("GSB-NDB-CRZ-001", "Amahoro", ELocationType.VILLAGE, cyaruzinge);
        save("GSB-NDB-CRZ-002", "Teza", ELocationType.VILLAGE, cyaruzinge);

        // Remera
        Location remera = save("GSB-RMR", "Remera", ELocationType.SECTOR, district);
        Location nyabisindu = save("GSB-RMR-NYS", "Nyabisindu", ELocationType.CELL, remera);
        save("GSB-RMR-NYS-001", "Inyarurembo", ELocationType.VILLAGE, nyabisindu);
        save("GSB-RMR-NYS-002", "Abadahemuka", ELocationType.VILLAGE, nyabisindu);
        Location rukiri2 = save("GSB-RMR-RKR", "Rukiri", ELocationType.CELL, remera);
        save("GSB-RMR-RKR-001", "Isangano", ELocationType.VILLAGE, rukiri2);
        save("GSB-RMR-RKR-002", "Ubumwe", ELocationType.VILLAGE, rukiri2);

        // Rusororo
        Location rusororo = save("GSB-RSR", "Rusororo", ELocationType.SECTOR, district);
        Location kabuga = save("GSB-RSR-KBG", "Kabuga", ELocationType.CELL, rusororo);
        save("GSB-RSR-KBG-001", "Uburanga", ELocationType.VILLAGE, kabuga);
        save("GSB-RSR-KBG-002", "Intwari", ELocationType.VILLAGE, kabuga);
        Location gasagara2 = save("GSB-RSR-GSG", "Gasagara", ELocationType.CELL, rusororo);
        save("GSB-RSR-GSG-001", "Imbuto", ELocationType.VILLAGE, gasagara2);
        save("GSB-RSR-GSG-002", "Impano", ELocationType.VILLAGE, gasagara2);

        // Rutunga
        Location rutunga = save("GSB-RTG", "Rutunga", ELocationType.SECTOR, district);
        Location nyagahinga = save("GSB-RTG-NYH", "Nyagahinga", ELocationType.CELL, rutunga);
        save("GSB-RTG-NYH-001", "Inkomane", ELocationType.VILLAGE, nyagahinga);
        save("GSB-RTG-NYH-002", "Umushumba", ELocationType.VILLAGE, nyagahinga);
        Location bwerankori = save("GSB-RTG-BWR", "Bwerankori", ELocationType.CELL, rutunga);
        save("GSB-RTG-BWR-001", "Intambwe", ELocationType.VILLAGE, bwerankori);
        save("GSB-RTG-BWR-002", "Imbaraga", ELocationType.VILLAGE, bwerankori);
    }

    // ==================== KICUKIRO DISTRICT ====================
    private void seedKicukiro(Location district) {
        // Gahanga
        Location gahanga = save("KCK-GHG", "Gahanga", ELocationType.SECTOR, district);
        Location nunga = save("KCK-GHG-NNG", "Nunga", ELocationType.CELL, gahanga);
        save("KCK-GHG-NNG-001", "Ingenzi", ELocationType.VILLAGE, nunga);
        save("KCK-GHG-NNG-002", "Ikaze", ELocationType.VILLAGE, nunga);
        Location karembure = save("KCK-GHG-KRM", "Karembure", ELocationType.CELL, gahanga);
        save("KCK-GHG-KRM-001", "Amahoro", ELocationType.VILLAGE, karembure);
        save("KCK-GHG-KRM-002", "Ubumwe", ELocationType.VILLAGE, karembure);
        Location gasharu2 = save("KCK-GHG-GSR", "Gasharu", ELocationType.CELL, gahanga);
        save("KCK-GHG-GSR-001", "Teza", ELocationType.VILLAGE, gasharu2);
        save("KCK-GHG-GSR-002", "Urumuri", ELocationType.VILLAGE, gasharu2);

        // Gatenga
        Location gatenga = save("KCK-GTG", "Gatenga", ELocationType.SECTOR, district);
        Location nyarurama = save("KCK-GTG-NYR", "Nyarurama", ELocationType.CELL, gatenga);
        save("KCK-GTG-NYR-001", "Inkingi", ELocationType.VILLAGE, nyarurama);
        save("KCK-GTG-NYR-002", "Umucyo", ELocationType.VILLAGE, nyarurama);
        Location gatenga_c = save("KCK-GTG-GTC", "Gatenga", ELocationType.CELL, gatenga);
        save("KCK-GTG-GTC-001", "Ibyishimo", ELocationType.VILLAGE, gatenga_c);
        save("KCK-GTG-GTC-002", "Impuhwe", ELocationType.VILLAGE, gatenga_c);

        // Gikondo
        Location gikondo = save("KCK-GKD", "Gikondo", ELocationType.SECTOR, district);
        Location kanserege = save("KCK-GKD-KNS", "Kanserege", ELocationType.CELL, gikondo);
        save("KCK-GKD-KNS-001", "Imena", ELocationType.VILLAGE, kanserege);
        save("KCK-GKD-KNS-002", "Umwezi", ELocationType.VILLAGE, kanserege);
        Location kagarama = save("KCK-GKD-KGR", "Kagarama", ELocationType.CELL, gikondo);
        save("KCK-GKD-KGR-001", "Intore", ELocationType.VILLAGE, kagarama);
        save("KCK-GKD-KGR-002", "Uruhongore", ELocationType.VILLAGE, kagarama);

        // Kagarama
        Location kagaramaSec = save("KCK-KGR", "Kagarama", ELocationType.SECTOR, district);
        Location muyange = save("KCK-KGR-MYG", "Muyange", ELocationType.CELL, kagaramaSec);
        save("KCK-KGR-MYG-001", "Intambwe", ELocationType.VILLAGE, muyange);
        save("KCK-KGR-MYG-002", "Isangano", ELocationType.VILLAGE, muyange);
        Location rukatsa = save("KCK-KGR-RKT", "Rukatsa", ELocationType.CELL, kagaramaSec);
        save("KCK-KGR-RKT-001", "Urukundo", ELocationType.VILLAGE, rukatsa);
        save("KCK-KGR-RKT-002", "Indatwa", ELocationType.VILLAGE, rukatsa);

        // Kanombe
        Location kanombe = save("KCK-KNB", "Kanombe", ELocationType.SECTOR, district);
        Location busanza = save("KCK-KNB-BSZ", "Busanza", ELocationType.CELL, kanombe);
        save("KCK-KNB-BSZ-001", "Uburanga", ELocationType.VILLAGE, busanza);
        save("KCK-KNB-BSZ-002", "Umurava", ELocationType.VILLAGE, busanza);
        Location karama = save("KCK-KNB-KRM", "Karama", ELocationType.CELL, kanombe);
        save("KCK-KNB-KRM-001", "Intsinzi", ELocationType.VILLAGE, karama);
        save("KCK-KNB-KRM-002", "Intwari", ELocationType.VILLAGE, karama);

        // Kicukiro
        Location kicukiroSec = save("KCK-KCK", "Kicukiro", ELocationType.SECTOR, district);
        Location ngoma = save("KCK-KCK-NGM", "Ngoma", ELocationType.CELL, kicukiroSec);
        save("KCK-KCK-NGM-001", "Abadahemuka", ELocationType.VILLAGE, ngoma);
        save("KCK-KCK-NGM-002", "Imbuga", ELocationType.VILLAGE, ngoma);
        Location kagina = save("KCK-KCK-KGN", "Kagina", ELocationType.CELL, kicukiroSec);
        save("KCK-KCK-KGN-001", "Ikigega", ELocationType.VILLAGE, kagina);
        save("KCK-KCK-KGN-002", "Ingabo", ELocationType.VILLAGE, kagina);

        // Kigarama
        Location kigarama = save("KCK-KGM", "Kigarama", ELocationType.SECTOR, district);
        Location kigali_c = save("KCK-KGM-KGL", "Kigali", ELocationType.CELL, kigarama);
        save("KCK-KGM-KGL-001", "Amarembo", ELocationType.VILLAGE, kigali_c);
        save("KCK-KGM-KGL-002", "Imbaraga", ELocationType.VILLAGE, kigali_c);
        Location gateko = save("KCK-KGM-GTK", "Gateko", ELocationType.CELL, kigarama);
        save("KCK-KGM-GTK-001", "Umurava", ELocationType.VILLAGE, gateko);
        save("KCK-KGM-GTK-002", "Ingenzi", ELocationType.VILLAGE, gateko);

        // Masaka
        Location masaka = save("KCK-MSK", "Masaka", ELocationType.SECTOR, district);
        Location cyimo = save("KCK-MSK-CYM", "Cyimo", ELocationType.CELL, masaka);
        save("KCK-MSK-CYM-001", "Umucyo", ELocationType.VILLAGE, cyimo);
        save("KCK-MSK-CYM-002", "Ubwiyunge", ELocationType.VILLAGE, cyimo);
        Location mbabe = save("KCK-MSK-MBB", "Mbabe", ELocationType.CELL, masaka);
        save("KCK-MSK-MBB-001", "Teza", ELocationType.VILLAGE, mbabe);
        save("KCK-MSK-MBB-002", "Ikaze", ELocationType.VILLAGE, mbabe);

        // Niboye
        Location niboye = save("KCK-NBY", "Niboye", ELocationType.SECTOR, district);
        Location niboye_c = save("KCK-NBY-NBY", "Niboye", ELocationType.CELL, niboye);
        save("KCK-NBY-NBY-001", "Urumuri", ELocationType.VILLAGE, niboye_c);
        save("KCK-NBY-NBY-002", "Ineza", ELocationType.VILLAGE, niboye_c);
        Location gatare = save("KCK-NBY-GTR", "Gatare", ELocationType.CELL, niboye);
        save("KCK-NBY-GTR-001", "Ituze", ELocationType.VILLAGE, gatare);
        save("KCK-NBY-GTR-002", "Amahoro", ELocationType.VILLAGE, gatare);

        // Nyarugunga
        Location nyarugunga = save("KCK-NYG", "Nyarugunga", ELocationType.SECTOR, district);
        Location nonko = save("KCK-NYG-NNK", "Nonko", ELocationType.CELL, nyarugunga);
        save("KCK-NYG-NNK-001", "Impano", ELocationType.VILLAGE, nonko);
        save("KCK-NYG-NNK-002", "Inkomane", ELocationType.VILLAGE, nonko);
        Location kamashashi = save("KCK-NYG-KMS", "Kamashashi", ELocationType.CELL, nyarugunga);
        save("KCK-NYG-KMS-001", "Umushumba", ELocationType.VILLAGE, kamashashi);
        save("KCK-NYG-KMS-002", "Urugwiro", ELocationType.VILLAGE, kamashashi);
    }

    // ==================== NYARUGENGE DISTRICT ====================
    private void seedNyarugenge(Location district) {
        // Gitega
        Location gitega = save("NYR-GTG", "Gitega", ELocationType.SECTOR, district);
        Location akabahizi = save("NYR-GTG-AKB", "Akabahizi", ELocationType.CELL, gitega);
        save("NYR-GTG-AKB-001", "Ubumwe", ELocationType.VILLAGE, akabahizi);
        save("NYR-GTG-AKB-002", "Intsinzi", ELocationType.VILLAGE, akabahizi);
        Location rebero = save("NYR-GTG-RBR", "Rebero", ELocationType.CELL, gitega);
        save("NYR-GTG-RBR-001", "Inkingi", ELocationType.VILLAGE, rebero);
        save("NYR-GTG-RBR-002", "Imena", ELocationType.VILLAGE, rebero);

        // Kanyinya
        Location kanyinya = save("NYR-KNY", "Kanyinya", ELocationType.SECTOR, district);
        Location kabuye = save("NYR-KNY-KBY", "Kabuye", ELocationType.CELL, kanyinya);
        save("NYR-KNY-KBY-001", "Indamutsa", ELocationType.VILLAGE, kabuye);
        save("NYR-KNY-KBY-002", "Ingenzi", ELocationType.VILLAGE, kabuye);
        Location kinyaga = save("NYR-KNY-KNG", "Kinyaga", ELocationType.CELL, kanyinya);
        save("NYR-KNY-KNG-001", "Ubutwari", ELocationType.VILLAGE, kinyaga);
        save("NYR-KNY-KNG-002", "Imbuto", ELocationType.VILLAGE, kinyaga);

        // Kigali (Sector)
        Location kigaliSec = save("NYR-KGL", "Kigali", ELocationType.SECTOR, district);
        Location nyarugenge_c = save("NYR-KGL-NYR", "Nyarugenge", ELocationType.CELL, kigaliSec);
        save("NYR-KGL-NYR-001", "Amajyambere", ELocationType.VILLAGE, nyarugenge_c);
        save("NYR-KGL-NYR-002", "Ibyishimo", ELocationType.VILLAGE, nyarugenge_c);
        Location biryogo_c = save("NYR-KGL-BRY", "Biryogo", ELocationType.CELL, kigaliSec);
        save("NYR-KGL-BRY-001", "Ikaze", ELocationType.VILLAGE, biryogo_c);
        save("NYR-KGL-BRY-002", "Intego", ELocationType.VILLAGE, biryogo_c);

        // Kimisagara
        Location kimisagara = save("NYR-KMS", "Kimisagara", ELocationType.SECTOR, district);
        Location kimisagara_c = save("NYR-KMS-KMS", "Kimisagara", ELocationType.CELL, kimisagara);
        save("NYR-KMS-KMS-001", "Urukundo", ELocationType.VILLAGE, kimisagara_c);
        save("NYR-KMS-KMS-002", "Impuhwe", ELocationType.VILLAGE, kimisagara_c);
        Location cyivugizo = save("NYR-KMS-CYV", "Cyivugizo", ELocationType.CELL, kimisagara);
        save("NYR-KMS-CYV-001", "Umwezi", ELocationType.VILLAGE, cyivugizo);
        save("NYR-KMS-CYV-002", "Intore", ELocationType.VILLAGE, cyivugizo);

        // Mageragere
        Location mageragere = save("NYR-MGR", "Mageragere", ELocationType.SECTOR, district);
        Location ruhinga = save("NYR-MGR-RHG", "Ruhinga", ELocationType.CELL, mageragere);
        save("NYR-MGR-RHG-001", "Urumuli", ELocationType.VILLAGE, ruhinga);
        save("NYR-MGR-RHG-002", "Uburanga", ELocationType.VILLAGE, ruhinga);
        Location kavumu = save("NYR-MGR-KVM", "Kavumu", ELocationType.CELL, mageragere);
        save("NYR-MGR-KVM-001", "Isangano", ELocationType.VILLAGE, kavumu);
        save("NYR-MGR-KVM-002", "Abadahemuka", ELocationType.VILLAGE, kavumu);

        // Muhima
        Location muhima = save("NYR-MHM", "Muhima", ELocationType.SECTOR, district);
        Location muhima_c = save("NYR-MHM-MHM", "Muhima", ELocationType.CELL, muhima);
        save("NYR-MHM-MHM-001", "Amarembo", ELocationType.VILLAGE, muhima_c);
        save("NYR-MHM-MHM-002", "Ingenzi", ELocationType.VILLAGE, muhima_c);
        Location akabeza = save("NYR-MHM-AKB", "Akabeza", ELocationType.CELL, muhima);
        save("NYR-MHM-AKB-001", "Umucyo", ELocationType.VILLAGE, akabeza);
        save("NYR-MHM-AKB-002", "Teza", ELocationType.VILLAGE, akabeza);

        // Nyakabanda
        Location nyakabanda = save("NYR-NKB", "Nyakabanda", ELocationType.SECTOR, district);
        Location nyakabanda_c = save("NYR-NKB-NKB", "Nyakabanda", ELocationType.CELL, nyakabanda);
        save("NYR-NKB-NKB-001", "Intambwe", ELocationType.VILLAGE, nyakabanda_c);
        save("NYR-NKB-NKB-002", "Imbaraga", ELocationType.VILLAGE, nyakabanda_c);
        Location cyahafi = save("NYR-NKB-CYH", "Cyahafi", ELocationType.CELL, nyakabanda);
        save("NYR-NKB-CYH-001", "Umurava", ELocationType.VILLAGE, cyahafi);
        save("NYR-NKB-CYH-002", "Imbuga", ELocationType.VILLAGE, cyahafi);

        // Nyamirambo
        Location nyamirambo = save("NYR-NMR", "Nyamirambo", ELocationType.SECTOR, district);
        Location nyamirambo_c = save("NYR-NMR-NMR", "Nyamirambo", ELocationType.CELL, nyamirambo);
        save("NYR-NMR-NMR-001", "Ikigega", ELocationType.VILLAGE, nyamirambo_c);
        save("NYR-NMR-NMR-002", "Ingabo", ELocationType.VILLAGE, nyamirambo_c);
        Location mumena = save("NYR-NMR-MMN", "Mumena", ELocationType.CELL, nyamirambo);
        save("NYR-NMR-MMN-001", "Ubwiyunge", ELocationType.VILLAGE, mumena);
        save("NYR-NMR-MMN-002", "Ineza", ELocationType.VILLAGE, mumena);

        // Nyarugenge
        Location nyarugengeSec = save("NYR-NYR", "Nyarugenge", ELocationType.SECTOR, district);
        Location rugenge = save("NYR-NYR-RGG", "Rugenge", ELocationType.CELL, nyarugengeSec);
        save("NYR-NYR-RGG-001", "Amahoro", ELocationType.VILLAGE, rugenge);
        save("NYR-NYR-RGG-002", "Uruhongore", ELocationType.VILLAGE, rugenge);
        Location kiyovu = save("NYR-NYR-KYV", "Kiyovu", ELocationType.CELL, nyarugengeSec);
        save("NYR-NYR-KYV-001", "Indatwa", ELocationType.VILLAGE, kiyovu);
        save("NYR-NYR-KYV-002", "Inyarurembo", ELocationType.VILLAGE, kiyovu);

        // Rwezamenyo
        Location rwezamenyo = save("NYR-RWZ", "Rwezamenyo", ELocationType.SECTOR, district);
        Location rwezamenyo_c = save("NYR-RWZ-RWZ", "Rwezamenyo", ELocationType.CELL, rwezamenyo);
        save("NYR-RWZ-RWZ-001", "Inkomane", ELocationType.VILLAGE, rwezamenyo_c);
        save("NYR-RWZ-RWZ-002", "Umushumba", ELocationType.VILLAGE, rwezamenyo_c);
        Location agatare = save("NYR-RWZ-AGT", "Agatare", ELocationType.CELL, rwezamenyo);
        save("NYR-RWZ-AGT-001", "Urugwiro", ELocationType.VILLAGE, agatare);
        save("NYR-RWZ-AGT-002", "Ituze", ELocationType.VILLAGE, agatare);
    }

    // ==================== HELPER ====================
    private Location save(String code, String name, ELocationType type, Location parent) {
        Location loc = new Location();
        loc.setCode(code);
        loc.setName(name);
        loc.setType(type);
        loc.setParent(parent);
        return locationRepo.save(loc);
    }
}
