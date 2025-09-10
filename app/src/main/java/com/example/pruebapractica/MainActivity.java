package com.example.pruebapractica;

import static java.lang.Thread.sleep;

import android.net.wifi.WifiEnterpriseConfig;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.annotation.UiThread;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private Button btnPensar;
    private ImageView imgPensamiento, imgPersona, carro_rosa, carro_verde;
    private ProgressBar progressPensando;
    private Handler handler = new Handler(Looper.getMainLooper());
    private boolean estado = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnPensar = findViewById(R.id.btnPensar);
        imgPensamiento = findViewById(R.id.imgPensamiento);
        imgPersona = findViewById(R.id.imgPersona);
//        carro_rosa = findViewById(R.drawable.carro_rosa);
//        carro_rosa = findViewById(R.drawable.carro_verde);
        progressPensando = findViewById(R.id.progressPensando);

        btnPensar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (estado) return; // si ya está pensando, no hace nada
                estado = true;

                imgPensamiento.setImageResource(R.drawable.car_placeholder);
                imgPensamiento.setVisibility(View.VISIBLE);
                progressPensando.setVisibility(View.VISIBLE);

                //Crea el hilo y el runnable
                Thread thread = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        for(int i = 5; i > 0; i--)
                        {
                            int[] carros = {R.drawable.carro_verde, R.drawable.carro_rosa};
                            int carroElegido = carros[new Random().nextInt(carros.length)];
                            imgPensamiento.setImageResource(carroElegido);
                            try {
                                sleep(1000);
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    }
                });
                    thread.start();
                {



                };
                            //Incluye un tiempo de pensamiento de 5 seg.
                            //Array de vehiculo pensados
                            //int[] carros = {R.drawable.carro_verde, R.drawable.carro_rosa};
                            //int carroElegido = carros[new Random().nextInt(carros.length)];

                            // Actualizar la UI en el hilo principal del usuario
                            //progressPensando.setVisibility(View.GONE); // ocultar progress
                            // Completa el codigo para mostrar carro elegido
                            //imgPensamiento.setImageResource();
                            //Aplica la restriccion para que no piense mas de una vez

                //Inicia el hilo
            }
        });
    }
}