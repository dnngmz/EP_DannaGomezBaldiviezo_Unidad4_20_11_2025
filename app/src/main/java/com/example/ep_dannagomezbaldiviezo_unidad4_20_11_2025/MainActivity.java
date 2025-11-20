package com.example.ep_dannagomezbaldiviezo_unidad4_20_11_2025;

import android.os.Bundle;
import android.os.StrictMode;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText etNombre, etId, etTelefono, etDomicilio, etObservaciones, etContacto, etAbreviatura;
    Button btnGuardarEmpresa;
    ListView lvEmpresas;
    String apiUrl = "http://apijobs.somee.com/api/Empresas";
    DBHelper db;
    ArrayList<Empresa> listaEmpresas = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());

        lvEmpresas = findViewById(R.id.listaEmpresas);

        cargarEmpresas();

        etNombre = findViewById(R.id.nombre);
        etId = findViewById(R.id.id);
        etTelefono = findViewById(R.id.telefono);
        etDomicilio = findViewById(R.id.domicilio);
        etObservaciones = findViewById(R.id.observaciones);
        etContacto = findViewById(R.id.contacto);
        etAbreviatura = findViewById(R.id.abreviatura);
        btnGuardarEmpresa = findViewById(R.id.btnGuardarEmpresa);

        btnGuardarEmpresa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                agregarEmpresa();
            }
        });
    }

    private void cargarEmpresas() {
        try {
            URL url = new URL(apiUrl);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder respuesta = new StringBuilder();
            String linea;

            while ((linea = reader.readLine()) != null) {
                respuesta.append(linea);
            }

            JSONArray array = new JSONArray(respuesta.toString());

            for (int i = 0; i <array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                Empresa e = new Empresa();

                e.setIdEmpresa(obj.optInt("idEmpresa", 0));
                e.setNombre(obj.optString("Nombre", "Sin nombre"));
                e.setTelefono(obj.optString("Telefonos", "Sin telefono"));
                e.setDomicilio(obj.optString("Domicilio", "Sin domicilio"));
                e.setObservaciones(obj.optString("Observaciones", "Sin observaciones"));
                e.setContacto(obj.optString("Contacto", "Sin contacto"));
                e.setAbreviatura(obj.optString("Abreviatura", "Sin abreviatura"));

                listaEmpresas.add(e);
                //db.insertarEmpresa(e);
            }
            EmpresaAdapter adapter = new EmpresaAdapter(this, listaEmpresas);
            lvEmpresas.setAdapter(adapter);
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }

    private void agregarEmpresa() {
        try {
            URL url = new URL(apiUrl);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("POST");
            con.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            con.setDoOutput(true);

            JSONObject nuevo = new JSONObject();
            int id = Integer.valueOf(etId.getText().toString());
            nuevo.put("idEmpresa", id);
            nuevo.put("Nombre", etNombre.getText().toString());
            nuevo.put("Telefonos", etTelefono.getText().toString());
            nuevo.put("Domicilio", etDomicilio.getText().toString());
            nuevo.put("Observaciones", etObservaciones.getText().toString());
            nuevo.put("Contacto", etContacto.getText().toString());
            nuevo.put("Abreviatura", etAbreviatura.getText().toString());


            con.getOutputStream().write(nuevo.toString().getBytes());

            int respuesta = con.getResponseCode();
            if (respuesta == HttpURLConnection.HTTP_OK || respuesta == HttpURLConnection.HTTP_CREATED) {
                Toast.makeText(this, "Empresa agregada", Toast.LENGTH_SHORT).show();

                etId.setText("");
                etNombre.setText("");
                etTelefono.setText("");
                etDomicilio.setText("");
                etObservaciones.setText("");
                etContacto.setText("");
                etAbreviatura.setText("");

                listaEmpresas.clear();
                cargarEmpresas();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }
}