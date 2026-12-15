
const API = "http://localhost:3000/api";
const from = document.getElementById("from");
const to = document.getElementById("to");
const out = document.getElementById("output");
const adBanner = document.getElementById("ad-banner");
const adText = document.getElementById("ad-text");
const planStatus = document.getElementById("plan-status");
const btnPremium = document.getElementById("btn-premium");
const btnFree = document.getElementById("btn-free");

let isPremiumMode = new URLSearchParams(window.location.search).get("premium") === "true";

function updatePlanUI() {
  if (isPremiumMode) {
    planStatus.innerHTML = 'Mode actuel : <strong class="premium-badge">ElfCloud+ Premium ✨</strong> (Bouclier Upside Down actif)';
    adBanner.classList.add("hidden");
    document.body.classList.remove("upside-down");
  } else {
    planStatus.innerHTML = "Mode actuel : <strong>Gratuit</strong> (lent, avec pubs &amp; risques d'interférences)";
  }
}

btnPremium.onclick = () => {
  isPremiumMode = true;
  document.cookie = "premium=true; path=/";
  updatePlanUI();
};

btnFree.onclick = () => {
  isPremiumMode = false;
  document.cookie = "premium=false; path=/";
  updatePlanUI();
};

updatePlanUI();

fetch(`${API}/locations`)
  .then(r => r.json())
  .then(locs => {
    locs.forEach(l => {
      from.add(new Option(l, l));
      to.add(new Option(l, l));
    });
  });

document.getElementById("compute").onclick = async () => {
  out.textContent = "Calcul en cours…";
  const headers = { "Content-Type": "application/json" };
  if (isPremiumMode) {
    headers["x-elf-premium"] = "true";
  }

  const res = await fetch(`${API}/route`, {
    method: "POST",
    headers,
    credentials: "include",
    body: JSON.stringify({ from: from.value, to: to.value })
  });
  const data = await res.json();
  out.textContent = JSON.stringify(data, null, 2);

  if (data.upsideDownInterference) {
    document.body.classList.add("upside-down");
  } else {
    document.body.classList.remove("upside-down");
  }

  if (data.ad) {
    adText.textContent = data.ad;
    adBanner.classList.remove("hidden");
  } else {
    adBanner.classList.add("hidden");
  }
};
