
const API = "http://localhost:3000/api";
const from = document.getElementById("from");
const to = document.getElementById("to");
const out = document.getElementById("output");
const adBanner = document.getElementById("ad-banner");
const adText = document.getElementById("ad-text");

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
  const res = await fetch(`${API}/route`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ from: from.value, to: to.value })
  });
  const data = await res.json();
  out.textContent = JSON.stringify(data, null, 2);

  if (data.ad) {
    adText.textContent = data.ad;
    adBanner.classList.remove("hidden");
  } else {
    adBanner.classList.add("hidden");
  }
};
