package com.example.lostfoundapp.ui;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.ArrayAdapter;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lostfoundapp.data.DatabaseHelper;
import com.example.lostfoundapp.data.LostFoundItem;
import com.example.lostfoundapp.databinding.ActivityCreateAdvertBinding;
import com.google.android.material.snackbar.Snackbar;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class CreateAdvertActivity extends AppCompatActivity {

    private ActivityCreateAdvertBinding binding;
    private DatabaseHelper databaseHelper;
    private Uri selectedImageUri;
    private final Calendar selectedDate = Calendar.getInstance();

    private final ActivityResultLauncher<Intent> imagePickerLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null && result.getData().getData() != null) {
                    selectedImageUri = result.getData().getData();
                    getContentResolver().takePersistableUriPermission(
                            selectedImageUri,
                            Intent.FLAG_GRANT_READ_URI_PERMISSION
                    );
                    binding.imagePreview.setImageURI(selectedImageUri);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCreateAdvertBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        databaseHelper = new DatabaseHelper(this);

        ArrayAdapter<CharSequence> categoryAdapter = ArrayAdapter.createFromResource(
                this,
                com.example.lostfoundapp.R.array.categories,
                android.R.layout.simple_spinner_item
        );
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerCategory.setAdapter(categoryAdapter);

        binding.buttonSelectDate.setOnClickListener(v -> showDatePicker());
        binding.buttonUploadImage.setOnClickListener(v -> openImagePicker());
        binding.buttonSave.setOnClickListener(v -> saveAdvert());
        binding.buttonBackHome.setOnClickListener(v -> finish());
    }

    private void showDatePicker() {
        new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            selectedDate.set(Calendar.YEAR, year);
            selectedDate.set(Calendar.MONTH, month);
            selectedDate.set(Calendar.DAY_OF_MONTH, dayOfMonth);
            SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
            binding.editDate.setText(formatter.format(selectedDate.getTime()));
        }, selectedDate.get(Calendar.YEAR), selectedDate.get(Calendar.MONTH), selectedDate.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void openImagePicker() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("image/*");
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);
        imagePickerLauncher.launch(intent);
    }

    private void saveAdvert() {
        String postType = binding.radioLost.isChecked() ? "Lost" : "Found";
        String name = binding.editName.getText().toString().trim();
        String phone = binding.editPhone.getText().toString().trim();
        String description = binding.editDescription.getText().toString().trim();
        String dateText = binding.editDate.getText().toString().trim();
        String location = binding.editLocation.getText().toString().trim();
        String category = binding.spinnerCategory.getSelectedItem().toString();

        if (name.isEmpty() || phone.isEmpty() || description.isEmpty() || dateText.isEmpty() || location.isEmpty()) {
            Snackbar.make(binding.getRoot(), "Please fill in all fields", Snackbar.LENGTH_SHORT).show();
            return;
        }

        if (selectedImageUri == null) {
            Snackbar.make(binding.getRoot(), "Please upload an image", Snackbar.LENGTH_SHORT).show();
            return;
        }

        String timestamp = new SimpleDateFormat("dd/MM/yyyy hh:mm a", Locale.getDefault())
                .format(Calendar.getInstance().getTime());

        LostFoundItem item = new LostFoundItem(
                postType,
                name,
                phone,
                description,
                dateText,
                location,
                category,
                selectedImageUri.toString(),
                timestamp
        );

        long result = databaseHelper.insertItem(item);
        if (result != -1) {
            Snackbar.make(binding.getRoot(), "Advert saved", Snackbar.LENGTH_SHORT).show();
            clearForm();
        } else {
            Snackbar.make(binding.getRoot(), "Failed to save advert", Snackbar.LENGTH_SHORT).show();
        }
    }

    private void clearForm() {
        binding.radioLost.setChecked(true);
        binding.editName.setText("");
        binding.editPhone.setText("");
        binding.editDescription.setText("");
        binding.editDate.setText("");
        binding.editLocation.setText("");
        binding.spinnerCategory.setSelection(0);
        binding.imagePreview.setImageResource(com.example.lostfoundapp.R.drawable.ic_image_placeholder);
        selectedImageUri = null;
    }
}
