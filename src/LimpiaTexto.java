public class LimpiaTexto {

    public static String limpiarTexto(String texto){

        texto = texto.trim();

        texto = texto.replace("\t","");
        texto = texto.replace("\n","");
        texto = texto.replace("\r","");

        texto = texto.replaceAll("\\s+"," ");

        String[] palabras = texto.toLowerCase().split(" ");

        String resultado="";

        for(String palabra : palabras){

            if(!palabra.isEmpty()){

                resultado += Character.toUpperCase(
                        palabra.charAt(0))
                        + palabra.substring(1)
                        + " ";
            }
        }

        return resultado.trim();
    }


    public static void main(String[] args) {

        String texto = " jUaN pÉrez\t\nGARCIA ";

        String resultado = limpiarTexto(texto);

        System.out.println("Texto original:");
        System.out.println(texto);

        System.out.println("Texto limpio:");
        System.out.println(resultado);

    }
}