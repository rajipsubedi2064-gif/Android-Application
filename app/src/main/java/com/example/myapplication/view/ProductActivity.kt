package com.example.myapplication.view

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.ProductModel
import com.example.myapplication.repository.ProductRepo
import com.example.myapplication.repository.ProductRepoImpl
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.viewmodel.ProductViewModel

class HomeScreenActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                HomeScreenBody()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreenBody() {
    val context = LocalContext.current
    val isInspectionMode = LocalInspectionMode.current
    var selectedIndex by remember { mutableStateOf(1) } // 1 for Products
    var showAddDialog by remember { mutableStateOf(false) }

    var addProductName by remember { mutableStateOf("") }
    var addProductPrice by remember { mutableStateOf("") }
    var addProductDesc by remember { mutableStateOf("") }

    var showEditDialog by remember { mutableStateOf(false) }
    var editingProductId by remember { mutableStateOf("") }
    var editProductName by remember { mutableStateOf("") }
    var editProductPrice by remember { mutableStateOf("") }
    var editProductDesc by remember { mutableStateOf("") }

    val productViewModel = remember {
        ProductViewModel(
            repo = if (isInspectionMode) {
                object : ProductRepo {
                    override fun addProduct(product: ProductModel, callback: (Boolean, String) -> Unit) {}
                    override fun getProductById(productId: String, callback: (Boolean, String, ProductModel?) -> Unit) {}
                    override fun getAllProducts(callback: (Boolean, String, List<ProductModel>?) -> Unit) {
                        callback(true, "Success", listOf(ProductModel("1", "Calculus Textbook", "Mathematics 101 textbook", 45.50)))
                    }
                    override fun updateProduct(productId: String, product: ProductModel, callback: (Boolean, String) -> Unit) {}
                    override fun deleteProduct(productId: String, callback: (Boolean, String) -> Unit) {}
                }
            } else {
                ProductRepoImpl()
            }
        )
    }

    LaunchedEffect(Unit) {
        if (!isInspectionMode) {
            productViewModel.getAllProducts { _, _, _ -> }
        }
    }

    val allProducts = productViewModel.allProducts.observeAsState(
        initial = if (isInspectionMode) listOf(ProductModel("1", "Calculus Textbook", "Mathematics 101 textbook", 45.50)) else emptyList()
    )
    val loading = productViewModel.loading.observeAsState(initial = false)

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Blue,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                ),
                title = {
                    Text(
                        "Product Dashboard",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {
                        val activity = context as? Activity
                        activity?.finish()
                    }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        val intent = Intent(context, ProfileActivity::class.java)
                        context.startActivity(intent)
                    }) {
                        Icon(Icons.Default.Person, contentDescription = "Profile")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home") },
                    selected = selectedIndex == 0,
                    onClick = {
                        selectedIndex = 0
                        val intent = Intent(context, DashboardActivity::class.java)
                        context.startActivity(intent)
                    }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = "Products") },
                    label = { Text("Products") },
                    selected = selectedIndex == 1,
                    onClick = { selectedIndex = 1 }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                    label = { Text("Profile") },
                    selected = selectedIndex == 2,
                    onClick = {
                        selectedIndex = 2
                        val intent = Intent(context, ProfileActivity::class.java)
                        context.startActivity(intent)
                    }
                )
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = Color.Blue,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Product")
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8FAFC))
                .padding(paddingValues = innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Stored Products",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E293B)
                )
                Spacer(modifier = Modifier.height(12.dp))

                val products = allProducts.value ?: emptyList()
                if (products.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No products added yet.\nTap '+' to add one!",
                            color = Color.Gray,
                            fontSize = 16.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        items(products) { product ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                elevation = CardDefaults.cardElevation(2.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = product.name,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 16.sp,
                                            color = Color(0xFF1E293B)
                                        )
                                        Text(
                                            text = "$${product.price}",
                                            fontWeight = FontWeight.Medium,
                                            fontSize = 14.sp,
                                            color = Color.Blue
                                        )
                                        if (product.description.isNotBlank()) {
                                            Text(
                                                text = product.description,
                                                fontSize = 12.sp,
                                                color = Color.Gray
                                            )
                                        }
                                    }

                                    Row {
                                        IconButton(onClick = {
                                            editingProductId = product.id
                                            editProductName = product.name
                                            editProductPrice = product.price.toString()
                                            editProductDesc = product.description
                                            showEditDialog = true
                                        }) {
                                            Icon(Icons.Default.Edit, contentDescription = "Edit", tint = Color.DarkGray)
                                        }
                                        IconButton(onClick = {
                                            productViewModel.deleteProduct(product.id) { success, msg ->
                                                Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                                                if (success && !isInspectionMode) {
                                                    productViewModel.getAllProducts { _, _, _ -> }
                                                }
                                            }
                                        }) {
                                            Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (loading.value == true) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }

    // Add Product Dialog
    if (showAddDialog) {
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("Add New Product", fontWeight = FontWeight.Bold) },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = addProductName,
                        onValueChange = { addProductName = it },
                        label = { Text("Product Name") },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = addProductPrice,
                        onValueChange = { addProductPrice = it },
                        label = { Text("Price ($)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = addProductDesc,
                        onValueChange = { addProductDesc = it },
                        label = { Text("Description") },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (addProductName.isBlank() || addProductPrice.isBlank()) {
                            Toast.makeText(context, "Please enter name and price", Toast.LENGTH_SHORT).show()
                            return@Button
                        }
                        val priceVal = addProductPrice.toDoubleOrNull() ?: 0.0
                        val newProduct = ProductModel(
                            name = addProductName,
                            price = priceVal,
                            description = addProductDesc
                        )
                        productViewModel.addProduct(newProduct) { success, msg ->
                            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                            if (success) {
                                showAddDialog = false
                                addProductName = ""
                                addProductPrice = ""
                                addProductDesc = ""
                                if (!isInspectionMode) {
                                    productViewModel.getAllProducts { _, _, _ -> }
                                }
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
                ) {
                    Text("Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    // Edit Product Dialog
    if (showEditDialog) {
        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = { Text("Edit Product", fontWeight = FontWeight.Bold) },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = editProductName,
                        onValueChange = { editProductName = it },
                        label = { Text("Product Name") },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = editProductPrice,
                        onValueChange = { editProductPrice = it },
                        label = { Text("Price ($)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = editProductDesc,
                        onValueChange = { editProductDesc = it },
                        label = { Text("Description") },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (editProductName.isBlank() || editProductPrice.isBlank()) {
                            Toast.makeText(context, "Please enter name and price", Toast.LENGTH_SHORT).show()
                            return@Button
                        }
                        val priceVal = editProductPrice.toDoubleOrNull() ?: 0.0
                        val updatedProduct = ProductModel(
                            id = editingProductId,
                            name = editProductName,
                            price = priceVal,
                            description = editProductDesc
                        )
                        productViewModel.updateProduct(editingProductId, updatedProduct) { success, msg ->
                            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                            if (success) {
                                showEditDialog = false
                                if (!isInspectionMode) {
                                    productViewModel.getAllProducts { _, _, _ -> }
                                }
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
                ) {
                    Text("Update")
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    MyApplicationTheme {
        HomeScreenBody()
    }
}