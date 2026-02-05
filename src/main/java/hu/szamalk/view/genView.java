package hu.szamalk.view;

import hu.szamalk.model.GenFRead;

import java.util.Map;

public class genView {
    public void valami(GenFRead gen){
        System.out.println("1. feladat: " + gen.f1_autoDB());
        System.out.println("2. feladat: " + gen.f2_BMWDB());
        System.out.println("3. feladat: " + gen.f3_bmwMaxArTulaj());
        System.out.println("4. feladat: " + gen.f4_van2000utaniVW());
        System.out.println("5. feladat: " + gen.f5_mindenAutoAra3MFeletti());
        System.out.println("6. Feladat: " + gen.f6_autoTipusokSzama());
        System.out.println("7. Feladat:");
        for (Map.Entry<String, Long> item : gen.f7_melyikTipusbolMennyi().entrySet()){
            System.out.println(item.getKey() + ": " + item.getValue() + " db");
        }
    }
}
