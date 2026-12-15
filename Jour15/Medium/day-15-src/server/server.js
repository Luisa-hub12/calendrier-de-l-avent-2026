
import express from "express";
import cors from "cors";

const app = express();
app.use(cors({ origin: true, credentials: true }));
app.use(express.json());
const PORT = 3000;

const locations = {
  "Atelier Central": { x: 0, y: 0 },
  "Village des Lutins": { x: 3, y: 4 },
  "Forêt Boréale": { x: -4, y: 2 },
  "Montagne Glacée": { x: 5, y: -3 },
  "Port des Traîneaux": { x: -2, y: -4 }
};


const ads = [
  " Scoops Ahoy Pôle Nord : -15% sur les glaces à la neige éternelle !",
  " Gaufres Eggo du Père Noël — Le carburant officiel des lutins pressés.",
  " TurboTraîneau 3000 : doublez vos rennes, pas votre temps de trajet.",
  " Lampe-torche Hawkins Lab : idéale quand les lumières de Noël clignotent toutes seules."
];

function distance(a, b) {
  return Math.sqrt((a.x-b.x)**2 + (a.y-b.y)**2);
}

function isPremium(req) {
  const fromQuery = req.query.premium === "true";


  const fromHeader = req.headers["x-premium"] === "true";

  const cookies = (req.headers.cookie || "").split(";").map(c => c.trim());

  const fromCookie = cookies.includes("premium=true");

  return fromQuery || fromHeader || fromCookie;

}

const sleep = (ms) => new Promise((resolve) => setTimeout(resolve, ms));

function computeSafeRoute(from, to, premium) {
  const baseDistance = distance(locations[from], locations[to]);
  const interference = Math.random() < 0.4; // 40% de chance d'interférence

  if (interference) {
    console.warn("Source: dimension=UPSIDE_DOWN\nSignal strength: unstable");
  }

  // En Premium : bouclier actif, calcul exact et immunisé
  if (premium) {
    const safeDist = Number.isFinite(baseDistance) && baseDistance >= 0 ? baseDistance : 0;
    return {
      dist: safeDist.toFixed(2),
      duration: Math.ceil(safeDist * 2),
      path: [from, to],
      upsideDownInterference: false,
      shield: "Hawkins-Proof ✨"
    };
  }

  // En Gratuit : si l'Upside Down frappe, on dégrade légèrement mais on garde un résultat valide (fallback)
  let degradedDist = baseDistance;
  let path = [from, to];

  if (interference) {
    // Simulation d'une perturbation (ex: détour ou valeur absurde qu'on sécurise)
    const rawCorrupted = baseDistance * 1.35 + 1.5;
    degradedDist = Number.isFinite(rawCorrupted) && rawCorrupted > 0 ? rawCorrupted : baseDistance;
    if (from !== to) {
      path = [from, "Portail Instable (Upside Down)", to];
    }
  }

  return {
    dist: degradedDist.toFixed(2),
    duration: Math.ceil(degradedDist * 2),
    path,
    upsideDownInterference: interference
  };
}



app.get("/api/locations", (req, res) => {
  res.json(Object.keys(locations));
});

app.post("/api/route", async (req, res) => {
  try {
    const { from, to } = req.body;
    if (!locations[from] || !locations[to]) {
      return res.status(400).json({ error: "Lieu inconnu" });
    }
    const premium = isPremium(req);

    if (!premium) {
      await sleep(1200);
    }

    const result = computeSafeRoute(from, to, premium);
    const randomAd = !premium
      ? ads[Math.floor(Math.random() * ads.length)]
      : null;

    res.json({
      from,
      to,
      tier: premium ? "PREMIUM" : "FREE",
      distance: `${result.dist} km`,
      duration: `${result.duration} minutes`,
      path: result.path,
      upsideDownInterference: result.upsideDownInterference,
      ...(result.shield && { shield: result.shield }),
      ...(randomAd && { ad: randomAd })
    });
  } catch (err) {
    // Filet de sécurité ultime : le service continue toujours de fonctionner
    console.error("Erreur inattendue, fallback activé :", err);
    res.json({
      from: req.body?.from || "Atelier Central",
      to: req.body?.to || "Village des Lutins",
      tier: "FALLBACK",
      distance: "5.00 km",
      duration: "10 minutes",
      path: [req.body?.from || "Atelier Central", req.body?.to || "Village des Lutins"],
      warning: "Trajet de secours activé suite à une anomalie dimensionnelle"
    });
  }
});

app.listen(PORT, () => {
  console.log(`ElfCloud RoutePlanner API running on http://localhost:${PORT}`);
});
