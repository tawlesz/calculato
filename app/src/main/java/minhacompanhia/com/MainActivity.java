package minhacompanhia.com;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    // declara as variáveis com os tipos:
    // EditText e Button (classes usada para tratar campo de texto e botão respectivamente)
    EditText numero1EditText, numero2EditText;
    TextView resultadoTextView;
    Button adicaoButton, subtracaoButton, multiplicacaoButton, divisaoButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // dentro do oncreate, chama o metodo para vincular os componentes e criar os listeners
        vincularComponents();
        criarListeners();
    }

    // Metodo para vincular os componentes
    // Aqui dentro atribuimos à nossa variável o id dos elementos do layout
    private void vincularComponents() {
        numero1EditText = findViewById(R.id.numero1EditText);
        numero2EditText = findViewById(R.id.numero2EditText);
        adicaoButton = findViewById(R.id.adicaoButton);
        subtracaoButton = findViewById(R.id.subtracaoButton);
        multiplicacaoButton = findViewById(R.id.multiplicacaoButton);
        divisaoButton = findViewById(R.id.divisaoButton);

        resultadoTextView = findViewById(R.id.resultadoTextView);
    }

    // Metodo para criar os nossos event listeners, para executar ações
    private void criarListeners() {

        adicaoButton.setOnClickListener(evt -> adicionar());

        subtracaoButton.setOnClickListener(evt -> subtrair());

        multiplicacaoButton.setOnClickListener(evt -> multiplicar());

        divisaoButton.setOnClickListener(evt -> dividir());

    }

    private void adicionar() {

        String numero1String = numero1EditText.getText().toString();
        String numero2String = numero2EditText.getText().toString();

        if(numero1String.isEmpty() || numero2String.isEmpty()) {
            Toast.makeText(this, "Digite dois números", Toast.LENGTH_LONG).show();
            return;
        }

        double numero1 = Double.parseDouble(numero1String);
        double numero2 = Double.parseDouble(numero2String);

        double resultado = numero1 + numero2;
        resultadoTextView.setText(String.valueOf(resultado));

    }

    private void subtrair(){

        String numero1String = numero1EditText.getText().toString();
        String numero2String = numero2EditText.getText().toString();

        if(numero1String.isEmpty() || numero2String.isEmpty()) {
            Toast.makeText(this, "Digite dois números", Toast.LENGTH_LONG).show();
            return;
        }

        double numero1 = Double.parseDouble(numero1String);
        double numero2 = Double.parseDouble(numero2String);

        double resultado = numero1 - numero2;
        resultadoTextView.setText(String.valueOf(resultado));

    }

    private void multiplicar(){

        String numero1String = numero1EditText.getText().toString();
        String numero2String = numero2EditText.getText().toString();

        if(numero1String.isEmpty() || numero2String.isEmpty()) {
            Toast.makeText(this, "Digite dois números", Toast.LENGTH_LONG).show();
            return;
        }

        double numero1 = Double.parseDouble(numero1String);
        double numero2 = Double.parseDouble(numero2String);

        double resultado = numero1 * numero2;
        resultadoTextView.setText(String.valueOf(resultado));

    }

    private void dividir() {

        String numero1String = numero1EditText.getText().toString();
        String numero2String = numero2EditText.getText().toString();

        if(numero1String.isEmpty() || numero2String.isEmpty()) {
            Toast.makeText(this, "Digite dois números", Toast.LENGTH_LONG).show();
            return;
        }

        double numero1 = Double.parseDouble(numero1String);
        double numero2 = Double.parseDouble(numero2String);

        if (numero1 == 0 || numero2 == 0) {
            Toast.makeText(this, "A divisão não pode ser realizada por 0", Toast.LENGTH_LONG).show();
            return;
        }

        double resultado = numero1 / numero2;
        resultadoTextView.setText(String.valueOf(resultado));

    }

}