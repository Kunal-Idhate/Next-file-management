import axios from "axios"

const api = axios.create(
    {
        baseURL: process.env.NEXT_PUBLIC_SERVER_HOSTURL
    }
)

api.interceptors.request.use((config) => {
  const token = localStorage.getItem("token");
  if (token) {
    config.headers.Authorization = `Basic ${token}`;
  }
  return config;
});

export default api;