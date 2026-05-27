package com.example.appress;

import android.os.Bundle;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class actsupabase extends AppCompatActivity {

    EditText txtLista;

    String apiKey =
            "API_KEY";

    String supabaseUrl =
            "https://rnnwomxekgkiukayuzrt.supabase.co";

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_actsupabase);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (v, insets) -> {

                    Insets systemBars =
                            insets.getInsets(
                                    WindowInsetsCompat.Type.systemBars()
                            );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                });

        txtLista = findViewById(R.id.edtextsup);

        RequestQueue queue =
                Volley.newRequestQueue(this);

        String url =
                supabaseUrl +
                        "/rest/v1/alumnos?select=*";

        JsonArrayRequest request =
                new JsonArrayRequest(

                        Request.Method.GET,
                        url,
                        null,

                        response -> {

                            try {

                                StringBuilder texto =
                                        new StringBuilder();

                                for (int i = 0;
                                     i < response.length();
                                     i++) {

                                    JSONObject alumno =
                                            response.getJSONObject(i);

                                    String cedula =
                                            alumno.optString(
                                                    "cedula",
                                                    ""
                                            );

                                    String nombres =
                                            alumno.optString(
                                                    "apellidosNombres",
                                                    ""
                                            );

                                    String correo =
                                            alumno.optString(
                                                    "correoinstitucional",
                                                    ""
                                            );

                                    String correoMicrosoft =
                                            alumno.optString(
                                                    "correoinstitucionalMicrosoft",
                                                    ""
                                            );

                                    texto.append("REGISTRO ")
                                            .append(i + 1)
                                            .append("\n\n");

                                    texto.append("Cedula: ")
                                            .append(cedula)
                                            .append("\n");

                                    texto.append("Nombre: ")
                                            .append(nombres)
                                            .append("\n");

                                    texto.append("Correo: ")
                                            .append(correo)
                                            .append("\n");

                                    texto.append("Correo Microsoft: ")
                                            .append(correoMicrosoft)
                                            .append("\n");

                                    texto.append(
                                            "\n----------------------\n\n"
                                    );
                                }

                                txtLista.setText(
                                        texto.toString()
                                );

                            } catch (Exception e) {

                                txtLista.setText(
                                        "Error procesando datos:\n"
                                                + e.getMessage()
                                );
                            }
                        },

                        error -> {

                            String mensaje =
                                    "ERROR API\n";

                            if (error.networkResponse != null) {

                                mensaje +=
                                        "Codigo: "
                                                + error.networkResponse.statusCode;

                            } else {

                                mensaje += error.toString();
                            }

                            txtLista.setText(mensaje);
                        }

                ) {

                    @Override
                    public Map<String, String> getHeaders() {

                        Map<String, String> headers =
                                new HashMap<>();

                        headers.put(
                                "apikey",
                                apiKey
                        );

                        headers.put(
                                "Authorization",
                                "Bearer " + apiKey
                        );

                        headers.put(
                                "Content-Type",
                                "application/json"
                        );

                        headers.put(
                                "Accept",
                                "application/json"
                        );

                        return headers;
                    }
                };

        queue.add(request);
    }
}