package com.example.ep_dannagomezbaldiviezo_unidad4_20_11_2025;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class EmpresaAdapter extends ArrayAdapter<Empresa> {

    TextView nombre, id, telefono, domicilio, observaciones, contacto, abreviatura;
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

        nombre = convertView.findViewById(R.id.nombre);
        id = convertView.findViewById(R.id.id);
        telefono = convertView.findViewById(R.id.telefono);
        domicilio = convertView.findViewById(R.id.domicilio);
        observaciones = convertView.findViewById(R.id.observaciones);
        contacto = convertView.findViewById(R.id.contacto);
        abreviatura = convertView.findViewById(R.id.abreviatura);

        nombre.setText(e.getNombre());
        id.setText("Id: " + e.getIdEmpresa());
        telefono.setText("Telefono: " + e.getTelefono());
        domicilio.setText("Domicilio: " + e.getDomicilio());
        observaciones.setText("Observaciones: " + e.getObservaciones());
        contacto.setText("Contacto: " + e.getContacto());
        abreviatura.setText("Abreviatura: " + e.getAbreviatura());


        return convertView;
    }
}
