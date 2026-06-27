# 🚀 YouTube Tools Web Application

A full-stack web application built with **Spring Boot** that allows users to fetch YouTube video details, thumbnails, and SEO tags using the YouTube Data API.

---

## 📌 Features

* 🎥 Fetch YouTube video details:

  * Title
  * Description
  * Channel Name
  * Tags
  * Thumbnail

* 🖼️ Thumbnail Generator
  Extract and display high-quality thumbnails from any YouTube video.

* 🔍 SEO Tag Generator
  Generate tags based on related videos to improve discoverability.

* ⚡ Fast API Integration
  Uses **Spring WebClient** for efficient and non-blocking API calls.

* 🌐 Modern UI
  Built with **Thymeleaf, Tailwind CSS, and JavaScript (Fetch API)**.

---

## 🛠️ Tech Stack

### Backend

* Java 17+
* Spring Boot
* Spring WebFlux (WebClient)
* REST APIs

### Frontend

* Thymeleaf
* Tailwind CSS
* Bootstrap Icons
* JavaScript (Fetch API)

---

## 📂 Project Structure

```
src/main/java/com/youtubetools/
│
├── controller/      # Handles HTTP requests
├── service/         # Business logic & API calls
├── model/           # Data models (DTOs)
└── config/          # Configurations (WebClient, etc.)
```

---

## ⚙️ Setup & Installation

### 1️⃣ Clone Repository

```bash
git clone https://github.com/your-username/youtube-tools.git
cd youtube-tools
```

### 2️⃣ Add YouTube API Key

Create or update `application.properties`:

```properties
youtube.api.key=YOUR_API_KEY
youtube.base.url=https://www.googleapis.com/youtube/v3
```

---

### 3️⃣ Run the Application

```bash
mvn spring-boot:run
```

App will start at:

```
http://localhost:8080
```

---

## 🔌 API Endpoints

### 📍 Get Video Details

```
POST /youtube/video-details
```

### Response:

```json
{
  "title": "...",
  "description": "...",
  "channelTitle": "...",
  "thumbnailUrl": "...",
  "tags": ["tag1", "tag2"]
}
```

---

## 🧠 Key Implementations

* ✅ Extract video ID from URL using Regex
* ✅ REST API integration with WebClient
* ✅ JSON request handling using `@RequestBody`
* ✅ Error handling & null safety for API responses
* ✅ Dynamic UI updates using Fetch API
* ✅ Clean layered architecture (Controller → Service → Model)

---

## ⚠️ Error Handling

* Handles invalid YouTube URLs/IDs
* Prevents crashes due to null API responses
* Displays user-friendly error messages in UI

---

## 🚧 Challenges Faced

* Handling null values in API responses (thumbnails missing)
* Debugging Spring Boot routing issues
* Ensuring smooth frontend-backend communication

---

## 📸 Screenshots

<img width="1917" height="881" alt="image" src="https://github.com/user-attachments/assets/bd8d4b09-ceed-4b7e-a31d-45f8cc5ffec1" />
<img width="1918" height="977" alt="image" src="https://github.com/user-attachments/assets/cc053962-c5e0-4f1c-891b-679b64d0cdba" />
<img width="1918" height="957" alt="image" src="https://github.com/user-attachments/assets/7cfee41b-8d41-4a8e-a490-dbf97f179cc8" />

---

## 🤝 Contributing

Feel free to fork this repo and submit pull requests.

---

## 📄 License

This project is licensed under the MIT License.

---

## 👨‍💻 Author

**Devang Sandeep Raut**

* Java & Spring Boot Developer
* Experience in Job Scheduling (VTOM, Control-M)

---

## ⭐ Support

If you like this project, give it a ⭐ on GitHub!
