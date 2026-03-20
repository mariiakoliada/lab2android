package com.example.lab1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.fragment.app.Fragment;

public class InputFragment extends Fragment {

    private EditText editQuestion;
    private RadioGroup groupDifficulty, groupType;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_input, container, false);

        editQuestion = view.findViewById(R.id.editQuestion);
        groupDifficulty = view.findViewById(R.id.groupDifficulty);
        groupType = view.findViewById(R.id.groupType);
        Button btnOk = view.findViewById(R.id.btnOk);

        btnOk.setOnClickListener(v -> {
            String question = editQuestion.getText().toString();
            int diffId = groupDifficulty.getCheckedRadioButtonId();
            int typeId = groupType.getCheckedRadioButtonId();

            if (question.trim().isEmpty() || diffId == -1 || typeId == -1) {
                Toast.makeText(getContext(),
                        "Завершіть введення всіх даних",
                        Toast.LENGTH_LONG).show();
            } else {
                RadioButton rbDiff = view.findViewById(diffId);
                RadioButton rbType = view.findViewById(typeId);

                String result = "Питання: " + question +
                        "\nСкладність: " + rbDiff.getText() +
                        "\nТип: " + rbType.getText();

                ResultFragment resultFragment = new ResultFragment();
                Bundle bundle = new Bundle();
                bundle.putString("result", result);
                resultFragment.setArguments(bundle);

                requireActivity().getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragmentContainer, resultFragment)
                        .addToBackStack(null)
                        .commit();
            }
        });

        return view;
    }

    public void clearForm() {
        editQuestion.setText("");
        groupDifficulty.clearCheck();
        groupType.clearCheck();
    }
}