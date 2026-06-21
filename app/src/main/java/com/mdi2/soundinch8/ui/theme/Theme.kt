package com.mdi2.soundinch8.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mdi2.soundinch8.ui.LoginViewModel
import kotlinx.coroutines.flow.MutableStateFlow

private val DarkColorScheme = darkColorScheme(
    primary = SoundInPrimaryDark,
    onPrimary = SoundInOnPrimaryDark,
    secondary = SoundInSecondaryDark,

    background = SoundInBackgroundDark,
    onBackground = SoundInOnBackgroundDark,
    onSurface = SoundInOnSurfaceDark,
    //    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = SoundInPrimary,
    onPrimary = SoundInOnPrimary,
    secondary = SoundInSecondary,
    onSecondary = SoundInOnSecondary,
    background = SoundInBackground,
    onBackground = SoundInOnBackground,
    surface = SoundInSurface,
    onSurface =  SoundInOnSurface,
    error = SoundInError
//    tertiary = Pink40

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)
// go down to section:  dynamicColor to false in order to use our color
@Composable
fun SoundInCh8Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, // add shapes to MaterialTheme
    content: @Composable () -> Unit,
) {

    val colorScheme = when {
                            dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
                                val context = LocalContext.current
                                if (darkTheme)
                                    dynamicDarkColorScheme(context)
                                else
                                    dynamicLightColorScheme(context)
                            }

                            darkTheme -> DarkColorScheme
                            else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = Shapes(
            extraSmall = RoundedCornerShape(8.dp), // notification bubble
            small = RoundedCornerShape(11.dp),  // input field text
            medium = RoundedCornerShape(25.dp), // button on and off
            large = RoundedCornerShape(30.dp),  // button
        ), // end of shapes
        content = content
    ) // end of MaterialTheme function
}// Move to MainActivity.kt