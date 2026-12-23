package main

import (
	"encoding/json"
	"log"
	"net/http"
	"os"
	"time"
)

type Video struct {
	ID          string    `json:"id"`
	Creator     string    `json:"creator"`
	Caption     string    `json:"caption"`
	VideoURL    string    `json:"videoUrl"`
	PublishedAt time.Time `json:"publishedAt"`
}

func main() {
	mux := http.NewServeMux()
	mux.HandleFunc("/health", func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		_ = json.NewEncoder(w).Encode(map[string]string{"status": "ok", "service": "tiktokcreeper-api"})
	})
	mux.HandleFunc("/v1/feed", func(w http.ResponseWriter, r *http.Request) {
		if r.Method != http.MethodGet {
			http.Error(w, "method not allowed", http.StatusMethodNotAllowed)
			return
		}
		w.Header().Set("Content-Type", "application/json")
		w.Header().Set("Cache-Control", "no-store")
		_ = json.NewEncoder(w).Encode([]Video{})
	})
	addr := os.Getenv("HTTP_ADDR")
	if addr == "" { addr = ":8080" }
	server := &http.Server{Addr: addr, Handler: mux, ReadHeaderTimeout: 5 * time.Second}
	log.Printf("TikTokCreeper API listening on %s", addr)
	log.Fatal(server.ListenAndServe())
}
