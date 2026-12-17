package com.agnessu.yakayn.ui.screen.main

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.agnessu.yakayn.R
import com.agnessu.yakayn.ui.navigation.LocalNavigator
import com.agnessu.yakayn.ui.navigation.Route

/**
 * Home-screen entry point into the Shark one-click root page. Shark is a
 * separate kernel-exploit chain (CVE-2026-98260) for locked bootloaders, so
 * it gets its own button next to GhostLock and DirtyFrag.
 */
@Composable
fun SharkButton(
    modifier: Modifier = Modifier,
) {
    val navigator = LocalNavigator.current

    Button(
        onClick = { navigator.push(Route.Shark) },
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
        ),
    ) {
        Text(stringResource(R.string.home_shark))
    }
}
