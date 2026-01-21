package cat.tecnocampus.AwayMissionTest.domain;

import cat.tecnocampus.AwayMissionTest.application.dto.UnidadDTO;

import java.util.List;

public class Map {

    private static List<UnidadDTO> unidades;
    public Map(List<UnidadDTO> unidades) {
        this.unidades = unidades;
    }

    public static String updateMap() {

            // Asegura que la lista no sea null para evitar NPE en el postconstruct
            if (unidades == null) {
                unidades = new java.util.ArrayList<>();
            }

            if (unidades.isEmpty()) {
                return "Mapa vacío: no hay unidades";
            }

            StringBuilder sb = new StringBuilder();
            for (Object u : unidades) { // usar el tipo real si lo conoces (por ejemplo Unidad)
                // Mantén aquí la lógica original para convertir cada unidad a texto
                sb.append(u.toString()).append("\n");
            }




        String fullMap="";
        int filas = 32;     // número de filas de hexágonos
        int columnas = 32;
        int [][] tablero;
        tablero= new int[][]{
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {1, 1, 1, 0, 2, 2, 0, 4, 4, 4, 4, 4, 0, 0, 0, 0, 0, 2, 2, 0, 1, 1, 1, 0, 2, 2, 2, 2, 0, 1, 1, 1},
                {0, 1, 1, 0, 2, 2, 0, 0, 4, 4, 4, 4, 0, 2, 2, 0, 0, 2, 2, 0, 1, 1, 1, 0, 0, 2, 2, 2, 2, 0, 1, 1},
                {0, 0, 1, 0, 2, 2, 0, 4, 4, 4, 4, 4, 0, 2, 2, 0, 0, 2, 2, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 1, 1, 1},
                {0, 0, 1, 0, 2, 2, 0, 0, 0, 0, 4, 4, 0, 0, 1, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 1, 1, 0, 3, 3, 3, 3},
                {0, 0, 0, 0, 2, 2, 5, 5, 0, 4, 4, 4, 0, 2, 2, 0, 0, 1, 1, 0, 1, 1, 1, 0, 1, 1, 0, 3, 3, 3, 3, 3},
                {0, 0, 0, 0, 2, 2, 5, 5, 5, 0, 4, 4, 0, 2, 2, 0, 0, 1, 1, 0, 1, 1, 1, 0, 0, 2, 1, 0, 0, 0, 3, 3},
                {0, 0, 0, 0, 0, 0, 5, 5, 0, 3, 3, 1, 0, 1, 1, 0, 0, 1, 1, 0, 1, 1, 1, 0, 2, 2, 1, 1, 1, 0, 3, 3},
                {0, 0, 0, 0, 2, 2, 0, 5, 5, 0, 3, 1, 2, 2, 2, 0, 0, 1, 1, 0, 1, 1, 1, 0, 0, 2, 1, 1, 1, 0, 3, 3},
                {0, 0, 0, 0, 2, 2, 0, 5, 0, 3, 3, 1, 2, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 0, 3, 3, 3, 3, 0, 0, 0, 1, 1},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 5, 5, 0, 2, 2, 0, 3, 3, 3, 0, 0, 0, 0, 1, 1},
                {0, 1, 1, 0, 3, 3, 4, 4, 0, 2, 2, 1, 3, 3, 3, 0, 0, 5, 5, 5, 0, 2, 0, 3, 3, 3, 3, 0, 0, 0, 0, 0},
                {0, 1, 1, 0, 3, 3, 4, 4, 0, 2, 2, 1, 3, 3, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 0, 0, 4, 4, 4, 4},
                {0, 0, 0, 0, 3, 3, 4, 4, 4, 0, 2, 1, 3, 3, 3, 0, 0, 3, 3, 3, 3, 0, 2, 2, 0, 1, 1, 0, 0, 4, 4, 4}
        };

        int altura=0;
        String[] hex = {
                "  ___ ",
                " / "+altura+" \\",
                " \\___/"
        };

        for (int fila = 0; fila < filas; fila++) {


            for (int linea = 0; linea < hex.length; linea++) {




                // Desplazamiento para filas pares
                if (fila % 2 == 0) {
                    System.out.print("   ");
                    fullMap+="   ";
                }

                for (int col = 0; col < columnas; col++) {

                    //altura del hexágono
                    if(fila<filas/2){
                        altura=tablero[filas/2-fila-1][columnas-col-1];
                    }else{
                        altura=tablero[fila-filas/2][col];
                    }
                    char pers='_';
                    for(UnidadDTO u : unidades){
                        if(u.x()==col && filas-1-u.y()==fila){
                            pers= Integer.toString(u.code()%10).charAt(0);
                        }
                    }
                    hex = new String[]{
                            "  ___ ",
                            " / " + altura + " \\",
                            " \\_"+pers+"_/"
                    };

                    System.out.print(hex[linea] + " ");
                    fullMap+=hex[linea] + " ";
                }

                System.out.println();
                fullMap+="\n";
            }
        }

        return fullMap;
    }
}
