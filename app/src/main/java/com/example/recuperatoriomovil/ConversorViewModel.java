package com.example.recuperatoriomovil;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.text.DecimalFormat;

public class ConversorViewModel extends ViewModel {

    //  Tasa
    private static final double TASA_DOLAR_A_EURO = 0.93;
    private static final double TASA_EURO_A_DOLAR = 1.075;

    // Formateador: asegura que el resultado siempre tiene dos decimales
    private final DecimalFormat df = new DecimalFormat("0.00");

    // LiveData para el resultado final que la Activity va a observar
    private final MutableLiveData<String> resultadoConversion = new MutableLiveData<>("0.00 Moneda");

    // LiveData que controla el modo de conversión (TRUE = Dólares a Euros)
    private final MutableLiveData<Boolean> esDolaresAEuros = new MutableLiveData<>(true);


    private String valorEntrada = "";

    // Constructor
    public ConversorViewModel() {
        esDolaresAEuros.setValue(true);
    }

    // ------------------------------------------------------------------

    /* Elije el modo de conversion dolar a euro o euro a dolar  */
    public void setModoConversion(boolean dolaresAEuros) {
        if (esDolaresAEuros.getValue() == null || esDolaresAEuros.getValue() != dolaresAEuros) {
            esDolaresAEuros.setValue(dolaresAEuros);

            resultadoConversion.setValue("0.00 Moneda");
            valorEntrada = "";
        }
    }


    public void setValorEntrada(String valor) {
        this.valorEntrada = valor;
    }

    /*Calcula el cambio y notifica
     */
    public void convertir() {
        if (valorEntrada.isEmpty()) {
            resultadoConversion.setValue("¡Ingrese un monto!");
            return;
        }

        try {
            double cantidad = Double.parseDouble(valorEntrada);
            double resultado;
            String monedaResultado;

            if (Boolean.TRUE.equals(esDolaresAEuros.getValue())) {
                // Conversión: Dólar a Euro
                resultado = cantidad * TASA_DOLAR_A_EURO;
                monedaResultado = " EUR";
            } else {
                // Conversión: Euro a Dólar
                resultado = cantidad * TASA_EURO_A_DOLAR;
                monedaResultado = " USD";
            }

            // Usar el DecimalFormat para un resultado limpio
            resultadoConversion.setValue(df.format(resultado) + monedaResultado);

        } catch (NumberFormatException e) {
            resultadoConversion.setValue("Error: Valor numérico inválido.");
        }
    }

    public LiveData<String> getResultadoConversion() {
        return resultadoConversion;
    }

    public LiveData<Boolean> getEsDolaresAEuros() {
        return esDolaresAEuros;
    }
}