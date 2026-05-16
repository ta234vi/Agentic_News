from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware
from pydantic import BaseModel
from transformers import pipeline
import re

app = FastAPI()

# CORS
app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_methods=["*"],
    allow_headers=["*"],
)

# AI Model
generator = pipeline(
    "text-generation",
    model="distilgpt2"
)

class NewsRequest(BaseModel):
    text: str

@app.get("/")
def home():
    return {"message": "AI Summary API Running"}

@app.post("/summarize")
def summarize(news: NewsRequest):

    if not news.text or news.text.strip() == "":
        return {
            "summary": "No news text provided."
        }

    # Better prompt
    prompt = f"""
Summarize this news in 2 short complete sentences using simple language.

News:
{news.text}

Summary:
"""

    result = generator(
        prompt,
        max_new_tokens=60,
        do_sample=True,
        temperature=0.7,
        top_k=50,
        top_p=0.95,
        pad_token_id=50256
    )

    generated_text = result[0]["generated_text"]

    # Extract summary only
    summary = generated_text.split("Summary:")[-1].strip()

    # Remove weird line breaks
    summary = summary.replace("\n", " ")

    # Remove repeated spaces
    summary = re.sub(r"\s+", " ", summary)

    # Stop after 2 sentences
    sentences = re.split(r'(?<=[.!?]) +', summary)

    clean_summary = " ".join(sentences[:2])

    # If no punctuation exists
    if not clean_summary.endswith((".", "!", "?")):
        clean_summary += "."

    return {
        "summary": clean_summary
    }

#uvicorn app:app --reload --port 8001