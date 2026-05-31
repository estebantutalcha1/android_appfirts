package com.example.ejemplo1

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

data class Product(val name: String, val price: String, val stock: String)

@Composable
fun AseoScreen(navController: NavController) {
    val products = listOf(
        Product("Detergente", "$15.000", "20"),
        Product("Jabón Líquido", "$8.500", "50"),
        Product("Cloro", "$4.000", "30"),
        Product("Esponjas", "$2.500", "100")
    )
    CategoryBaseScreen(navController, stringResource(R.string.cat_aseo), products)
}

@Composable
fun PapasScreen(navController: NavController) {
    val products = listOf(
        Product("Papas Naturales", "$3.500", "40"),
        Product("Papas de Limón", "$3.500", "35"),
        Product("Papas de Pollo", "$3.500", "25"),
        Product("Papas Picantes", "$3.800", "15")
    )
    CategoryBaseScreen(navController, stringResource(R.string.cat_papas), products)
}

@Composable
fun GaseosasScreen(navController: NavController) {
    val products = listOf(
        Product("Coca-Cola 1.5L", "$6.000", "60"),
        Product("Pepsi 1.5L", "$5.500", "45"),
        Product("Postobón Manzana", "$5.000", "50"),
        Product("Sprite 1.5L", "$5.800", "30")
    )
    CategoryBaseScreen(navController, stringResource(R.string.cat_gaseosas), products)
}

@Composable
fun ZenuScreen(navController: NavController) {
    val products = listOf(
        Product("Salchichas Zenú", "$12.000", "25"),
        Product("Jamón de Cerdo", "$18.500", "20"),
        Product("Mortadela", "$9.000", "30"),
        Product("Chorizo Antioqueño", "$15.000", "15")
    )
    CategoryBaseScreen(navController, stringResource(R.string.cat_zenu), products, logoResId = R.drawable.zenu)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryBaseScreen(
    navController: NavController,
    title: String,
    products: List<Product>,
    logoResId: Int? = null
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (logoResId != null) {
                            Image(
                                painter = painterResource(id = logoResId),
                                contentDescription = null,
                                modifier = Modifier
                                    .size(40.dp)
                                    .padding(end = 8.dp)
                            )
                        }
                        Text(title)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.available_products),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(16.dp))

            ProductTable(products)

            Spacer(modifier = Modifier.height(24.dp))

            Button(onClick = { navController.popBackStack() }) {
                Text(stringResource(R.string.back_button))
            }
        }
    }
}

@Composable
fun ProductTable(products: List<Product>) {
    Column(modifier = Modifier.border(1.dp, Color.Gray)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.LightGray)
                .padding(8.dp)
        ) {
            TableCell(text = stringResource(R.string.header_product), weight = 0.5f, isHeader = true)
            TableCell(text = stringResource(R.string.header_price), weight = 0.3f, isHeader = true)
            TableCell(text = stringResource(R.string.header_stock), weight = 0.2f, isHeader = true)
        }

        LazyColumn {
            items(products) { product ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    TableCell(text = product.name, weight = 0.5f)
                    TableCell(text = product.price, weight = 0.3f)
                    TableCell(text = product.stock, weight = 0.2f)
                }
                HorizontalDivider(color = Color.LightGray, thickness = 1.dp)
            }
        }
    }
}

@Composable
fun RowScope.TableCell(text: String, weight: Float, isHeader: Boolean = false) {
    Text(
        text = text,
        modifier = Modifier
            .weight(weight)
            .padding(4.dp),
        color = Color.Black,
        fontWeight = if (isHeader) FontWeight.Bold else FontWeight.Normal,
        style = MaterialTheme.typography.bodyMedium
    )
}