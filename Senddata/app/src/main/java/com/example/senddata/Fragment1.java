package com.example.senddata;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

public class Fragment1 extends Fragment {
    EditText edt1;
    Button btn1;
    private View view;
    public Fragment1() {
        // Required empty public constructor
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_1, container, false);
        edt1 = view.findViewById(R.id.edt1);
        btn1 = view.findViewById(R.id.btn1);
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ten = edt1.getText().toString().trim();
                FragmentManager fragmentManager = getActivity().getSupportFragmentManager();

                Fragment2 profileFragment = (Fragment2) fragmentManager.findFragmentById(R.id.frm2);
                profileFragment.edt2.setText(ten);
            }
        });
        return view;
    }
}