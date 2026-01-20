package com.example.walletnanban.ui.profile

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.walletnanban.viewmodel.UserViewModel

@Composable
fun ProfileScreen(
    userId: Long,
    userViewModel: UserViewModel = viewModel()
) {
    var showDialog by remember { mutableStateOf(false) }

    val profile by userViewModel.profile.collectAsState()

    // 🔄 Load profile
    LaunchedEffect(userId) {
        userViewModel.loadUser(userId)
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 40.dp)
        ) {

            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = null,
                modifier = Modifier.size(80.dp)
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = profile?.fullName ?: "Loading...",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(8.dp))

            Text(profile?.email ?: "")
            Text(profile?.phone ?: "")

            Spacer(Modifier.height(12.dp))

            Text("Salary: ₹${profile?.salary ?: 0}")

            Spacer(Modifier.height(20.dp))

            // ✅ EDIT BUTTON
            Button(onClick = { showDialog = true }) {
                Text("Edit Profile")
            }
        }
    }

    // ✅ FIXED: Added userViewModel parameter to ProfileEditDialog
    if (showDialog && profile != null) {
        ProfileEditDialog(
            user = profile!!,
            userViewModel = userViewModel,
            onDismiss = { showDialog = false }
        )
    }
}
