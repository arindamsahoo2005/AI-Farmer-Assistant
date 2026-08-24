package com.arindam.aifarmerassistant;

import android.content.Intent;
import android.os.Bundle;
import android.Manifest;
import android.content.pm.PackageManager;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import androidx.annotation.Nullable;


import com.arindam.aifarmerassistant.eligibility.EligibilityActivity;
import com.arindam.aifarmerassistant.fertilizer.FertilizerActivity;
import com.arindam.aifarmerassistant.schemes.GovernmentSchemesActivity;
import com.arindam.aifarmerassistant.specialist.CropSpecialistActivity;
import com.google.android.material.card.MaterialCardView;
import com.arindam.aifarmerassistant.learning.LearningActivity;
import com.arindam.aifarmerassistant.calculator.ProfitCalculatorActivity;
import com.arindam.aifarmerassistant.farm.FarmListActivity;
import android.widget.Toast;
import com.google.firebase.auth.FirebaseAuth;
import com.arindam.aifarmerassistant.profile.FarmerProfileActivity;
import android.widget.ImageView;
import android.widget.TextView;
import com.arindam.aifarmerassistant.auth.LoginActivity;

import com.bumptech.glide.Glide;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.android.material.appbar.MaterialToolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.List;
import android.text.Editable;
import android.text.TextWatcher;
import android.content.Intent;


import android.view.View;
import android.widget.ScrollView;
import androidx.cardview.widget.CardView;
import android.speech.RecognizerIntent;
import android.app.Activity;
import java.util.Locale;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import android.content.Intent;


import com.google.android.material.bottomnavigation.BottomNavigationView;

import com.arindam.aifarmerassistant.farm.AddFarmActivity;

import com.arindam.aifarmerassistant.profile.EditProfileActivity;

public class MainActivity extends BaseActivity {
    private static final int VOICE_REQUEST = 101;
    private CardView searchCard;

    private ScrollView mainScrollView;
    private RecyclerView recyclerSearch;
    private SearchAdapter searchAdapter;

    private List<SearchItem> searchList;

    private List<SearchItem> filteredList;

    private MaterialToolbar topAppBar;
    private TextInputEditText searchBox;
    private TextInputLayout searchLayout;
    private ImageView imgProfileHome;
    private TextView txtUserName;
    private TextView txtUserVillage;
    private TextView txtWelcomeFarmer;
    private TextView txtFarmCount;

    private FirebaseFirestore db;
    private MaterialCardView cardDisease;
    private MaterialCardView cardProfile;
    private MaterialCardView cardFarm;
    private MaterialCardView cardReminders;
    MaterialCardView cardProfitCalculator;
    private MaterialCardView cardLearning;
    private MaterialCardView cardWeather;
    private MaterialCardView cardMarket;
    private MaterialCardView cardChat;
    private MaterialCardView cardSettings;
    private MaterialCardView cardMandi;
    private MaterialCardView cardFertilizer;
    private MaterialCardView cardCropCalendar;
    private MaterialCardView cardSpecialist;
    private MaterialCardView cardGovernmentSchemes;
    private MaterialCardView cardEligibility;
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private ImageView drawerProfileImage;
    private TextView drawerUserName;
    private TextView drawerUserEmail;
    private ImageView imgNotification;
    private TextView txtNotificationBadge;
    private BottomNavigationView bottomNavigation;
    private View bottomNavActivePill;
    private View bottomNavigationContainer;



    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Never display MainActivity without an authenticated user.
        if (FirebaseAuth.getInstance().getCurrentUser() == null) {
            goToLogin();
            return;
        }

        setContentView(R.layout.activity_main);

        requestNotificationPermissionIfNeeded();

        initializeViews();
        topAppBar.setNavigationOnClickListener(v ->
                drawerLayout.openDrawer(GravityCompat.START));
        setupClickListeners();
        animateDashboardCards();


        loadProfileData();
        loadFarmCount();
        updateGreeting();
        updateNotificationBadge();

