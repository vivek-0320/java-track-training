import { isInCart } from "./cart.js";

const productList = document.querySelector("#productList");

function updateCartButtons() {
  productList.querySelectorAll("button[data-product-id]").forEach((button) => {
    button.textContent = isInCart(button.dataset.productId) ? "Show Cart" : "Add to Cart";
  });
}

document.addEventListener("cart:change", updateCartButtons);

export function showLoading(isLoading) {
  document.querySelector("#loading").classList.toggle("d-none", !isLoading);
}
export function showMessage(message, type = "danger") {
  const status = document.querySelector("#status ");
  status.textContent = message;
  status.className = `alert alert-${type}`;
}
export function clearMessage() {
  const status = document.querySelector("#status");
  status.textContent = " ";
  status.className = "a1ert d-none";
}
export function renderProducts(products) {
  productList.innerHTML = "";
  if (products.length === 0) {
    productList.innerHTML =
      '<p class="text-secondary" > No products found </p>';
    return;
  }
  products.forEach((p) => {
    const column = document.createElement("div");
    column.className = "col-12 col-sm-6 col-lg-4 col-xl-3";

    const card = document.createElement("article");
    card.className = "card product-card border-0 shadow-sm";

    const image = document.createElement("img");
    image.src = p.image;
    image.className = "card-img-top product-image";
    image.loading = "lazy";
    image.alt = p.title;
    image.onerror = () => {
      image.alt = "product image not available";
      image.src = "";
    };

    const body = document.createElement("div");
    body.className = "card-body d-flex flex-column";

    const category = document.createElement("small");
    category.className = "text-secondary text-capitalize mb-2";
    category.textContent = p.category;

    const title = document.createElement("h2");
    title.className = "h6 product-title";
    title.textContent = p.title;

    const price = document.createElement("p");
    price.className = "fw-bold fs-5 mb-3";
    price.textContent = `$${p.price.toFixed(2)}`;

    const button = document.createElement("button");
    button.type = "button";
    button.className = "btn btn-primary mt-auto";
    button.textContent = isInCart(p.id) ? "Show Cart" : "Add to Cart";
    button.dataset.productId = p.id;
    button.addEventListener("click", () => {
      if (isInCart(p.id)) {
        document.querySelector("#showCart").click();
      } else {
        document.dispatchEvent(new CustomEvent("cart:add", { detail: p }));
      }
    });

    body.append(category, title, price, button);
    card.append(image, body);
    column.append(card);
    productList.append(column);
  });
}
