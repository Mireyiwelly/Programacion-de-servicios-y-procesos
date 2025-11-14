package gva.psp;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WordCounter {
    private Map<String, Integer> palabras;

    public WordCounter(List<String> aBuscar) {
        this.palabras = Rellenar(aBuscar);
    }

    //Método para agregar los elementos al map
    public Map<String, Integer> Rellenar(List<String> aBuscar){
        Map<String, Integer> palabritas = new HashMap<>();
        for(String s : aBuscar)
            palabritas.put(s, 0);
        return palabritas;
    }

    //Método add para establecer la cantidad de veces que ha salido la palabra
    public void add(String word, int counter){
        if(this.palabras.containsKey(word))
            this.palabras.put(word, counter);
    }
}
