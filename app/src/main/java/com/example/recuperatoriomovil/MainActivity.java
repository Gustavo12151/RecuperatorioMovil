package com.example.recuperatoriomovil;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import android.os.Bundle;

import com.example.recuperatoriomovil.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private ConversorViewModel viewModel; // Nombre de clase original

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //Inicializar View Binding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        //Inicializar ViewModel
        viewModel = new ViewModelProvider(this).get(ConversorViewModel.class); // Nombre de clase original



        // Observador del Resultado
        viewModel.getResultadoConversion().observe(this, resultado -> {
            binding.textViewResultado.setText(resultado);
        });

        // Observador del Modo de Conversión (Habilita/Deshabilita EditText)
        viewModel.getEsDolaresAEuros().observe(this, esDolaresAEuros -> {
            // Habilita el EditText de la moneda que se va a ingresar.
            binding.editTextDolares.setEnabled(esDolaresAEuros);
            binding.editTextEuros.setEnabled(!esDolaresAEuros);

            // Limpiar la entrada al cambiar
            if (esDolaresAEuros) {
                binding.editTextEuros.setText("");
            } else {
                binding.editTextDolares.setText("");
            }
        });

        // --- Listeners de Interacción (Llamadas al ViewModel) ---


        binding.radioGroupConversion.setOnCheckedChangeListener((group, checkedId) -> {
            // Determina si el modo es Dólares a Euros
            boolean dolaresAEuros = checkedId == binding.radioDolaresAEuros.getId();
            viewModel.setModoConversion(dolaresAEuros);
        });

        // Listener del Botón Convertir
        binding.buttonConvertir.setOnClickListener(v -> {
            // 1. Obtener el valor
            String valor;
            if (Boolean.TRUE.equals(viewModel.getEsDolaresAEuros().getValue())) {
                valor = binding.editTextDolares.getText().toString();
            } else {
                valor = binding.editTextEuros.getText().toString();
            }

            // 2. Pasar el valor al ViewModel
            viewModel.setValorEntrada(valor);

            // 3. Pedir al ViewModel que ejecute la lógica de conversión.
            viewModel.convertir();
        });
    }
}