        navigationView.setNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {

                drawerLayout.closeDrawer(GravityCompat.START);

            } else if (id == R.id.nav_profile) {

                startActivity(new Intent(MainActivity.this,
                        FarmerProfileActivity.class));

            } else if (id == R.id.nav_farm) {

                startActivity(new Intent(MainActivity.this,
                        FarmListActivity.class));

            } else if (id == R.id.nav_disease) {

                startActivity(new Intent(MainActivity.this,
                        DiseaseActivity.class));

            } else if (id == R.id.nav_fertilizer) {

                startActivity(new Intent(MainActivity.this,
                        FertilizerActivity.class));

            } else if (id == R.id.nav_weather) {

                startActivity(new Intent(MainActivity.this,
                        WeatherActivity.class));

            } else if (id == R.id.nav_market) {

                startActivity(new Intent(MainActivity.this,
                        MarketActivity.class));

            } else if (id == R.id.nav_ai_chat) {

                startActivity(new Intent(MainActivity.this,
                        ChatActivity.class));

            } else if (id == R.id.nav_calendar) {

                startActivity(
                        new Intent(
                                MainActivity.this,
                                CropCalendarActivity.class
                        )
                );



            } else if (id == R.id.nav_specialist) {

                startActivity(new Intent(MainActivity.this,
                        CropSpecialistActivity.class));

            } else if (id == R.id.nav_government) {

                startActivity(new Intent(MainActivity.this,
                        GovernmentSchemesActivity.class));

            } else if (id == R.id.nav_learning) {

                startActivity(new Intent(MainActivity.this,
                        LearningActivity.class));

            } else if (id == R.id.nav_profit) {

                startActivity(new Intent(MainActivity.this,
                        ProfitCalculatorActivity.class));

            } else if (id == R.id.nav_reminders) {

                startActivity(new Intent(MainActivity.this, TaskReminderActivity.class));

            } else if (id == R.id.nav_settings) {

                startActivity(new Intent(MainActivity.this,
                        SettingsActivity.class));

            } else if (id == R.id.nav_logout) {

                // Close the drawer first so the logout transition is clean.
                drawerLayout.closeDrawer(GravityCompat.START);

                // Firebase signOut() is synchronous. Clear the authenticated
                // session before changing activities.
                FirebaseAuth.getInstance().signOut();

                // Replace the current task with LoginActivity.
                // This guarantees MainActivity cannot remain underneath Login.
                goToLogin();

                return true;
            }

            drawerLayout.closeDrawer(GravityCompat.START);

