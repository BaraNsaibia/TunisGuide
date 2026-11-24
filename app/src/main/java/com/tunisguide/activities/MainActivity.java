package com.tunisguide.activities;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.tunisguide.R;
import com.tunisguide.fragments.ExploreFragment;
import com.tunisguide.fragments.FavoritesFragment;
import com.tunisguide.fragments.HomeFragment;
import com.tunisguide.fragments.MapFragment;
import com.tunisguide.fragments.ProfileFragment;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_TARGET_TAB = "extra_target_tab";
    public static final String EXTRA_MAP_DESTINATION_ID = "extra_map_dest_id";

    private BottomNavigationView bottomNav;
    private boolean isNavigatingProgrammatically = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNav = findViewById(R.id.bottom_navigation);
        setupNavigation();

        handleIntent(getIntent(), savedInstanceState == null);
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleIntent(intent, false);
    }

    private void handleIntent(Intent intent, boolean isInitialLoad) {
        if (intent != null && intent.hasExtra(EXTRA_TARGET_TAB)) {
            int targetTab = intent.getIntExtra(EXTRA_TARGET_TAB, R.id.navigation_home);
            int focusDestId = intent.getIntExtra(EXTRA_MAP_DESTINATION_ID, -1);
            Bundle args = null;
            if (focusDestId != -1) {
                args = new Bundle();
                args.putInt("focus_dest_id", focusDestId);
            }
            navigateToTab(targetTab, args);
        } else if (isInitialLoad) {
            loadFragment(new HomeFragment(), false);
        }
    }

    private void setupNavigation() {
        bottomNav.setOnItemSelectedListener(item -> {
            if (isNavigatingProgrammatically) {
                return true;
            }
            int itemId = item.getItemId();
            Fragment selected = null;
            if (itemId == R.id.navigation_home) {
                selected = new HomeFragment();
            } else if (itemId == R.id.navigation_explore) {
                selected = new ExploreFragment();
            } else if (itemId == R.id.navigation_map) {
                selected = new MapFragment();
            } else if (itemId == R.id.navigation_favorites) {
                selected = new FavoritesFragment();
            } else if (itemId == R.id.navigation_profile) {
                selected = new ProfileFragment();
            }

            if (selected != null) {
                loadFragment(selected, false);
                return true;
            }
            return false;
        });
    }

    public void navigateToTab(int tabId, Bundle args) {
        Fragment fragment;
        if (tabId == R.id.navigation_home) {
            fragment = new HomeFragment();
        } else if (tabId == R.id.navigation_explore) {
            fragment = new ExploreFragment();
        } else if (tabId == R.id.navigation_map) {
            int focusId = (args != null) ? args.getInt("focus_dest_id", -1) : -1;
            fragment = MapFragment.newInstance(focusId);
        } else if (tabId == R.id.navigation_favorites) {
            fragment = new FavoritesFragment();
        } else if (tabId == R.id.navigation_profile) {
            fragment = new ProfileFragment();
        } else {
            fragment = new HomeFragment();
        }

        if (args != null && !(fragment instanceof MapFragment)) {
            fragment.setArguments(args);
        }

        isNavigatingProgrammatically = true;
        bottomNav.setSelectedItemId(tabId);
        isNavigatingProgrammatically = false;
        loadFragment(fragment, false);
    }

    private void loadFragment(Fragment fragment, boolean addToBackStack) {
        FragmentManager fm = getSupportFragmentManager();
        androidx.fragment.app.FragmentTransaction transaction = fm.beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        if (addToBackStack) {
            transaction.addToBackStack(null);
        }
        transaction.commit();
    }
}
