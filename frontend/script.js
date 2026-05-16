const NEWS_URL = "http://localhost:8080/news";
const AI_URL = "http://localhost:8001/summarize";

window.onload = () => { fetchNews("all"); };

async function fetchNews(category) {
    const loading = document.getElementById("loading");
    const container = document.getElementById("news-container");
    loading.classList.remove("hidden");
    container.innerHTML = "";

    try {
        let url = category === "all" ? NEWS_URL : `${NEWS_URL}/${category}`;
        const response = await fetch(url);
        const news = await response.json();
        loading.classList.add("hidden");

        if (news.length === 0) {
            container.innerHTML = `<div class="no-news">No news available 😢</div>`;
            return;
        }

        news.forEach(article => {
            const card = document.createElement("div");
            card.className = "news-card";
            card.innerHTML = `
                <div class="news-content">
                    <div class="category-tag">${article.category || "General"}</div>
                    <h2 class="news-title">${article.title}</h2>
                    <p class="news-desc">${article.description || "No description available."}</p>
                    <div class="button-group">
                        <a href="${article.url}" target="_blank" class="article-btn read-btn">📖 FULL ARTICLE</a>
                        <button class="article-btn summary-btn" onclick="generateSummary(this)">
                            ✨ GENERATE SUMMARY
                            <span class="ai-label">EASY ENGLISH</span>
                        </button>
                    </div>
                    <div class="summary-box hidden"></div>
                </div>
            `;
            container.appendChild(card);
        });
    } catch (error) {
        loading.classList.add("hidden");
        container.innerHTML = `<div class="no-news">Failed to fetch news ❌</div>`;
    }
}

async function generateSummary(button) {
    const newsContent = button.closest(".news-content");
    const summaryBox = newsContent.querySelector(".summary-box");
    const description = newsContent.querySelector(".news-desc");

    // Toggle logic
    if (!summaryBox.classList.contains("hidden")) {
        summaryBox.classList.add("hidden");
        description.style.display = "block"; // Show original text again
        button.innerHTML = `✨ GENERATE SUMMARY <span class="ai-label">EASY ENGLISH</span>`;
        return;
    }

    // Prepare UI for loading
    summaryBox.classList.remove("hidden");
    summaryBox.innerHTML = "Generating AI Summary... ⏳";
    button.innerHTML = `❌ HIDE SUMMARY <span class="ai-label">EASY ENGLISH</span>`;

    try {
        const response = await fetch(AI_URL, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ text: description.innerText })
        });

        const data = await response.json();
        
        // Hide original description and show summary
        description.style.display = "none";
        summaryBox.innerHTML = `<strong>📝 AI Summary:</strong><br><br>${data.summary}`;
    } catch (error) {
        console.error("AI Error:", error);
        summaryBox.innerHTML = "Failed to generate summary ❌";
    }
}