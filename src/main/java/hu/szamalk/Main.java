package hu.szamalk;

import hu.szamalk.controller.genCont;
import hu.szamalk.model.GenFRead;
import hu.szamalk.view.genView;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        new genCont(new GenFRead(), new genView());
    }
}