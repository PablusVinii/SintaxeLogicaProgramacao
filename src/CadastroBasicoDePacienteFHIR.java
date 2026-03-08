public class CadastroBasicoDePacienteFHIR {
    public static void main(String[] args) {

        // DECLARAÇÃO DAS VARIAVEIS

        String nomeDoPaciente = "João Silva";   // Nome do Paciente
        String cpf = "123.456.789-00";          // CPF: 11 dígitos sem formatação
        int idade = 32;                         // Idade em anos
        double peso = 85.6;                     // Peso em kg com casas decimais
        float altura = 1.75F;                   // Altura em metros
        boolean ativo = true;                   // Ativo no sistema
        char sexo = 'M';                        // Sexo biológico ('M' ou 'F')
        long timestamp = 748625979000L;        // Milissegundos desde 06/06/2025

        // IMPRESSAO DOS DADOS E TIPOS

        System.out.println("### CADASTRO DE PACIENTE FHIR ###");
        System.out.println("Nome: "+nomeDoPaciente+ " (Tipo: String)");
        System.out.println("CPF: "+cpf+" (Tipo: String)");
        System.out.println("Idade: "+idade+" (Tipo: Int)");
        System.out.println("Peso: "+ peso+ " (Tipo: Double)");
        System.out.println("Altura: "+altura+" (Tipo: Float)");
        System.out.println("Ativo no sistema: "+ativo+" (Tipo: Boolean)");
        System.out.println("Sexo: "+sexo+" (Tipo: Char)");
        System.out.println("Timestamp: "+timestamp+ " ms (Tipo: long)");


        // DESAFIO EXTRA

        int maxInt = Integer.MAX_VALUE;
        System.out.println("Valor máximo de INT: "+maxInt);

        long cpfNumerico = 12345678901L;
        System.out.println("CPF em Long (apenas para demonstração de espaço): "+cpfNumerico);



    }


}

