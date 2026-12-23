export function addToHistory(history, city) {
  const name = String(city || "").trim();

  if (!name) {
    return history;
  }

  return [...history, name];
}

export function getHistory(history) {
  return [...history];
}

export function clearHistory() {
  return [];
}
