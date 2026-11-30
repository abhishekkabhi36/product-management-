
const API_URL = "/api/v1/products";

// Load all products
async function loadProducts() {
    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Failed to load products");
        }

        const products = await response.json();
        const table = document.getElementById("productTable");

        table.innerHTML = "";

        products.forEach(product => {
            const row = document.createElement("tr");

            row.innerHTML = `
                <td>${product.productId}</td>
                <td>${product.productName}</td>
                <td>${product.category}</td>
                <td>₹${product.price}</td>
                <td>${product.quantity}</td>
                <td>
                    <button onclick="editProduct(${product.productId})">
                        Edit
                    </button>

                    <button onclick="deleteProduct(${product.productId})"
                            style="background:#dc2626">
                        Delete
                    </button>
                </td>
            `;

            table.appendChild(row);
        });

    } catch (error) {
        alert(error.message);
    }
}

// Add a new product
document.getElementById("productForm")
    .addEventListener("submit", async function(event) {

    event.preventDefault();

    const product = {
        productName: document.getElementById("productName").value,
        category: document.getElementById("category").value,
        price: Number(document.getElementById("price").value),
        quantity: Number(document.getElementById("quantity").value)
    };

    try {
        const response = await fetch(API_URL, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(product)
        });

        if (!response.ok) {
            throw new Error("Unable to add product");
        }

        alert("Product added successfully!");

        document.getElementById("productForm").reset();

        loadProducts();

    } catch (error) {
        alert(error.message);
    }
});

// Edit product
async function editProduct(id) {

    try {
        const response = await fetch(`${API_URL}/${id}`);

        if (!response.ok) {
            throw new Error("Product not found");
        }

        const product = await response.json();

        const newName = prompt("Enter Product Name:", product.productName);
        if (newName === null) return;

        const newCategory = prompt("Enter Category:", product.category);
        if (newCategory === null) return;

        const newPrice = prompt("Enter Price:", product.price);
        if (newPrice === null) return;

        const newQuantity = prompt("Enter Quantity:", product.quantity);
        if (newQuantity === null) return;

        const updatedProduct = {
            productName: newName.trim(),
            category: newCategory.trim(),
            price: Number(newPrice),
            quantity: Number(newQuantity)
        };

        if (
            !updatedProduct.productName ||
            !updatedProduct.category ||
            !Number.isFinite(updatedProduct.price) ||
            updatedProduct.price <= 0 ||
            !Number.isInteger(updatedProduct.quantity) ||
            updatedProduct.quantity < 0
        ) {
            alert("Please enter valid product details.");
            return;
        }

        const updateResponse = await fetch(`${API_URL}/${id}`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(updatedProduct)
        });

        if (!updateResponse.ok) {
            throw new Error("Unable to update product");
        }

        alert("Product updated successfully!");

        loadProducts();

    } catch (error) {
        alert(error.message);
    }
}

// Delete product
async function deleteProduct(id) {

    if (!confirm("Are you sure you want to delete this product?")) {
        return;
    }

    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Unable to delete product");
        }

        alert("Product deleted successfully!");

        loadProducts();

    } catch (error) {
        alert(error.message);
    }
}

// Load products when page opens
loadProducts();
