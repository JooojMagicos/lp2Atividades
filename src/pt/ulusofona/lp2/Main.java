package pt.ulusofona.lp2;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static Pessoa[] novosAmigos()
    {

        Pessoa[] amegos = new Pessoa[2];
        amegos[0] = new Pessoa("joao", "alberto");
        amegos[1] = new Pessoa("alberto","joao", new Apartamento("rua",123,"localidade","pais"));
        return amegos;

    }

    public static HashMap<String,ArrayList<Pessoa>> f1_agrupaPessoasPorMorada(Pessoa[] pessoas)
    {
        HashMap<String,ArrayList<Pessoa>> pessoasMoradas = new HashMap<>();


        for (Pessoa gente : pessoas)
        {
            if (gente.morada == null) {continue;}

            if (pessoasMoradas.containsKey(gente.morada.getNomeRua()))
            {
                pessoasMoradas.get(gente.morada.getNomeRua()).add(gente);
            }
            else
            {

                pessoasMoradas.put(gente.morada.getNomeRua(),new ArrayList<>());
                pessoasMoradas.get(gente.morada.getNomeRua()).add(gente);

            }
        }
        return pessoasMoradas;
    }

    public static void main(String[] args)
    {

        Pessoa[] amegos = novosAmigos();
        System.out.println(amegos[0].toString()+"\n"+amegos[1].toString());

    }
}