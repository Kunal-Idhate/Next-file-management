'use client'
import { useState } from 'react';
import { useRouter } from 'next/navigation';
import api from '@/utils/api';
import { useAuth } from '@/context/AuthContext';

export default function LoginPage() {
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const router = useRouter();
  const { login } = useAuth();
  
  const handleLogin = async (e) => {
    e.preventDefault();
    try {
        const signInData = {
      email: email,
      password: password,
    };
      const res = await api.post('/api/v1/login', signInData);
      const token = btoa(email + ':' + password);
      const id = res.data.id;
      const useremail =res.data.email;
      const role = res.data.role[0].name;
      const username = res.data.username;
      const userdata = {id,useremail,role,username}
      login(userdata, token)
      router.push('/');
    } catch (err) {
        console.log(err)
      alert(err.response?.data?.message || "Login failed!");
    }
  };

  return (
    <div className="flex items-center justify-center min-h-screen bg-gradient-to-r from-blue-100 to-indigo-100">
      <form 
        onSubmit={handleLogin} 
        className="bg-white p-10 rounded-xl shadow-lg w-96 sm:w-80 md:w-96 flex flex-col"
      >
        <h2 className="text-3xl font-extrabold mb-6 text-center text-indigo-600">Login</h2>
        
        <label className="mb-1 text-gray-700 font-medium">Email</label>
        <input
          className="border border-gray-300 p-3 mb-4 w-full rounded-md focus:outline-none focus:ring-2 focus:ring-indigo-400 focus:border-indigo-400 transition"
          placeholder="example@mail.com"
          value={email}
          onChange={e => setEmail(e.target.value)}
          required
        />

        <label className="mb-1 text-gray-700 font-medium">Password</label>
        <input
          className="border border-gray-300 p-3 mb-6 w-full rounded-md focus:outline-none focus:ring-2 focus:ring-indigo-400 focus:border-indigo-400 transition"
          type="password"
          placeholder="********"
          value={password}
          onChange={e => setPassword(e.target.value)}
          required
        />

        <button
          type="submit"
          className="bg-indigo-600 text-white font-semibold py-3 rounded-md hover:bg-indigo-700 active:bg-indigo-800 transition"
        >
          Login
        </button>

        <p className="mt-4 text-center text-gray-500 text-sm">
          Don't have an account?{' '}
          <span 
            className="text-indigo-600 font-medium hover:underline cursor-pointer"
            onClick={() => router.push('/signup')}
          >
            Sign Up
          </span>
        </p>
      </form>
    </div>
  );
}
