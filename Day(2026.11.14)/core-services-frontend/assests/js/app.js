function btnProductSave() {
    // Implementation for saving product
    let productName = document.getElementById('productName').value;
    // Additional implementation for saving the product
    let productPrice = document.getElementById('productPrice').value;
    let productDescription = document.getElementById('productDescription').value;

    let productData = {
        name: productName,
        price: productPrice,
        description: productDescription
    }
    console.log('Product Data:', productData)
    ;
}

document.getElementById('saveProductBtn').addEventListener('click', btnProductSave);
document.getElementById('saveProductBtn').addEventListener('click', btnProductSave);