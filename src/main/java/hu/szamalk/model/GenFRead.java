package hu.szamalk.model;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class GenFRead {
    List<Auto> autok;

    public GenFRead() {
        autok = new ArrayList<>();
        ;
        try {
            Path path = Paths.get(getClass().getResource("/beolv.txt").toURI());
            String[] lines = Files.readAllLines(path).toArray(new String[0]);

            for (int i = 1; i < lines.length; i++){
                String[] k = lines[i].split(";");
                autok.add(new Auto(k[0], k[1], Integer.parseInt(k[2]), Integer.parseInt(k[3]), k[4]));
            }
        }
        catch(Exception ex){
            System.out.println("Ez nem sikerült.");
        }
    }

    public List<Auto> getAutok(){
        List<Auto> nAutok = new ArrayList<>();
        for(Auto item : autok){
            nAutok.add(item);
        }
        return nAutok;
    }

    public int f1_autoDB(){
        return autok.size();
    }

    public long f2_BMWDB(){
        return autok.stream().filter(x -> x.getMarka().equalsIgnoreCase("BMW")).count();
    }

    public String f3_bmwMaxArTulaj(){
        Auto auto = autok.stream()
                .max(Comparator.comparingInt(Auto::getAr))
                .orElse(null);
        return auto.getTulaj();
    }

    public boolean f4_van2000utaniVW(){
        return autok.stream().filter(x -> x.getMarka().equalsIgnoreCase("VW") && x.getGyartev() > 2000).count() > 0;
    }

    public boolean f5_mindenAutoAra3MFeletti(){
        return autok.stream().filter(x -> x.getAr() > 3_000_000).count() == autok.size();
    }

    public long f6_autoTipusokSzama(){
        Set<String> markak = new HashSet<>();
        for(Auto item : autok){
            markak.add(item.getMarka());
        }
        return markak.size();
    }

    public HashMap<String, Long> f7_melyikTipusbolMennyi(){
        Set<String> markak = new HashSet<>();
        for(Auto item : autok){
            markak.add(item.getMarka());
        }
        HashMap<String, Long> hm = new HashMap<>();
        for(String marka : markak){
            hm.put(marka, autok.stream().filter(x -> x.getMarka().equalsIgnoreCase(marka)).count());
        }
        return hm;
    }
}
