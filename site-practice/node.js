
fetch('https://fakestoreapi.com/products')
    .then(response => response.json())
    .then(data => displayProducts(data));


function displayProducts(products) {
    const list = document.getElementById(`products`)
    products.forEach(product => {
        const productDiv = document.createElement(`div`)
        productDiv.classList.add(`product`)
        productDiv.innerHTML = ``
        productDiv.innerHTML = `
            <img src="${product.image}">
            <h5>${product.title}</h5>
            <h5>${product.price}\$</h5>   
        `
        list.appendChild(productDiv)
    });
    
}