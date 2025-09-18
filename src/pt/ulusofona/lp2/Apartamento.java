package pt.ulusofona.lp2;

public class Apartamento {

    String nomeRua = "";
    String localidade = "";
    String pais = "";
    String numPorta;

    public Apartamento(String nomeRua, int numPorta, String localidade, String pais)
    {
        this.nomeRua = nomeRua;
        this.localidade = localidade;
        this.pais = pais;
        this.numPorta = Integer.toString(numPorta);
    }

    @Override
    public String toString() {
        return nomeRua+" "+numPorta+", "+localidade+", "+pais;
    }
    public String getNomeRua()
    {
        return nomeRua;
    }
}
