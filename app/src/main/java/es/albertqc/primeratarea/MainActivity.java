package es.albertqc.primeratarea;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;

import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{

    Button miboton;
    TextView resultado;
    EditText numero;

    // instancia de la clase Buscaprimo
    BuscaPrimo buscaprimo = new BuscaPrimo();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // configurar Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // asociar elementos de la interfaz
        numero = findViewById(R.id.editTextNumber);
        resultado = findViewById(R.id.TVResultado);
        miboton = findViewById(R.id.miBoton);
        miboton.setOnClickListener(this);

    }


    public void onClick(View v) {
        // obtenemos el valor de la posición ingresada por el usuario
        String input = numero.getText().toString();

        // se valida que no esté vacío
        if (input.isEmpty()) {
            resultado.setText("debe ingresar un número para realizar el cálculo");
            return;
        }

        // si el número ingresado es válido
        if (!buscaprimo.esNumeroValido(input)) {
            resultado.setText("Por favor, introduce un número válido (del 1 al 999999)");
            return;
        }

            int posicion = Integer.parseInt(input);
            // obtenemos el número primo desde la clase Buscaprimod
            long primo = buscaprimo.obtenerPrimo(posicion);
            // se muestra el resultado
            resultado.setText("El primo número " + posicion + " es el " + primo);

    }
}