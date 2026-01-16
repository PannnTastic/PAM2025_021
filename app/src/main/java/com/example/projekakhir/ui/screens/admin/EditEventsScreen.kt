package com.example.projekakhir.ui.screens.admin

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Money
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.projekakhir.data.model.Category
import com.example.projekakhir.data.model.Event
import com.example.projekakhir.ui.viewmodel.CategoryViewModel
import com.example.projekakhir.ui.viewmodel.EventViewModel
import com.example.projekakhir.utils.DateFormatter
import com.example.projekakhir.utils.Resource
import java.util.Calendar
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditEventScreen(
    navController: NavHostController,
    slug: String,
    eventViewModel: EventViewModel = hiltViewModel(),
    categoryViewModel: CategoryViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val eventDetailState by eventViewModel.eventsDetailState.collectAsState()
    val editState by eventViewModel.editState.collectAsState()
    val categoriesState by categoryViewModel.categoriesState.collectAsState()

    // Form States
    var nama by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var startDate by remember { mutableStateOf("") }
    var endDate by remember { mutableStateOf("") }
    var saleStartDate by remember { mutableStateOf("") }
    var saleEndDate by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<Category?>(null) }
    var categoryExpanded by remember { mutableStateOf(false) }
    var isDataLoaded by remember { mutableStateOf(false) }

    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }
    var existingImageUrl by remember { mutableStateOf("") }
    val singlePhotoPickLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
        onResult = { uri -> selectedImageUri = uri }
    )

    // Calendar instance for date picker
    val calendar = Calendar.getInstance()

    // Helper function to show date time picker
    fun showDateTimePicker(onDateTimeSelected: (String) -> Unit) {
        DatePickerDialog(
            context,
            { _, year, month, dayOfMonth ->
                TimePickerDialog(
                    context,
                    { _, hourOfDay, minute ->
                        // Format to ISO 8601: YYYY-MM-DDTHH:mm:ssZ
                        val formattedDate = String.format(
                            Locale.US,
                            "%04d-%02d-%02dT%02d:%02d:00Z",
                            year, month + 1, dayOfMonth, hourOfDay, minute
                        )
                        onDateTimeSelected(formattedDate)
                    },
                    calendar.get(Calendar.HOUR_OF_DAY),
                    calendar.get(Calendar.MINUTE),
                    true
                ).show()
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    // Load event data
    LaunchedEffect(slug) {
        eventViewModel.getEventsBySlug(slug)
        categoryViewModel.getCategories()
    }

    // Populate form with event data
    LaunchedEffect(eventDetailState) {
        if (eventDetailState is Resource.Success && !isDataLoaded) {
            val event = eventDetailState?.data
            event?.let {
                nama = it.nama
                description = it.description
                price = it.price.toString()
                startDate = it.startDate
                endDate = it.endDate
                saleStartDate = it.saleStartDate
                saleEndDate = it.saleEndDate
                location = it.location
                selectedCategory = it.category
                isDataLoaded = true
                existingImageUrl = it.image?:""
            }
        }
    }

    // Handle edit result
    LaunchedEffect(editState) {
        when (editState) {
            is Resource.Success -> {
                Toast.makeText(context, "Event berhasil diperbarui", Toast.LENGTH_SHORT).show()
                eventViewModel.resetEditState()
                navController.popBackStack()
            }
            is Resource.Error -> {
                Toast.makeText(context, editState?.message ?: "Gagal memperbarui event", Toast.LENGTH_SHORT).show()
                eventViewModel.resetEditState()
            }
            else -> {}
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Edit Event",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        when (eventDetailState) {
            is Resource.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            is Resource.Success -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Nama Event
                    OutlinedTextField(
                        value = nama,
                        onValueChange = { nama = it },
                        label = { Text("Nama Event") },
                        placeholder = { Text("Masukkan nama event") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Event,
                                contentDescription = "Event"
                            )
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Description
                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        label = { Text("Deskripsi") },
                        placeholder = { Text("Masukkan deskripsi event") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Description,
                                contentDescription = "Description"
                            )
                        },
                        minLines = 3,
                        maxLines = 5,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Price
                    OutlinedTextField(
                        value = price,
                        onValueChange = { price = it.filter { char -> char.isDigit() } },
                        label = { Text("Harga") },
                        placeholder = { Text("Masukkan harga tiket") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Money,
                                contentDescription = "Price"
                            )
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Start Date
                    OutlinedTextField(
                        value = DateFormatter.formatDateTime(startDate),
                        onValueChange = { },
                        label = { Text("Tanggal Mulai Event") },
                        placeholder = { Text("Pilih tanggal dan waktu") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.CalendarToday,
                                contentDescription = "Start Date"
                            )
                        },
                        readOnly = true,
                        enabled = false,
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            disabledTextColor = MaterialTheme.colorScheme.onSurface,
                            disabledBorderColor = MaterialTheme.colorScheme.outline,
                            disabledLeadingIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            disabledPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showDateTimePicker { startDate = it } }
                    )

                    // End Date
                    OutlinedTextField(
                        value = DateFormatter.formatDateTime(endDate),
                        onValueChange = { },
                        label = { Text("Tanggal Selesai Event") },
                        placeholder = { Text("Pilih tanggal dan waktu") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.CalendarToday,
                                contentDescription = "End Date"
                            )
                        },
                        readOnly = true,
                        enabled = false,
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            disabledTextColor = MaterialTheme.colorScheme.onSurface,
                            disabledBorderColor = MaterialTheme.colorScheme.outline,
                            disabledLeadingIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            disabledPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showDateTimePicker { endDate = it } }
                    )

                    // Sale Start Date
                    OutlinedTextField(
                        value = DateFormatter.formatDateTime(saleStartDate),
                        onValueChange = { },
                        label = { Text("Tanggal Mulai Penjualan") },
                        placeholder = { Text("Pilih tanggal dan waktu") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.ShoppingCart,
                                contentDescription = "Sale Start Date"
                            )
                        },
                        readOnly = true,
                        enabled = false,
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            disabledTextColor = MaterialTheme.colorScheme.onSurface,
                            disabledBorderColor = MaterialTheme.colorScheme.outline,
                            disabledLeadingIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            disabledPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showDateTimePicker { saleStartDate = it } }
                    )

                    // Sale End Date
                    OutlinedTextField(
                        value = DateFormatter.formatDateTime(saleEndDate),
                        onValueChange = { },
                        label = { Text("Tanggal Selesai Penjualan") },
                        placeholder = { Text("Pilih tanggal dan waktu") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.ShoppingCart,
                                contentDescription = "Sale End Date"
                            )
                        },
                        readOnly = true,
                        enabled = false,
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            disabledTextColor = MaterialTheme.colorScheme.onSurface,
                            disabledBorderColor = MaterialTheme.colorScheme.outline,
                            disabledLeadingIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            disabledPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showDateTimePicker { saleEndDate = it } }
                    )

                    // Location
                    OutlinedTextField(
                        value = location,
                        onValueChange = { location = it },
                        label = { Text("Lokasi") },
                        placeholder = { Text("Masukkan lokasi event") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = "Location"
                            )
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Category Dropdown
                    ExposedDropdownMenuBox(
                        expanded = categoryExpanded,
                        onExpandedChange = { categoryExpanded = !categoryExpanded }
                    ) {
                        OutlinedTextField(
                            value = selectedCategory?.category ?: "",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Kategori") },
                            placeholder = { Text("Pilih kategori") },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Category,
                                    contentDescription = "Category"
                                )
                            },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryExpanded)
                            },
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                unfocusedBorderColor = MaterialTheme.colorScheme.outline
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor()
                        )

                        ExposedDropdownMenu(
                            expanded = categoryExpanded,
                            onDismissRequest = { categoryExpanded = false }
                        ) {
                            val categories = (categoriesState as? Resource.Success)?.data ?: emptyList()
                            categories.forEach { category ->
                                DropdownMenuItem(
                                    text = { Text(category.category) },
                                    onClick = {
                                        selectedCategory = category
                                        categoryExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    Text(
                        text = "Banner Event",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .clickable{
                                singlePhotoPickLauncher.launch(
                                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                )
                            },
                        contentAlignment = Alignment.Center
                    ){
                        if (selectedImageUri != null){
                            AsyncImage(
                                model = {selectedImageUri},
                                contentDescription = null,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                            IconButton(
                                onClick = {selectedImageUri = null},
                                modifier = Modifier.align(Alignment.TopEnd)
                                    .padding(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Delete Image",
                                    tint = MaterialTheme.colorScheme.error
                                )
                            }
                        }else if (existingImageUrl.isNotEmpty()) {
                            AsyncImage(
                                model = existingImageUrl,
                                contentDescription = null,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(8.dp),
                                contentAlignment = Alignment.BottomCenter
                            ){
                                AssistChip(
                                    onClick = {
                                        singlePhotoPickLauncher.launch(
                                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                        )
                                        existingImageUrl
                                    },
                                    label = { Text("Ganti Gambar") },
                                    leadingIcon = { Icon(Icons.Default.Add, null) }
                                )
                            }
                        }else{
                            OutlinedButton(
                                onClick = {
                                    singlePhotoPickLauncher.launch(
                                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                    )
                                }
                            ) {
                                Text(text = "Pilih Gambar")
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Submit Button
                    Button(
                        onClick = {
                            when {
                                nama.isBlank() -> {
                                    Toast.makeText(context, "Nama event harus diisi", Toast.LENGTH_SHORT).show()
                                }
                                description.isBlank() -> {
                                    Toast.makeText(context, "Deskripsi harus diisi", Toast.LENGTH_SHORT).show()
                                }
                                price.isBlank() -> {
                                    Toast.makeText(context, "Harga harus diisi", Toast.LENGTH_SHORT).show()
                                }
                                startDate.isBlank() -> {
                                    Toast.makeText(context, "Tanggal mulai harus diisi", Toast.LENGTH_SHORT).show()
                                }
                                endDate.isBlank() -> {
                                    Toast.makeText(context, "Tanggal selesai harus diisi", Toast.LENGTH_SHORT).show()
                                }
                                saleStartDate.isBlank() -> {
                                    Toast.makeText(context, "Tanggal mulai penjualan harus diisi", Toast.LENGTH_SHORT).show()
                                }
                                saleEndDate.isBlank() -> {
                                    Toast.makeText(context, "Tanggal selesai penjualan harus diisi", Toast.LENGTH_SHORT).show()
                                }
                                location.isBlank() -> {
                                    Toast.makeText(context, "Lokasi harus diisi", Toast.LENGTH_SHORT).show()
                                }
                                selectedCategory == null -> {
                                    Toast.makeText(context, "Pilih kategori", Toast.LENGTH_SHORT).show()
                                }
                                else -> {
                                    eventViewModel.editEvents(
                                        slug = slug,
                                        nama = nama,
                                        description = description,
                                        startDate = startDate,
                                        endDate = endDate,
                                        saleStartDate = saleStartDate,
                                        saleEndDate = saleEndDate,
                                        price = price.toIntOrNull() ?: 0,
                                        location = location,
                                        categoryId = selectedCategory?.id ?: 0,
                                        imageUri = selectedImageUri,
                                        context = context
                                    )
                                }
                            }
                        },
                        enabled = editState !is Resource.Loading,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                    ) {
                        if (editState is Resource.Loading) {
                            CircularProgressIndicator(
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(24.dp)
                            )
                        } else {
                            Text(
                                text = "Perbarui Event",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
            is Resource.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = eventDetailState?.message ?: "Terjadi kesalahan",
                            color = MaterialTheme.colorScheme.error
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = { eventViewModel.getEventsBySlug(slug) }) {
                            Text("Coba Lagi")
                        }
                    }
                }
            }
            else -> {}
        }
    }
}
