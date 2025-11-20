package com.example.ep_saidbacotichrenjel_unidad4_20_11_2025;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class EmpresaAdapter extends ArrayAdapter<Empresa> {

    TextView txtIdEmpresa, txtNombre, txtTelefono, txtDomicillio, txtContacto, txtObservaciones, txtAbrev;
    public EmpresaAdapter(Context context, List<Empresa> empresas) {
        super(context, 0, empresas);
    }

    @Override
    public View getView (int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_empresa, parent, false);
        }

        Empresa e = getItem(position);

        txtIdEmpresa = convertView.findViewById(R.id.txtIdEmpresa);
        txtNombre = convertView.findViewById(R.id.txtNombre);
        txtTelefono = convertView.findViewById(R.id.txtTelefono);
        txtDomicillio = convertView.findViewById(R.id.txtDomicillio);
        txtContacto = convertView.findViewById(R.id.txtContacto);
        txtObservaciones = convertView.findViewById(R.id.txtObservaciones);
        txtAbrev = convertView.findViewById(R.id.txtAbrev);


        txtNombre.setText(e.getNombre());
        txtIdEmpresa.setText((e.getIdEmpresa()));
        txtTelefono.setText((e.getTelefono()));
        txtDomicillio.setText((e.getDomicillio()));
        txtContacto.setText((e.getContacto()));
        txtObservaciones.setText((e.getObservaciones()));
        txtAbrev.setText((e.getAbreviatura()));


        return convertView;
    }
}
