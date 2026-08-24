package com.arindam.aifarmerassistant;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Common system-bar/inset handling for every screen.
 *
 * Android 15/targetSdk 35 uses edge-to-edge by default.  The app has its own
 * toolbars and bottom navigation, so those views must explicitly reserve the
 * status/navigation-bar space.  Doing that here keeps every module consistent
 * instead of adding different magic margins to every screen.
 */
public class BaseActivity extends AppCompatActivity {

    private static final int TOOLBAR_BASE_DP = 64;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.applyLanguage(newBase));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);

        getWindow().setStatusBarColor(getColor(R.color.module_header));
        getWindow().setNavigationBarColor(getColor(R.color.bottom_nav_surface));

        if (android.os.Build.VERSION.SDK_INT >= 29) {
            getWindow().setNavigationBarContrastEnforced(false);
            getWindow().setStatusBarContrastEnforced(false);
        }

        androidx.core.view.WindowInsetsControllerCompat controller =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());

        if (controller != null) {
            // White icons/text over the green status bar.
            controller.setAppearanceLightStatusBars(false);
            controller.setAppearanceLightNavigationBars(false);
        }
    }

    @Override
    protected void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);

        View moduleToolbar = findViewById(R.id.moduleToolbar);
        if (moduleToolbar instanceof com.google.android.material.appbar.MaterialToolbar) {
            ((com.google.android.material.appbar.MaterialToolbar) moduleToolbar)
                    .setNavigationOnClickListener(v -> finish());
            protectToolbarFromSystemBars(moduleToolbar);
        }

        // Smart Mandi uses the older toolbar id.
        View legacyToolbar = findViewById(R.id.toolbar);
        if (legacyToolbar instanceof com.google.android.material.appbar.MaterialToolbar) {
            ((com.google.android.material.appbar.MaterialToolbar) legacyToolbar)
                    .setNavigationOnClickListener(v -> finish());
            protectToolbarFromSystemBars(legacyToolbar);
        }

        // Home has an overlay toolbar and therefore its scroll view needs the
        // exact same top offset as the protected toolbar.
        View topAppBar = findViewById(R.id.topAppBar);
        if (topAppBar instanceof com.google.android.material.appbar.MaterialToolbar) {
            protectToolbarFromSystemBars(topAppBar);
        }

        View mainScroll = findViewById(R.id.mainScrollView);
        if (mainScroll != null) {
            installMainScrollInsets(mainScroll);
        }

        View bottomContainer = findViewById(R.id.bottomNavigationContainer);
        if (bottomContainer != null) {
            installBottomNavigationInsets(bottomContainer);
        }

        // The drawer header contains a large profile image.  Explicitly
        // reserve the status-bar area so the image can never be cut off.
        View drawer = findViewById(R.id.navigationView);
        if (drawer != null) {
            installDrawerInsets(drawer);
        }

        // RecyclerView layouts which historically used match_parent after a
        // toolbar need to be converted to a remaining-space layout.  This is
        // handled in XML below, while this inset listener protects the few
        // legacy margin-based screens.
        View farmRecycler = findViewById(R.id.recyclerViewFarms);
        View farmToolbar = findViewById(R.id.moduleToolbar);
        if (farmRecycler != null && farmToolbar != null) {
            installToolbarMargin(farmRecycler, farmToolbar);
        }
    }

    private void protectToolbarFromSystemBars(View toolbar) {
        InsetsState state = getInsetsState(toolbar);

        ViewCompat.setOnApplyWindowInsetsListener(toolbar, (v, insets) -> {
            Insets bars = insets.getInsets(
                    WindowInsetsCompat.Type.statusBars()
                            | WindowInsetsCompat.Type.displayCutout());

            ViewGroup.LayoutParams lp = v.getLayoutParams();
            lp.height = state.baseHeight + bars.top;
            v.setLayoutParams(lp);

            v.setPadding(
                    state.paddingLeft,
                    bars.top + state.paddingTop,
                    state.paddingRight,
                    state.paddingBottom
            );

            // MainActivity overlays the toolbar above the ScrollView.
            View mainScroll = findViewById(R.id.mainScrollView);
            if (mainScroll != null && v.getId() == R.id.topAppBar) {
                ViewGroup.MarginLayoutParams mp =
                        (ViewGroup.MarginLayoutParams) mainScroll.getLayoutParams();
                mp.topMargin = state.baseHeight + bars.top;
                mainScroll.setLayoutParams(mp);
            }

            return insets;
        });

        ViewCompat.requestApplyInsets(toolbar);
    }

    private void installMainScrollInsets(View scroll) {
        InsetsState state = getInsetsState(scroll);

        ViewCompat.setOnApplyWindowInsetsListener(scroll, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.navigationBars());
            int bottom = bars.bottom;

            v.setPadding(
                    state.paddingLeft,
                    state.paddingTop,
                    state.paddingRight,
                    state.paddingBottom + bottom
            );
            return insets;
        });

        ViewCompat.requestApplyInsets(scroll);
    }

    private void installBottomNavigationInsets(View container) {
        InsetsState state = getInsetsState(container);

        ViewCompat.setOnApplyWindowInsetsListener(container, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.navigationBars());

            ViewGroup.MarginLayoutParams mp =
                    (ViewGroup.MarginLayoutParams) v.getLayoutParams();

            // Keep the custom bottom navigation flush with the bottom edge.
            // The system navigation area uses the same surface color, so there
            // is no visible black/empty gap underneath the app bar.
            mp.bottomMargin = state.baseMarginBottom;
            v.setLayoutParams(mp);
            return insets;
        });

        ViewCompat.requestApplyInsets(container);
    }

    private void installDrawerInsets(View drawer) {
        // NavigationView previously used fitsSystemWindows, but with explicit
        // edge-to-edge handling that can leave the header under the status bar.
        drawer.setFitsSystemWindows(false);

        View header = null;
        if (drawer instanceof com.google.android.material.navigation.NavigationView) {
            com.google.android.material.navigation.NavigationView nav =
                    (com.google.android.material.navigation.NavigationView) drawer;
            if (nav.getHeaderCount() > 0) {
                header = nav.getHeaderView(0);
            }
        }

        if (header == null) return;

        InsetsState state = getInsetsState(header);
        View finalHeader = header;

        ViewCompat.setOnApplyWindowInsetsListener(drawer, (v, insets) -> {
            Insets bars = insets.getInsets(
                    WindowInsetsCompat.Type.statusBars()
                            | WindowInsetsCompat.Type.displayCutout()
                            | WindowInsetsCompat.Type.navigationBars());

            finalHeader.setPadding(
                    state.paddingLeft,
                    state.paddingTop + bars.top,
                    state.paddingRight,
                    state.paddingBottom
            );

            v.setPadding(
                    0,
                    0,
                    0,
                    bars.bottom
            );
            return insets;
        });

        ViewCompat.requestApplyInsets(drawer);
    }

    private void installToolbarMargin(View content, View toolbar) {
        InsetsState state = getInsetsState(content);
        InsetsState toolbarState = getInsetsState(toolbar);

        ViewCompat.setOnApplyWindowInsetsListener(content, (v, insets) -> {
            ViewGroup.MarginLayoutParams mp =
                    (ViewGroup.MarginLayoutParams) v.getLayoutParams();

            mp.topMargin = state.baseMarginTop
                    + toolbar.getLayoutParams().height
                    - toolbarState.baseHeight;
            v.setLayoutParams(mp);
            return insets;
        });

        // Re-run after the toolbar receives its status-bar inset.
        ViewCompat.requestApplyInsets(content);
    }

    private InsetsState getInsetsState(View view) {
        Object tag = view.getTag();
        if (tag instanceof InsetsState) {
            return (InsetsState) tag;
        }

        ViewGroup.LayoutParams raw = view.getLayoutParams();
        int height = raw != null && raw.height > 0
                ? raw.height
                : dp(TOOLBAR_BASE_DP);

        int marginTop = 0;
        int marginBottom = 0;
        if (raw instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams mp = (ViewGroup.MarginLayoutParams) raw;
            marginTop = mp.topMargin;
            marginBottom = mp.bottomMargin;
        }

        InsetsState state = new InsetsState(
                height,
                marginTop,
                marginBottom,
                view.getPaddingLeft(),
                view.getPaddingTop(),
                view.getPaddingRight(),
                view.getPaddingBottom(),
                height
        );
        view.setTag(state);
        return state;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private static final class InsetsState {
        final int baseHeight;
        final int baseMarginTop;
        final int baseMarginBottom;
        final int paddingLeft;
        final int paddingTop;
        final int paddingRight;
        final int paddingBottom;
        final int toolbarBaseHeight;

        InsetsState(
                int baseHeight,
                int baseMarginTop,
                int baseMarginBottom,
                int paddingLeft,
                int paddingTop,
                int paddingRight,
                int paddingBottom,
                int toolbarBaseHeight
        ) {
            this.baseHeight = baseHeight;
            this.baseMarginTop = baseMarginTop;
            this.baseMarginBottom = baseMarginBottom;
            this.paddingLeft = paddingLeft;
            this.paddingTop = paddingTop;
            this.paddingRight = paddingRight;
            this.paddingBottom = paddingBottom;
            this.toolbarBaseHeight = toolbarBaseHeight;
        }
    }
}
