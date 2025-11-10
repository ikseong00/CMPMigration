package com.ikseong.cmpmigration

import androidx.compose.ui.window.ComposeUIViewController
import com.ikseong.cmpmigration.ui.theme.Greeting

fun MainViewController() = ComposeUIViewController { Greeting("iOS App") }