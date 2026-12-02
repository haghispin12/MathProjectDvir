package com.example.mathprojectdvir;

import static android.app.Activity.RESULT_OK;

import android.content.ClipData;
import android.content.ContentValues;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.fragment.app.Fragment;

import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.mathprojectdvir.DB.DBHelper;
import com.google.gson.Gson;

public class ProfileFragment extends Fragment {

    // this is not the image itself, but it is the thing which has the image in it.
    private Uri uri;
    // האזנה לסגירה של המסך של המצלמה
    private ActivityResultLauncher<Intent> startCamera = registerForActivityResult(
            // פרמטר ראשון. זה אומר שאנחנו רוצים לפתוח מסך חדש מסוים, ולקבל ממנו תשובה כאשר הוא נסגר.
            new ActivityResultContracts.StartActivityForResult(),
            // זה מחלקה אנונימית.
            new ActivityResultCallback<ActivityResult>() {
                // קורה כאשר מסך המצלימה נסגר
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result.getResultCode() == RESULT_OK) {
                        ivProfile.setImageURI(uri);   // show the photo
                    }
                }
            });
    private EditText etUserName;
    private TextView tvScore;
    private TextView tvRate;
    private Button btnAddPicture;
    private ImageView ivProfile;
    private Button btnAddUser;
    private User user;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // loading the XML of the fragment
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        initViews(view);
        initOnClicks();

        // getting the user object from the main activity.
        String userStr = getArguments().getString("myUser");
        // preparing JSON conversion for the user
        Gson gson = new Gson();
        // convert the user to JSON with the gson object
        user = gson.fromJson(userStr, User.class);

        tvScore.setText(String.valueOf(user.getScore()));
        tvRate.setText(String.valueOf(user.getRate()));
        etUserName.setText(user.getUsername());

        return view;

    }

    public void initViews(View view){

        etUserName = view.findViewById(R.id.etUserName);
        tvScore = view.findViewById(R.id.tvScore);
        tvRate = view.findViewById(R.id.tvRate);
        btnAddPicture = view.findViewById(R.id.btnAddPicture);
        ivProfile = view.findViewById(R.id.ivProfile);
        btnAddUser = view.findViewById(R.id.btnAddUser);

    }

    public void initOnClicks(){

        btnAddPicture.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startPicture();
            }
        });

        btnAddUser.setOnClickListener(new View.OnClickListener() {
            @Override
                public void onClick(View v) {
                    long id = dbAddUser(); // put a breakpoint here
                }
        });

    }

    private long dbAddUser() {
        DBHelper dbHelper = new DBHelper(getActivity());
        long result = dbHelper.insert(user, getActivity());
        return result;
    }

    private void startPicture() {
        // 1. a label for the new photo
        ContentValues values = new ContentValues();
        values.put(MediaStore.Images.Media.TITLE, "Profile Picture");
        values.put(MediaStore.Images.Media.DESCRIPTION, "From Camera");

        // 2. open an empty "mailbox" for the photo and get its address
        uri = requireContext().getContentResolver().insert(
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);

        // 3. implicit intent: an ACTION, not a class name
        Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, uri);
        cameraIntent.setClipData(ClipData.newRawUri("", uri));
        cameraIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_WRITE_URI_PERMISSION);

        // 4. start the camera with the launcher from step 2
        startCamera.launch(cameraIntent);
    }

}
