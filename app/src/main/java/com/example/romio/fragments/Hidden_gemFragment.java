package com.example.romio.fragments;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.example.romio.R;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import java.util.HashMap;
import java.util.UUID;

public class Hidden_gemFragment extends Fragment {

    private EditText etSpotName, etLocation, etDescription, etCategory;
    private ImageView imagePreview;
    private Uri selectedImageUri;

    private FirebaseStorage storage;
    private StorageReference storageRef;
    private DatabaseReference databaseRef;

    private static final int IMAGE_PICK_CODE = 1001;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_hidden_gem, container, false);

        etSpotName = view.findViewById(R.id.et_spot_name);
        etLocation = view.findViewById(R.id.et_location);
        etDescription = view.findViewById(R.id.et_description);
        etCategory = view.findViewById(R.id.et_category);
        imagePreview = view.findViewById(R.id.image_preview);
        Button btnSelectImage = view.findViewById(R.id.btn_select_image);
        Button btnSubmit = view.findViewById(R.id.btn_submit);

        storage = FirebaseStorage.getInstance();
        storageRef = storage.getReference("hidden_gem_images");
        databaseRef = FirebaseDatabase.getInstance().getReference("hidden_gems");

        btnSelectImage.setOnClickListener(v -> openImagePicker());

        btnSubmit.setOnClickListener(v -> {
            if (selectedImageUri != null) {
                uploadHiddenGem();
            } else {
                Toast.makeText(getContext(), "Please select an image.", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }

    private void openImagePicker() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        if (intent.resolveActivity(requireActivity().getPackageManager()) != null) {
            startActivityForResult(intent, IMAGE_PICK_CODE);
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == IMAGE_PICK_CODE && resultCode == Activity.RESULT_OK && data != null && data.getData() != null) {
            selectedImageUri = data.getData();
            imagePreview.setImageURI(selectedImageUri);
        }
    }

    private void uploadHiddenGem() {
        String spotName = etSpotName.getText().toString().trim();
        String location = etLocation.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String category = etCategory.getText().toString().trim();

        if (spotName.isEmpty() || location.isEmpty() || description.isEmpty()) {
            Toast.makeText(getContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        String imageName = UUID.randomUUID().toString() + ".jpg";
        storageRef.child(imageName).putFile(selectedImageUri).addOnSuccessListener(taskSnapshot -> {
            taskSnapshot.getStorage().getDownloadUrl().addOnSuccessListener(uri -> {
                String imageUrl = uri.toString();
                String id = databaseRef.push().getKey();

                HashMap<String, Object> hiddenGem = new HashMap<>();
                hiddenGem.put("id", id);
                hiddenGem.put("spotName", spotName);
                hiddenGem.put("location", location);
                hiddenGem.put("description", description);
                hiddenGem.put("category", category);
                hiddenGem.put("imageUrl", imageUrl);

                databaseRef.child(id).setValue(hiddenGem).addOnSuccessListener(unused -> {
                    Toast.makeText(getContext(), "Hidden Gem submitted!", Toast.LENGTH_SHORT).show();
                    clearFields();
                });
            });
        }).addOnFailureListener(e -> Toast.makeText(getContext(), "Upload Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    private void clearFields() {
        etSpotName.setText("");
        etLocation.setText("");
        etDescription.setText("");
        etCategory.setText("");
        imagePreview.setImageDrawable(null);
        selectedImageUri = null;
    }
}
