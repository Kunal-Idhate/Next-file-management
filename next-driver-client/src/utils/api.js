import axios from "axios"

const api = axios.create(
    {
        baseURL: "http://10.208.23.80:8080/"
    }
)
// Automatically add token to every request if present
api.interceptors.request.use((config) => {
  const token = localStorage.getItem("token");
  if (token) {
    config.headers.Authorization = `Basic ${token}`;
  }
  return config;
});

export default api;