const items = new Map();
const cartItems = document.querySelector("#cartItems");
const cartCount = document.querySelector("#cartCount");
const cartTotal = document.querySelector("#cartTotal");

export function isInCart(productId) {
  return items.has(String(productId));
}

function renderCart() {
  cartItems.replaceChildren();
  let count = 0;
  let total = 0;

  if (items.size === 0) {
    const empty = document.createElement("p");
    empty.className = "text-secondary";
    empty.textContent = "Your cart is empty.";
    cartItems.append(empty);
  }

  for (const [id, item] of items) {
    count += item.quantity;
    total += item.product.price * item.quantity;

    const row = document.createElement("div");
    row.className = "border-bottom py-3";

    const title = document.createElement("h3");
    title.className = "h6";
    title.textContent = item.product.title;

    const details = document.createElement("p");
    details.className = "mb-2";
    details.textContent = `${item.quantity} × $${item.product.price.toFixed(2)} = $${(item.product.price * item.quantity).toFixed(2)}`;

    const controls = document.createElement("div");
    controls.className = "d-flex align-items-center gap-2 mb-2";

    const decrease = document.createElement("button");
    decrease.className = "btn btn-sm btn-outline-secondary";
    decrease.textContent = "-";
    decrease.disabled = item.quantity === 1;
    decrease.addEventListener("click", () => {
      item.quantity -= 1;
      renderCart();
    });

    const quantity = document.createElement("span");
    quantity.textContent = item.quantity;

    const increase = document.createElement("button");
    increase.className = "btn btn-sm btn-outline-secondary";
    increase.textContent = "+";
    increase.addEventListener("click", () => {
      item.quantity += 1;
      renderCart();
    });

    controls.append(decrease, quantity, increase);

    const remove = document.createElement("button");
    remove.className = "btn btn-sm btn-outline-danger";
    remove.textContent = "Remove";
    remove.addEventListener("click", () => {
      items.delete(id);
      renderCart();
    });

    row.append(title, details, controls, remove);
    cartItems.append(row);
  }

  cartCount.textContent = count;
  cartTotal.textContent = `$${total.toFixed(2)}`;
  document.dispatchEvent(new CustomEvent("cart:change"));
}

document.addEventListener("cart:add", (event) => {
  const product = event.detail;
  const id = String(product.id);
  const existing = items.get(id);
  if (existing) {
    existing.quantity += 1;
  } else {
    items.set(id, { product, quantity: 1 });
  }
  renderCart();
});

renderCart();