public class LimiteseTiposDeDadosClinicos {
    public static void main(String[] args) {
        long mxValeu = Long.MAX_VALUE;
        byte cnesByte = Byte.MAX_VALUE;
        short cnesShort = Short.MAX_VALUE;
        int cnesInt = Integer.MAX_VALUE;

        // PARTE A
        long milissegundosEmUmAno = 1000L * 60 * 60 * 24 * 365;
        long anosRepresentados = mxValeu / milissegundosEmUmAno;

        System.out.println("Valor máximo do Long: " +mxValeu);
        System.out.println("Quantidade de anos que o Long suporta: "+anosRepresentados);

        // PARTE B
        System.out.println("Valor máximo do byte: "+cnesByte);
        System.out.println("Valor maximo do Short: "+cnesShort);
        System.out.println("Valor maximo do Int: "+cnesInt);


        // Casting de maior pra menor Narrowing
        cnesByte = (byte) 9999999;
        cnesShort = (short) 9999999;
        cnesInt = (int) 999999;


        System.out.println("Casting: "+cnesByte);
        System.out.println("Casting: "+cnesShort);
        System.out.println("Casting: "+cnesInt);

        // PARTE C

        float exameGlicemiaFloat = 5.6F;
        double exameGlicemiaDouble = 5.6;
        float fatorFloat = 18.0182F;
        double fatorDouble = 18.0182;

        float resGlicemiaFloat = fatorFloat * exameGlicemiaFloat;
        double resGlicemiaDouble = fatorDouble * exameGlicemiaDouble;

        System.out.println("Resultado Float: "+resGlicemiaFloat);
        System.out.println("Resultado Double: "+resGlicemiaDouble);


    }
}
