import { useEffect, useRef, useState } from "react";
import { getState, addItem, removeItem, topUp, checkout } from "./api.js";

const money = (n) =>
  "₦" + Number(n).toLocaleString("en-NG", { minimumFractionDigits: 2, maximumFractionDigits: 2 });

export default function App() {
  const [state, setState] = useState(null);
  const [amount, setAmount] = useState("");
  const [toast, setToast] = useState(null);
  const timer = useRef();

  const show = (message, ok) => {
    setToast({ message, ok });
    clearTimeout(timer.current);
    timer.current = setTimeout(() => setToast(null), 2800);
  };

  // Run an API call, update the UI from the response, and show its message.
  const run = async (fn) => {
    try {
      const s = await fn();
      setState((prev) => ({ ...prev, ...s }));
      if (s.message) show(s.message, s.ok);
    } catch {
      show("Can't reach the server. Is Spring Boot running?", false);
    }
  };

  useEffect(() => { run(getState); }, []);

  if (!state) return <main><p className="empty">Loading…</p>{toast && <Toast t={toast} />}</main>;

  const total = state.subtotal + state.deliveryFee;

  return (
    <main>
      <header>
        <h1>CampusBite</h1>
        <small>{state.studentId}</small>
      </header>

      <section className="wallet">
        <small>Wallet balance</small>
        <b>{money(state.balance)}</b>
      </section>

      <form
        className="topup"
        onSubmit={(e) => { e.preventDefault(); run(() => topUp(amount)); setAmount(""); }}
      >
        <input
          type="number" min="1" step="any" inputMode="decimal"
          placeholder="Amount in ₦" aria-label="Top-up amount"
          value={amount} onChange={(e) => setAmount(e.target.value)}
        />
        <button>Top up</button>
      </form>

      <h2>Menu</h2>
      {state.menu.map((m) => (
        <div className="row" key={m.id}>
          <div>
            <div className="n">{m.name}</div>
            <div className="m">{m.category} · {money(m.price)}</div>
          </div>
          <button onClick={() => run(() => addItem(m.id))}>Add</button>
        </div>
      ))}

      <h2>Your cart</h2>
      {state.cart.length === 0 && <div className="empty">Your cart is empty. Add something from the menu.</div>}
      {state.cart.map((c) => (
        <div className="row" key={c.id}>
          <div>
            <div className="n">{c.name}</div>
            <div className="m">{money(c.price * c.qty)}</div>
          </div>
          <div className="qty">
            <button className="ghost" aria-label={`Remove one ${c.name}`} onClick={() => run(() => removeItem(c.id))}>−</button>
            <b>{c.qty}</b>
            <button className="ghost" aria-label={`Add one ${c.name}`} onClick={() => run(() => addItem(c.id))}>+</button>
          </div>
        </div>
      ))}

      {state.cart.length > 0 && (
        <div className="sum">
          <div><span>Subtotal</span><span>{money(state.subtotal)}</span></div>
          <div><span>Delivery fee</span><span>{money(state.deliveryFee)}</span></div>
          <div className="t"><span>Total due</span><span>{money(total)}</span></div>
          <button onClick={() => run(checkout)}>Pay from wallet</button>
        </div>
      )}

      {toast && <Toast t={toast} />}
    </main>
  );
}

function Toast({ t }) {
  return <div id="toast" className={"show" + (t.ok ? "" : " bad")} role="status" aria-live="polite">{t.message}</div>;
}
