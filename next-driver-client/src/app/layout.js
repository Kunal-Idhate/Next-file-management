
import { AuthProvider } from "@/context/AuthContext";
import "./globals.css";



export const metadata = {
  title: "Driver Upload",
  description: "Created by kunal",
};

export default function RootLayout({ children }) {
  return (
    <html lang="en">
      <body
      >
        <AuthProvider>
            {children}
        </AuthProvider>
      </body>
    </html>
  );
}
