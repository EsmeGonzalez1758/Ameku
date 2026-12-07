package com.example.ameku.data;
import com.example.ameku.R;
import java.util.*;

public class BancoMemorama {

    public static List<Integer> obtenerParesParaMemorama(String subtemaId) {
        List<Integer> pares = new ArrayList<>();

        switch (subtemaId) {
            case "subtema2_1_4":
                pares.add(R.drawable.imageuno2_1_4);
                pares.add(R.drawable.imagedos2_1_4);
                pares.add(R.drawable.imagetres2_1_4);
                pares.add(R.drawable.imagecuatro2_1_4);
                break;

            case "subtema5_3":
                pares.add(R.drawable.imageuno5_3);
                pares.add(R.drawable.imagedos5_3);
                pares.add(R.drawable.imagetres5_3);
                pares.add(R.drawable.imagecuatro5_3);
                break;

            case "subtema6_4":
                pares.add(R.drawable.imageuno6_4);
                pares.add(R.drawable.imagedos6_4);
                pares.add(R.drawable.imagetres6_4);
                pares.add(R.drawable.imagecuatro6_4);
                break;

            default:
                break;
        }

        return pares;
    }


    public static List<Integer> generarCartasParaJuego(String subtemaId) {

        List<Integer> pares = obtenerParesParaMemorama(subtemaId);
        List<Integer> cartas = new ArrayList<>();


        for (Integer id : pares) {
            cartas.add(id);
            cartas.add(id);
        }


        Collections.shuffle(cartas);

        return cartas;
    }
}
