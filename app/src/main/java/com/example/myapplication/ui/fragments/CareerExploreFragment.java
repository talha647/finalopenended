package com.example.myapplication.ui.fragments;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.data.careers.Career;
import com.example.myapplication.data.careers.CareerRepository;
import com.example.myapplication.data.database.AppDatabase;
import com.example.myapplication.data.database.UserProfileEntity;
import com.example.myapplication.ui.activities.CareerDetailActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CareerExploreFragment extends Fragment {

    private TextInputEditText etSearch;
    private MaterialButton btnAll, btnTech, btnReal;
    private TextView tvCount;
    private RecyclerView recyclerView;
    private CareerAdapter adapter;
    private final List<Career> displayList = new ArrayList<>();
    private UserProfileEntity userProfile;
    private Boolean currentIsComputerFilter = null; // null = all, true = tech, false = real world

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_career_explore, container, false);

        etSearch = view.findViewById(R.id.et_career_search);
        btnAll = view.findViewById(R.id.btn_filter_all);
        btnTech = view.findViewById(R.id.btn_filter_tech);
        btnReal = view.findViewById(R.id.btn_filter_real);
        tvCount = view.findViewById(R.id.tv_career_count);
        recyclerView = view.findViewById(R.id.recycler_careers);

        try {
            userProfile = AppDatabase.getInstance(requireContext()).userDao().getProfile();
        } catch (Exception ignored) {}

        // Responsive Grid Layout Manager (1 column in portrait, 2 columns in landscape)
        int orientation = getResources().getConfiguration().orientation;
        int spanCount = (orientation == Configuration.ORIENTATION_LANDSCAPE) ? 2 : 1;
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), spanCount));

        adapter = new CareerAdapter(displayList, userProfile, career -> {
            Intent intent = new Intent(requireContext(), CareerDetailActivity.class);
            intent.putExtra("career", career);
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);

        loadCareers(null, currentIsComputerFilter);

        btnAll.setOnClickListener(v -> {
            currentIsComputerFilter = null;
            btnAll.setAlpha(1.0f);
            btnTech.setAlpha(0.6f);
            btnReal.setAlpha(0.6f);
            loadCareers(etSearch.getText() != null ? etSearch.getText().toString() : "", currentIsComputerFilter);
        });

        btnTech.setOnClickListener(v -> {
            currentIsComputerFilter = true;
            btnAll.setAlpha(0.6f);
            btnTech.setAlpha(1.0f);
            btnReal.setAlpha(0.6f);
            loadCareers(etSearch.getText() != null ? etSearch.getText().toString() : "", currentIsComputerFilter);
        });

        btnReal.setOnClickListener(v -> {
            currentIsComputerFilter = false;
            btnAll.setAlpha(0.6f);
            btnTech.setAlpha(0.6f);
            btnReal.setAlpha(1.0f);
            loadCareers(etSearch.getText() != null ? etSearch.getText().toString() : "", currentIsComputerFilter);
        });

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                loadCareers(s.toString(), currentIsComputerFilter);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        return view;
    }

    private void loadCareers(String query, Boolean isComputer) {
        List<Career> matched = CareerRepository.searchCareers(query);
        displayList.clear();
        for (Career c : matched) {
            if (isComputer == null || c.isComputer() == isComputer) {
                displayList.add(c);
            }
        }
        adapter.notifyDataSetChanged();
        tvCount.setText(String.format(Locale.getDefault(), "Showing %d career matching options", displayList.size()));
    }

    // Career Adapter with visual card binding
    public static class CareerAdapter extends RecyclerView.Adapter<CareerAdapter.CareerViewHolder> {
        private final List<Career> careers;
        private final UserProfileEntity profile;
        private final OnCareerClickListener listener;

        public interface OnCareerClickListener {
            void onCareerClick(Career career);
        }

        public CareerAdapter(List<Career> careers, UserProfileEntity profile, OnCareerClickListener listener) {
            this.careers = careers;
            this.profile = profile;
            this.listener = listener;
        }

        @NonNull
        @Override
        public CareerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_career_card, parent, false);
            return new CareerViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull CareerViewHolder holder, int position) {
            Career c = careers.get(position);
            int matchScore = CareerRepository.calculateMatchScore(profile, c);

            holder.tvEmoji.setText(c.getEmoji() != null ? c.getEmoji() : "💼");
            holder.tvTitle.setText(c.getTitle());
            holder.tvCategory.setText(c.getCategory());
            holder.tvDesc.setText(c.getShortDescription());
            holder.tvMatch.setText(String.format(Locale.getDefault(), "Match: %d%%", matchScore));
            holder.tvEnv.setText(c.getWorkEnvironment());

            holder.btnDetails.setOnClickListener(v -> listener.onCareerClick(c));
            holder.itemView.setOnClickListener(v -> listener.onCareerClick(c));

            holder.btnFavorite.setOnClickListener(v -> {
                c.setFavorite(!c.isFavorite());
                notifyItemChanged(position);
                Toast.makeText(holder.itemView.getContext(), c.isFavorite() ? "Added to saved careers" : "Removed from saved careers", Toast.LENGTH_SHORT).show();
            });
        }

        @Override
        public int getItemCount() {
            return careers.size();
        }

        static class CareerViewHolder extends RecyclerView.ViewHolder {
            TextView tvEmoji, tvTitle, tvCategory, tvDesc, tvMatch, tvEnv;
            MaterialButton btnDetails, btnFavorite;

            public CareerViewHolder(@NonNull View itemView) {
                super(itemView);
                tvEmoji = itemView.findViewById(R.id.tv_card_emoji);
                tvTitle = itemView.findViewById(R.id.tv_card_title);
                tvCategory = itemView.findViewById(R.id.tv_card_category);
                tvDesc = itemView.findViewById(R.id.tv_card_desc);
                tvMatch = itemView.findViewById(R.id.tv_card_match);
                tvEnv = itemView.findViewById(R.id.tv_card_env);
                btnDetails = itemView.findViewById(R.id.btn_card_details);
                btnFavorite = itemView.findViewById(R.id.btn_card_favorite);
            }
        }
    }
}
