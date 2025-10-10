'use client';
import ProtectedRoute from '@/components/ProtectedRoutes';
import DashboardContent from '@/components/Dashboard';

export default function Dashboard() {
  return (
    <ProtectedRoute>
      <DashboardContent />
    </ProtectedRoute>
  );
}
