  'use client';
  import { useAuth } from '@/context/AuthContext';
  import { useRouter } from 'next/navigation';
  import { useEffect } from 'react';

  export default function ProtectedRoutes({ children }) {
    const { token, loading } = useAuth();
    const router = useRouter();

    useEffect(() => {
      if (!loading && !token) {
        router.replace('/login');
      }
    }, [loading, token,router]);

    if (loading) return <div className="min-h-screen flex items-center justify-center">Loading...</div>;
    if (!token) return null;

    return children;
  }
