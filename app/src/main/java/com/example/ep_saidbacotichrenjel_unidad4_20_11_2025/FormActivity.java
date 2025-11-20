package com.example.ep_saidbacotichrenjel_unidad4_20_11_2025;

import android.os.Bundle;
import android.os.StrictMode;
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

public class FormActivity extends AppCompatActivity {

    EditText edtIdEmpresa, edtNombre, edtTelefono, edtDomicillio, edtContacto, edtObservaciones, edtAbreviatura;
    Button btnGuardarEmpresa;
    ListView lvEmpresas;
    String apiURI = "http://apijobs.somee.com/api/Empresas";
    ArrayList<Empresa> listaEmpresas = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form);

        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());

        lvEmpresas = findViewById(R.id.listaEmpresas);

        cargarEmpresas();

        edtIdEmpresa = findViewById(R.id.edtIdEmpresa);
        edtNombre = findViewById(R.id.edtNombre);
        edtTelefono = findViewById(R.id.edtTelefono);
        edtDomicillio = findViewById(R.id.edtDomicillio);
        edtContacto = findViewById(R.id.edtContacto);
        edtObservaciones = findViewById(R.id.edtObservaciones);
        edtAbreviatura = findViewById(R.id.edtAbreviatura);

        btnGuardarEmpresa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                agregarEmpresa();
            }
        });
    }

    private void agregarEmpresa() {
        try{
            URL url = new URL(apiURI);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("POST");
            con.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            con.setDoOutput(true);

            JSONObject nuevo = new JSONObject();
            nuevo.put("IdEmpresa", 1);
            nuevo.put("Nombre", edtNombre.getText().toString());
            nuevo.put("Telefonos", edtTelefono.getText().toString());
            nuevo.put("Domicillio", edtDomicillio.getText().toString());
            nuevo.put("Contacto", edtContacto.getText().toString());
            nuevo.put("Observaciones", edtObservaciones.getText().toString());
            nuevo.put("Abreviatura", edtAbreviatura.getText().toString());

            con.getOutputStream().write(nuevo.toString().getBytes());

            int respuesta = con.getResponseCode();
            if (respuesta == HttpURLConnection.HTTP_OK || respuesta == HttpURLConnection.HTTP_CREATED) {
                Toast.makeText(this, "Empresa agregado", Toast.LENGTH_SHORT).show();

                edtIdEmpresa.setText("");
                edtNombre.setText("");
                edtTelefono.setText("");
                edtDomicillio.setText("");
                edtContacto.setText("");
                edtObservaciones.setText("");
                edtAbreviatura.setText("");

                //listaProductos.clear();
                cargarEmpresas();
            }

        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }

    private void cargarEmpresas() {
        try{
            URL url = new URL(apiURI);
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

                e.setIdEmpresa(obj.optInt("IdEmpresa", 0));
                e.setNombre(obj.optString("Nombre", "Sin nombre"));
                e.setTelefono(obj.optString("Telfonos", "Sin telefonos"));
                e.setDomicillio(obj.optString("Domicillio", "Sin domicillios"));
                e.setContacto(obj.optString("Observaciones", "Sin contactos"));
                e.setObservaciones(obj.optString("Contacto", "Sin observaciones"));
                e.setAbreviatura(obj.optString("Abreviatura", "Sin abreviatura"));

                listaEmpresas.add(e);
            }
            EmpresaAdapter adapter = new EmpresaAdapter(this, listaEmpresas);
            lvEmpresas.setAdapter(adapter);

        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }

}