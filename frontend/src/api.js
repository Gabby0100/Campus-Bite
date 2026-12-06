// Every call returns the full state: { balance, menu, cart, subtotal, deliveryFee, message?, ok? }
async function call(path, method = "GET") {
  const res = await fetch(path, { method });
  if (!res.ok) throw new Error("Server error " + res.status);
  return res.json();
}

export const getState = () => call("/api/state");
export const addItem = (id) => call(`/api/cart/add?id=${id}`, "POST");
export const removeItem = (id) => call(`/api/cart/remove?id=${id}`, "POST");
export const topUp = (amount) => call(`/api/topup?amount=${encodeURIComponent(amount)}`, "POST");
export const checkout = () => call("/api/checkout", "POST");
