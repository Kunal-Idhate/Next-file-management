'use client'
import { useState } from 'react';
import { useRouter } from 'next/navigation';
import api from '@/utils/api';

export default function SignupPage() {
  const [username, setUsername] = useState('');
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [role, setRole] = useState('USER'); // default role
  const router = useRouter();

  const handleSignup = async (e) => {
    e.preventDefault();

    const signUpData = { username, email, password, role };

    try {
      const response = await api.post("api/v1/signup", signUpData);
      alert(response.data.msg);
      router.push("/login"); // navigate to login after successful signup
    } catch (error) {
      if (error.response) {
        alert(`Error: ${error.response.data.msg || error.response.statusText}`);
      } else {
        alert("Error connecting to server");
      }
    }
  };

  return (
    <div className="flex items-center justify-center min-h-screen bg-gradient-to-r from-blue-100 to-indigo-100">
      <form
        onSubmit={handleSignup}
        className="bg-white p-10 rounded-xl shadow-lg w-96 sm:w-80 md:w-96 flex flex-col"
      >
        <h2 className="text-3xl font-extrabold mb-6 text-center text-indigo-600">Sign Up</h2>

        <label className="mb-1 text-gray-700 font-medium">Full Name</label>
        <input
          type='text'
          className="border border-gray-300 p-3 mb-4 w-full rounded-md focus:outline-none focus:ring-2 focus:ring-indigo-400 focus:border-indigo-400 transition"
          placeholder="John Doe"
          value={username}
          onChange={e => setUsername(e.target.value)}
          required
        />

        <label className="mb-1 text-gray-700 font-medium">Email</label>
        <input
          type="email"
          className="border border-gray-300 p-3 mb-4 w-full rounded-md focus:outline-none focus:ring-2 focus:ring-indigo-400 focus:border-indigo-400 transition"
          placeholder="example@mail.com"
          value={email}
          onChange={e => setEmail(e.target.value)}
          required
        />

        <label className="mb-1 text-gray-700 font-medium">Password</label>
        <input
          className="border border-gray-300 p-3 mb-4 w-full rounded-md focus:outline-none focus:ring-2 focus:ring-indigo-400 focus:border-indigo-400 transition"
          type="password"
          placeholder="********"
          value={password}
          onChange={e => setPassword(e.target.value)}
          required
        />

        <label className="mb-1 text-gray-700 font-medium">Role</label>
        <select
          value={role}
          onChange={e => setRole(e.target.value)}
          className="border border-gray-300 p-3 mb-6 w-full rounded-md focus:outline-none focus:ring-2 focus:ring-indigo-400 focus:border-indigo-400 transition"
        >
          <option value="USER">User</option>
          <option value="ADMIN">Admin</option>
        </select>

        <button
          type="submit"
          className="bg-indigo-600 text-white font-semibold py-3 rounded-md hover:bg-indigo-700 active:bg-indigo-800 transition"
        >
          Sign Up
        </button>

        <p className="mt-4 text-center text-gray-500 text-sm">
          Already have an account?{' '}
          <span
            className="text-indigo-600 font-medium hover:underline cursor-pointer"
            onClick={() => router.push('/login')}
          >
            Login
          </span>
        </p>
      </form>
    </div>
  );
}
