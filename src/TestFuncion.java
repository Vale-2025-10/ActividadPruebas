import java.io.*;

public class TestFuncion {

    public static void main(String[] args){

        int total=0;
        int exitosas=0;
        int fallidas=0;
        int ultimaLinea=0;

        try{

            BufferedReader br=
                    new BufferedReader(
                    new FileReader(
                    "pruebas.txt"));

            String linea;

            while((linea=br.readLine())!=null){

                ultimaLinea++;

                total++;

                String[] datos=
                        linea.split(";");

                String entrada=
                        datos[0];

                String esperado=
                        datos[1];

                String resultado=
                        LimpiaTexto.limpiarTexto(
                        entrada);

                if(resultado.equals(
                        esperado)){

                    exitosas++;

                    System.out.println(
                    "Prueba "
                    +total+
                    ": Paso");

                }else{

                    fallidas++;

                    System.out.println(
                    "Prueba "
                    +total+
                    ": Falló");

                }

            }

            br.close();

            double porcentaje=
            ((double)exitosas/
            total)*100;

            System.out.println(
            "-------------");

            System.out.println(
            "Pruebas ejecutadas: "
            +total);

            System.out.println(
            "Pruebas exitosas: "
            +exitosas);

            System.out.println(
            "Pruebas fallidas: "
            +fallidas);

            System.out.println(
            "Última línea procesada: "
            +ultimaLinea);

            System.out.println(
            "Porcentaje de éxito: "
            +porcentaje+"%");

        }

        catch(Exception e){

            System.out.println(
            "Error: "
            +e.getMessage());

        }

    }

}