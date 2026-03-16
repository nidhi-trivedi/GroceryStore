package com.example.niket.grocerystore.HelperClass;

import android.Manifest;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.appcompat.app.AlertDialog;
import android.util.Log;
import android.widget.ImageView;
import android.widget.Toast;

import com.soundcloud.android.crop.Crop;

import java.io.File;
import java.io.IOException;

import static android.app.Activity.RESULT_OK;

public class SelectImageHelper {
    private Uri mImageCaptureUri, URI_FOR_SELECTED_IMAGE = null;
    private static final int REQUEST_PERMISSION_REQ_CODE = 34;
    private final int CAMERA_CODE = 101;
    private boolean isImageSelected = false;
    private ImageView imageView;
    private Activity context;

    public SelectImageHelper(Activity context, ImageView imageView) {
        this.context = context;
        this.imageView = imageView;
    }

    public void selectImageOption() {
        final CharSequence[] items = {"Capture Photo", "Choose from Gallery", "Cancel"};
        if (checkPermission(context)) {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle("Add Photo!");
            builder.setItems(items, new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int item) {
                    if (items[item].equals("Capture Photo")) {
                        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                        File f = new File(context.getExternalCacheDir(), "temp_capture.jpg");
                        try {
                            if (f.exists()) {
                                f.delete();
                            }
                            f.createNewFile();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        
                        mImageCaptureUri = FileProvider.getUriForFile(context, 
                                context.getPackageName() + ".fileprovider", f);
                        
                        intent.putExtra(MediaStore.EXTRA_OUTPUT, mImageCaptureUri);
                        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                        context.startActivityForResult(intent, CAMERA_CODE);
                    } else if (items[item].equals("Choose from Gallery")) {
                        Crop.pickImage(context);
                    } else if (items[item].equals("Cancel")) {
                        dialog.dismiss();
                    }
                }
            });
            builder.show();
        }
    }

    private void beginCrop(Uri source) {
        Uri destination = Uri.fromFile(new File(context.getCacheDir(), "cropped_" + System.currentTimeMillis()));
        Crop.of(source, destination).withAspect(1, 1).withMaxSize(500, 500).asSquare().start(context);
    }

    private void handleCrop(int resultCode, Intent result) {
        if (resultCode == RESULT_OK) {
            URI_FOR_SELECTED_IMAGE = Crop.getOutput(result);
            imageView.setImageURI(URI_FOR_SELECTED_IMAGE);
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(context.getContentResolver(), URI_FOR_SELECTED_IMAGE);
                imageView.setImageBitmap(bitmap);
            } catch (IOException e) {
                e.printStackTrace();
            }
            isImageSelected = true;
        } else if (resultCode == Crop.RESULT_ERROR) {
            Toast.makeText(context, "Crop Error: " + Crop.getError(result).getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private static boolean checkPermission(Activity context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(context, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED ||
                ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(context, new String[]{Manifest.permission.READ_MEDIA_IMAGES, Manifest.permission.CAMERA}, REQUEST_PERMISSION_REQ_CODE);
                return false;
            }
        } else {
            if (ContextCompat.checkSelfPermission(context, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED ||
                ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(context, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.CAMERA}, REQUEST_PERMISSION_REQ_CODE);
                return false;
            }
        }
        return true;
    }

    public void handleResult(int requestCode, int resultCode, Intent result) {
        if (requestCode == Crop.REQUEST_PICK && resultCode == RESULT_OK) {
            beginCrop(result.getData());
        } else if (requestCode == Crop.REQUEST_CROP) {
            handleCrop(resultCode, result);
        } else if (requestCode == CAMERA_CODE && resultCode == Activity.RESULT_OK) {
            beginCrop(mImageCaptureUri);
        }
    }

    public void handleGrantedPermisson(int requestCode, int[] grantResults) {
        if (requestCode == REQUEST_PERMISSION_REQ_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(context, "Permission granted.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(context, "Permission denied. Cannot select image.", Toast.LENGTH_SHORT).show();
            }
        }
    }

    public Uri getURI_FOR_SELECTED_IMAGE() {
        return URI_FOR_SELECTED_IMAGE;
    }

    public boolean isImageSelected() {
        return isImageSelected;
    }
}