            return true;
        });
    }
    @Override
    protected void onResume() {
        super.onResume();
        loadFarmCount();
        updateNotificationBadge();
    }

    private void updateNotificationBadge() {
        if (txtNotificationBadge == null) return;
        int count = com.arindam.aifarmerassistant.notifications.NotificationStore.unreadCount(this);
        txtNotificationBadge.setText(count > 99 ? "99+" : String.valueOf(count));
        txtNotificationBadge.setVisibility(count > 0 ? View.VISIBLE : View.GONE);
    }

    private void loadFarmCount() {
        if (txtFarmCount == null) return;

        if (FirebaseAuth.getInstance().getCurrentUser() == null) {
            txtFarmCount.setText("🌾 Total Farms : 0");
            return;
        }

        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        db.collection("farmers")
                .document(uid)
                .collection("farms")
                .get()
                .addOnSuccessListener(snapshot -> {
                    int count = snapshot.size();
                    txtFarmCount.setText("🌾 Total Farms : " + count);
                    txtFarmCount.setScaleX(0.92f);
                    txtFarmCount.setScaleY(0.92f);
                    txtFarmCount.setAlpha(0.45f);
                    txtFarmCount.animate()
                            .scaleX(1f).scaleY(1f).alpha(1f)
                            .setDuration(260L).start();
                })
                .addOnFailureListener(e ->
                        txtFarmCount.setText("🌾 Total Farms : 0"));
    }

    private void requestNotificationPermissionIfNeeded() {
        if (android.os.Build.VERSION.SDK_INT >= 33 &&
                ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                        != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.POST_NOTIFICATIONS},
                    9001
            );
        } else {
            com.arindam.aifarmerassistant.notifications.NotificationScheduler.schedule(this);
            com.arindam.aifarmerassistant.notifications.NetworkNotificationScheduler.schedule(this);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 9001 && android.os.Build.VERSION.SDK_INT >= 33) {
            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                com.arindam.aifarmerassistant.notifications.NotificationScheduler.schedule(this);
                com.arindam.aifarmerassistant.notifications.NetworkNotificationScheduler.schedule(this);
                com.arindam.aifarmerassistant.notifications.NotificationManagerHelper.show(
                        this,
                        8999,
                        "general_updates",
                        "🔔 Notifications enabled",
                        "Weather forecasts and government agriculture updates are now enabled.",
                        false
                );
            }
        }
    }

    private void setupSearch() {

        searchList = new ArrayList<>();
        filteredList = new ArrayList<>();

        // Search covers every Home module, not only the first few shortcuts.
        searchList.add(new SearchItem("Weather", R.drawable.ic_weather));
        searchList.add(new SearchItem("Crop Disease", R.drawable.ic_disease));
        searchList.add(new SearchItem("Market Price", R.drawable.ic_market));
        searchList.add(new SearchItem("AI Chat", R.drawable.ic_chat));
        searchList.add(new SearchItem("Farm Management", R.drawable.ic_farm));
        searchList.add(new SearchItem("Crop Calendar", R.drawable.ic_calendar));
        searchList.add(new SearchItem("Profile", R.drawable.ic_profile));
        searchList.add(new SearchItem("Farm Reminders", R.drawable.ic_calendar));
        searchList.add(new SearchItem("AI Fertilizer", R.drawable.ic_fertilizer));
        searchList.add(new SearchItem("Smart Mandi", R.drawable.ic_location));
        searchList.add(new SearchItem("Crop Specialist", R.drawable.ic_specialist));
        searchList.add(new SearchItem("Government Schemes", R.drawable.ic_government));
        searchList.add(new SearchItem("AI Eligibility", R.drawable.ic_eligibility));
        searchList.add(new SearchItem("Learning Center", R.drawable.ic_learning));
        searchList.add(new SearchItem("Profit Calculator", R.drawable.ic_profit));
        searchList.add(new SearchItem("Settings", R.drawable.ic_settings));
        searchList.add(new SearchItem("Farms", R.drawable.ic_farm));
        searchList.add(new SearchItem("History", R.drawable.ic_calendar));

        filteredList.addAll(searchList);

        searchAdapter = new SearchAdapter(filteredList, item -> {
            searchCard.setVisibility(View.GONE);
            searchBox.setText("");
            searchBox.clearFocus();

            switch (item.getTitle()) {

                case "Weather":
                    startActivity(new Intent(this, WeatherActivity.class));
                    break;

                case "Crop Disease":
                    startActivity(new Intent(this, DiseaseActivity.class));
                    break;

                case "Market Price":
                    startActivity(new Intent(this, MarketActivity.class));
                    break;

                case "AI Chat":
                    startActivity(new Intent(this, ChatActivity.class));
                    break;

                case "Farm Management":
                    startActivity(new Intent(this, FarmListActivity.class));
                    break;

                case "Crop Calendar":
                    startActivity(new Intent(this, CropCalendarActivity.class));
                    break;

                case "Profile":
                    startActivity(new Intent(this, FarmerProfileActivity.class));
                    break;

                case "Farm Reminders":
                    startActivity(new Intent(this, TaskReminderActivity.class));
                    break;

                case "AI Fertilizer":
                    startActivity(new Intent(this, FertilizerActivity.class));
                    break;

                case "Smart Mandi":
                    startActivity(new Intent(this, MandiActivity.class));
                    break;

                case "Crop Specialist":
                    startActivity(new Intent(this, CropSpecialistActivity.class));
                    break;

                case "Government Schemes":
                    startActivity(new Intent(this, GovernmentSchemesActivity.class));
                    break;

                case "AI Eligibility":
                    startActivity(new Intent(this, EligibilityActivity.class));
                    break;

                case "Learning Center":
                    startActivity(new Intent(this, LearningActivity.class));
                    break;

                case "Profit Calculator":
                    startActivity(new Intent(this, ProfitCalculatorActivity.class));
                    break;

                case "Settings":
                    startActivity(new Intent(this, SettingsActivity.class));
                    break;

                case "Farms":
                    startActivity(new Intent(this, FarmListActivity.class));
                    break;

                case "History":
                    startActivity(new Intent(this, HistoryActivity.class));
                    break;
            }
        });

        recyclerSearch.setAdapter(searchAdapter);
    }

    private void filterSearch(String text) {

        filteredList.clear();

        for (SearchItem item : searchList) {

            if (item.getTitle().toLowerCase()
                    .contains(text.toLowerCase())) {

                filteredList.add(item);
            }
        }

        searchAdapter.notifyDataSetChanged();

        if (text.trim().isEmpty()) {

            searchCard.setVisibility(View.GONE);

        } else if (filteredList.isEmpty()) {

            searchCard.setVisibility(View.GONE);

        } else {

            searchCard.setVisibility(View.VISIBLE);

        }
    }
    private void loadProfileData() {

        if (FirebaseAuth.getInstance().getCurrentUser() == null)
            return;

        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();

        db.collection("farmers")
                .document(uid)
                .get()
                .addOnSuccessListener(document -> {

                    if (!document.exists())
                        return;

                    String name = document.getString("name");
                    String village = document.getString("village");
                    String district = document.getString("district");
                    String image = document.getString("profileImage");

                    if (name != null) {

                        txtUserName.setText(name);

                        // Main dashboard greeting.
                        txtWelcomeFarmer.setText("Welcome " + name + " 👋");

                        drawerUserName.setText(name);
                        updateGreeting();
                    }

                    String address = "";

                    if (village != null)
                        address += village;

                    if (district != null && !district.isEmpty()) {

                        if (!address.isEmpty())
                            address += ", ";

                        address += district;
                    }

                    txtUserVillage.setText(address);
                    if (FirebaseAuth.getInstance().getCurrentUser() != null) {
                        drawerUserEmail.setText(
                                FirebaseAuth.getInstance().getCurrentUser().getEmail()
                        );
                    }
                    if (image != null && !image.isEmpty()) {

                        Glide.with(MainActivity.this)
                                .load(image)
                                .circleCrop()
                                .into(imgProfileHome);

                        Glide.with(MainActivity.this)
                                .load(image)
                                .circleCrop()
                                .into(drawerProfileImage);

                    }

                });

    }

    private void initializeViews() {



        cardDisease = findViewById(R.id.cardDisease);
        cardWeather = findViewById(R.id.cardWeather);
        cardMarket = findViewById(R.id.cardMarket);
        cardChat = findViewById(R.id.cardChat);
        cardSettings = findViewById(R.id.cardSettings);
        cardMandi = findViewById(R.id.cardMandi);
        cardFertilizer = findViewById(R.id.cardFertilizer);
        cardCropCalendar = findViewById(R.id.cardCropCalendar);
        cardSpecialist = findViewById(R.id.cardSpecialist);
        cardGovernmentSchemes = findViewById(R.id.cardGovernmentSchemes);
        cardEligibility = findViewById(R.id.cardEligibility);
        cardLearning = findViewById(R.id.cardLearning);
        cardProfitCalculator = findViewById(R.id.cardProfitCalculator);
        cardFarm = findViewById(R.id.cardFarm);
        cardReminders = findViewById(R.id.cardReminders);

        cardProfile = findViewById(R.id.cardProfile);

        // Give every dashboard module its own subtle translucent tint.
        // The colors have light/dark variants and combine with the glass-like
        // cards to create a clean layered look while scrolling.
        styleHomeCard(cardProfile, R.color.home_card_green);
        styleHomeCard(cardDisease, R.color.home_card_green);
        styleHomeCard(cardWeather, R.color.home_card_blue);
        styleHomeCard(cardMarket, R.color.home_card_amber);
        styleHomeCard(cardChat, R.color.home_card_purple);
        styleHomeCard(cardSettings, R.color.home_card_blue);
        styleHomeCard(cardMandi, R.color.home_card_amber);
        styleHomeCard(cardFertilizer, R.color.home_card_green);
        styleHomeCard(cardCropCalendar, R.color.home_card_teal);
        styleHomeCard(cardSpecialist, R.color.home_card_indigo);
        styleHomeCard(cardGovernmentSchemes, R.color.home_card_olive);
        styleHomeCard(cardEligibility, R.color.home_card_green);
        styleHomeCard(cardLearning, R.color.home_card_cyan);
        styleHomeCard(cardProfitCalculator, R.color.home_card_purple);
        styleHomeCard(cardFarm, R.color.home_card_blue);
        styleHomeCard(cardReminders, R.color.home_card_teal);
        imgProfileHome = findViewById(R.id.imgProfileHome);

        txtUserName = findViewById(R.id.txtUserName);
        txtUserVillage = findViewById(R.id.txtUserVillage);
        txtWelcomeFarmer = findViewById(R.id.txtWelcomeFarmer);
        txtFarmCount = findViewById(R.id.txtFarmCount);

        db = FirebaseFirestore.getInstance();
        topAppBar = findViewById(R.id.topAppBar);
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);

        navigationView.setCheckedItem(R.id.nav_home);
        // Re-apply localized drawer labels after inflation. This prevents the
        // profile item from falling back to English when the language is changed.
        navigationView.getMenu().findItem(R.id.nav_profile).setTitle(getString(R.string.nav_profile));
        drawerProfileImage = navigationView
                .getHeaderView(0)
                .findViewById(R.id.imgDrawerProfile);

        drawerUserName = navigationView
                .getHeaderView(0)
                .findViewById(R.id.txtDrawerName);

        drawerUserEmail = navigationView
                .getHeaderView(0)
                .findViewById(R.id.txtDrawerEmail);
        imgNotification = findViewById(R.id.imgNotification);
        mainScrollView = findViewById(R.id.mainScrollView);
        mainScrollView.getViewTreeObserver().addOnScrollChangedListener(() -> {

            searchCard.setVisibility(View.GONE);

            searchBox.clearFocus();
        });
        bottomNavigation = findViewById(R.id.bottomNavigation);
        bottomNavigation.setItemActiveIndicatorEnabled(false);
        bottomNavActivePill = findViewById(R.id.bottomNavActivePill);
        bottomNavigationContainer = findViewById(R.id.bottomNavigationContainer);

        // The active item uses one rounded green pill containing BOTH the
        // icon and label. Material's default active indicator only wraps the
        // icon, which caused the old screenshot to look detached.
        bottomNavigation.setSelectedItemId(R.id.nav_home);
        bottomNavigation.post(() -> moveBottomNavPill(R.id.nav_home, false));
        txtNotificationBadge = findViewById(R.id.txtNotificationBadge);
        searchBox = findViewById(R.id.searchBox);
        searchLayout = findViewById(R.id.searchLayout);

        addCardPressAnimation(cardDisease);
        addCardPressAnimation(cardWeather);
        addCardPressAnimation(cardMarket);
        addCardPressAnimation(cardChat);
        addCardPressAnimation(cardSettings);
        addCardPressAnimation(cardMandi);
        addCardPressAnimation(cardFertilizer);
        addCardPressAnimation(cardCropCalendar);
        addCardPressAnimation(cardSpecialist);
        addCardPressAnimation(cardGovernmentSchemes);
        addCardPressAnimation(cardEligibility);
        addCardPressAnimation(cardLearning);
        addCardPressAnimation(cardProfitCalculator);
        addCardPressAnimation(cardFarm);
        addCardPressAnimation(cardReminders);
        bottomNavigation.setOnItemSelectedListener(item -> {

            int id = item.getItemId();
            moveBottomNavPill(id, true);

            if (id == R.id.nav_home) {

                return true;

            } else if (id == R.id.nav_farms) {

                startActivity(
                        new Intent(
                                MainActivity.this,
                                FarmListActivity.class
                        )
                );

                return true;

            } else if (id == R.id.nav_scan) {

                startActivity(
                        new Intent(
                                MainActivity.this,
                                DiseaseActivity.class
                        )
                );

                return true;

            } else if (id == R.id.nav_history) {

                startActivity(
                        new Intent(
                                MainActivity.this,
                                HistoryActivity.class
                        )
                );

                return true;

            } else if (id == R.id.nav_profile) {

                startActivity(
                        new Intent(
                                MainActivity.this,
                                EditProfileActivity.class
                        )
                );

                return true;
            }

            return false;
        });
        searchBox.setOnTouchListener((v, event) -> {

            if (event.getAction() == android.view.MotionEvent.ACTION_UP) {

                if (event.getRawX() >=
                        (searchBox.getRight()
                                - searchBox.getCompoundDrawables()[2].getBounds().width())) {

                    Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);

                    intent.putExtra(
                            RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                            RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);

                    intent.putExtra(
                            RecognizerIntent.EXTRA_LANGUAGE,
                            Locale.getDefault());

                    startActivityForResult(intent, VOICE_REQUEST);

                    return true;
                }
            }

            return false;
        });

        recyclerSearch = findViewById(R.id.recyclerSearch);
        searchCard = findViewById(R.id.searchCard);

        recyclerSearch.setLayoutManager(new LinearLayoutManager(this));

        setupSearch();

        searchBox.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterSearch(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });


    }
    private void moveBottomNavPill(int itemId, boolean animate) {
        if (bottomNavigation == null || bottomNavActivePill == null || bottomNavigationContainer == null) {
            return;
        }

        bottomNavigation.post(() -> {
            int index;
            if (itemId == R.id.nav_farms) index = 1;
            else if (itemId == R.id.nav_scan) index = 2;
            else if (itemId == R.id.nav_history) index = 3;
            else if (itemId == R.id.nav_profile) index = 4;
            else index = 0;

            int count = 5;
            int cellWidth = bottomNavigation.getWidth() / count;
            int pillWidth = bottomNavActivePill.getWidth();
            if (pillWidth <= 0) pillWidth = dp(92);

            // Keep the compact active pill fully inside the navigation bar.
            float targetX = index * cellWidth + (cellWidth - pillWidth) / 2f;
            float minX = dp(2);
            float maxX = Math.max(minX, bottomNavigation.getWidth() - pillWidth - dp(2));
            targetX = Math.max(minX, Math.min(maxX, targetX));

            if (animate) {
                bottomNavActivePill.animate()
                        .translationX(targetX)
                        .setDuration(180L)
                        .setInterpolator(new android.view.animation.DecelerateInterpolator())
                        .start();
            } else {
                bottomNavActivePill.setTranslationX(targetX);
            }
        });
    }

    private void styleHomeCard(MaterialCardView card, int colorRes) {
        if (card == null) return;
        card.setCardBackgroundColor(ContextCompat.getColor(this, colorRes));
        card.setStrokeColor(ContextCompat.getColor(this, R.color.app_border));
        card.setStrokeWidth(dp(1));
        card.setCardElevation(dp(6));
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private void animateDashboardCards() {

        View[] views = {
                topAppBar,
                txtWelcomeFarmer,
                searchLayout,
                cardProfile,
                findViewById(R.id.txtDashboard),
                cardDisease, cardWeather, cardMarket, cardChat,
                cardMandi, cardFertilizer, cardCropCalendar,
                cardSpecialist, cardGovernmentSchemes, cardEligibility,
                cardLearning, cardProfitCalculator, cardFarm
        };

        android.view.animation.Interpolator interpolator =
                new android.view.animation.DecelerateInterpolator(1.35f);

        for (int i = 0; i < views.length; i++) {
            View view = views[i];
            if (view == null) continue;

            view.setAlpha(0f);
            view.setTranslationY(28f);
            view.setScaleX(0.985f);
            view.setScaleY(0.985f);

            view.animate()
                    .alpha(1f).translationY(0f)
                    .scaleX(1f).scaleY(1f)
                    .setStartDelay(Math.min(i * 45L, 650L))
                    .setDuration(420L)
                    .setInterpolator(interpolator)
                    .start();
        }

        if (bottomNavigation != null) {
            bottomNavigation.setAlpha(1f);
            if (bottomNavActivePill != null) {
                bottomNavActivePill.setAlpha(1f);
            }
        }
    }
    private void addCardPressAnimation(MaterialCardView card) {

        if (card == null) return;

        card.setOnTouchListener((v, event) -> {

            switch (event.getAction()) {

                case android.view.MotionEvent.ACTION_DOWN:

                    v.animate()

                            .scaleX(0.96f)

                            .scaleY(0.96f)

                            .setDuration(100)

                            .start();

                    break;

                case android.view.MotionEvent.ACTION_UP:

                case android.view.MotionEvent.ACTION_CANCEL:

                    v.animate()

                            .scaleX(1f)

                            .scaleY(1f)

                            .setDuration(100)

                            .start();

                    break;
            }

            return false;
        });
    }
    private void searchFeature(String query) {

        if (query == null) return;

        query = query.trim().toLowerCase();

        if (query.contains("profile")) {

            startActivity(new Intent(this, FarmerProfileActivity.class));

        } else if (query.contains("farm")) {

            startActivity(new Intent(this, FarmListActivity.class));

        } else if (query.contains("weather")) {

            startActivity(new Intent(this, WeatherActivity.class));

        } else if (query.contains("market")) {

            startActivity(new Intent(this, MarketActivity.class));

        } else if (query.contains("disease")) {

            startActivity(new Intent(this, DiseaseActivity.class));

        } else if (query.contains("fertilizer")) {

            startActivity(new Intent(this, FertilizerActivity.class));

        } else if (query.contains("calendar")) {

            startActivity(new Intent(this, CropCalendarActivity.class));

        } else if (query.contains("learning")) {

            startActivity(new Intent(this, LearningActivity.class));

        } else if (query.contains("profit")) {

            startActivity(new Intent(this, ProfitCalculatorActivity.class));

        } else if (query.contains("settings")) {

            startActivity(new Intent(this, SettingsActivity.class));

        } else {

            Toast.makeText(
                    this,
                    "No feature found for \"" + query + "\"",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
    private void updateGreeting() {
        java.util.Calendar calendar = java.util.Calendar.getInstance();

        int hour = calendar.get(java.util.Calendar.HOUR_OF_DAY);

        TextView greeting = navigationView
                .getHeaderView(0)
                .findViewById(R.id.txtGreeting);

        if (greeting == null) {
            return;
        }

        String userName = txtUserName.getText().toString().trim();

        if (userName.isEmpty()) {
            userName = "Farmer";
        }

        String lang = LocaleHelper.getLanguage(this);
        boolean bn = "bn".equalsIgnoreCase(lang);

        if (hour >= 5 && hour < 12) {
            greeting.setText(bn ? "🌅 সুপ্রভাত, " + userName : "🌅 Good Morning, " + userName);
        } else if (hour >= 12 && hour < 17) {
            greeting.setText(bn ? "☀️ শুভ অপরাহ্ন, " + userName : "☀️ Good Afternoon, " + userName);
        } else if (hour >= 17 && hour < 20) {
            greeting.setText(bn ? "🌇 শুভ সন্ধ্যা, " + userName : "🌇 Good Evening, " + userName);
        } else {
            greeting.setText(bn ? "🌙 শুভ রাত্রি, " + userName : "🌙 Good Night, " + userName);
        }
    }

    /**
     * Leave MainActivity safely and return to the login screen.
     * Clearing the task prevents the logged-out home screen from
     * appearing again when Back is pressed.
     */
    private void goToLogin() {
        // Always create a completely new task containing only LoginActivity.
        // This prevents the logged-out MainActivity from being restored.
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK |
                Intent.FLAG_ACTIVITY_CLEAR_TASK |
                Intent.FLAG_ACTIVITY_CLEAR_TOP
        );

        startActivity(intent);

        // MainActivity is already removed by CLEAR_TASK. finish() is kept
        // harmlessly for older Android task-management behavior.
        finish();
    }

    private void setupClickListeners() {
        if (imgNotification != null) {

            imgNotification.setOnClickListener(v -> {

                startActivity(new Intent(MainActivity.this, NotificationCenterActivity.class));

            });
        }

        if (cardDisease != null)
            cardDisease.setOnClickListener(v ->
                    startActivity(new Intent(this, DiseaseActivity.class)));
        if (cardFarm != null)
            cardFarm.setOnClickListener(v ->
                    startActivity(new Intent(this, FarmListActivity.class)));

        if (cardWeather != null)
            cardWeather.setOnClickListener(v ->
                    startActivity(new Intent(this, WeatherActivity.class)));

        if (cardMarket != null)
            cardMarket.setOnClickListener(v ->
                    startActivity(new Intent(this, MarketActivity.class)));

        if (cardChat != null)
            cardChat.setOnClickListener(v ->
                    startActivity(new Intent(this, ChatActivity.class)));

        if (cardMandi != null)
            cardMandi.setOnClickListener(v ->
                    startActivity(new Intent(this, MandiActivity.class)));

        if (cardFertilizer != null)
            cardFertilizer.setOnClickListener(v ->
                    startActivity(new Intent(this, FertilizerActivity.class)));

        if (cardCropCalendar != null)
            cardCropCalendar.setOnClickListener(v ->
                    startActivity(new Intent(this, CropCalendarActivity.class)));

        if (cardSettings != null)
            cardSettings.setOnClickListener(v ->
                    startActivity(new Intent(this, SettingsActivity.class)));

        if (cardSpecialist != null)
            cardSpecialist.setOnClickListener(v ->
                    startActivity(new Intent(this, CropSpecialistActivity.class)));

        if (cardGovernmentSchemes != null)
            cardGovernmentSchemes.setOnClickListener(v ->
                    startActivity(new Intent(this, GovernmentSchemesActivity.class)));

        if (cardEligibility != null)
            cardEligibility.setOnClickListener(v ->
                    startActivity(new Intent(this, EligibilityActivity.class)));
        if (cardReminders != null)
            cardReminders.setOnClickListener(v ->
                    startActivity(new Intent(this, TaskReminderActivity.class)));
        if (cardProfile != null)
            cardProfile.setOnClickListener(v ->
                    startActivity(new Intent(this, FarmerProfileActivity.class)));
        if (cardLearning != null)
            cardLearning.setOnClickListener(v ->
                    startActivity(new Intent(this, LearningActivity.class)));
        topAppBar.setNavigationOnClickListener(v ->
                drawerLayout.openDrawer(GravityCompat.START));
        cardProfitCalculator.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    ProfitCalculatorActivity.class
            );

            startActivity(intent);
        });
    }
    @Override
    public void startActivity(Intent intent) {
        super.startActivity(intent);
        overridePendingTransition(R.anim.activity_enter, R.anim.activity_exit);
    }

        @Override
        protected void onActivityResult(int requestCode,
        int resultCode,
        @Nullable Intent data) {

            super.onActivityResult(requestCode, resultCode, data);

            if (requestCode == VOICE_REQUEST
                    && resultCode == Activity.RESULT_OK
                    && data != null) {

                ArrayList<String> result =
                        data.getStringArrayListExtra(
                                RecognizerIntent.EXTRA_RESULTS);

                if (result != null && !result.isEmpty()) {

                    String spokenText = result.get(0);

                    searchBox.setText(spokenText);

                    filterSearch(spokenText);
                }
            }
        }
    }

