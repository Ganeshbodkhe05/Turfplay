import { Navigate, Route, Routes } from 'react-router-dom'
import ProtectedRoute from '../components/ProtectedRoute'
import HomePage from '../pages/public/HomePage'
import LoginPage from '../pages/public/LoginPage'
import RegisterPage from '../pages/public/RegisterPage'
import ForgotPasswordPage from '../pages/public/ForgotPasswordPage'
import UserDashboard from '../pages/user/UserDashboard'
import NearbyTurfsPage from '../pages/user/NearbyTurfsPage'
import TurfDetailsPage from '../pages/user/TurfDetailsPage'
import BookingPage from '../pages/user/BookingPage'
import MyBookingsPage from '../pages/user/MyBookingsPage'
import OwnerDashboard from '../pages/owner/OwnerDashboard'
import ManageTurfsPage from '../pages/owner/ManageTurfsPage'
import OwnerBookingsPage from '../pages/owner/OwnerBookingsPage'
import AdminDashboard from '../pages/admin/AdminDashboard'
import ManageUsersPage from '../pages/admin/ManageUsersPage'
import ManageTurfsAdmin from '../pages/admin/ManageTurfsPage'
import ApproveTurfsPage from '../pages/admin/ApproveTurfsPage'
import AllBookingsPage from '../pages/admin/AllBookingsPage'
import RevenueAnalyticsPage from '../pages/admin/RevenueAnalyticsPage'

export default function AppRoutes() {
  return (
    <Routes>
      <Route path="/" element={<HomePage />} />
      <Route path="/login" element={<LoginPage />} />
      <Route path="/register" element={<RegisterPage />} />
      <Route path="/forgot-password" element={<ForgotPasswordPage />} />

      <Route path="/dashboard" element={<ProtectedRoute roles={['USER']}><UserDashboard /></ProtectedRoute>} />
      <Route path="/nearby" element={<ProtectedRoute roles={['USER']}><NearbyTurfsPage /></ProtectedRoute>} />
      <Route path="/turf/:id" element={<ProtectedRoute roles={['USER']}><TurfDetailsPage /></ProtectedRoute>} />
      <Route path="/book/:id" element={<ProtectedRoute roles={['USER']}><BookingPage /></ProtectedRoute>} />
      <Route path="/my-bookings" element={<ProtectedRoute roles={['USER']}><MyBookingsPage /></ProtectedRoute>} />

      <Route path="/owner" element={<ProtectedRoute roles={['OWNER']}><OwnerDashboard /></ProtectedRoute>} />
      <Route path="/owner/turfs" element={<ProtectedRoute roles={['OWNER']}><ManageTurfsPage /></ProtectedRoute>} />
      <Route path="/owner/bookings" element={<ProtectedRoute roles={['OWNER']}><OwnerBookingsPage /></ProtectedRoute>} />

      <Route path="/admin" element={<ProtectedRoute roles={['ADMIN']}><AdminDashboard /></ProtectedRoute>} />
      <Route path="/admin/users" element={<ProtectedRoute roles={['ADMIN']}><ManageUsersPage /></ProtectedRoute>} />
      <Route path="/admin/turfs" element={<ProtectedRoute roles={['ADMIN']}><ManageTurfsAdmin /></ProtectedRoute>} />
      <Route path="/admin/approve-turfs" element={<ProtectedRoute roles={['ADMIN']}><ApproveTurfsPage /></ProtectedRoute>} />
      <Route path="/admin/bookings" element={<ProtectedRoute roles={['ADMIN']}><AllBookingsPage /></ProtectedRoute>} />
      <Route path="/admin/revenue" element={<ProtectedRoute roles={['ADMIN']}><RevenueAnalyticsPage /></ProtectedRoute>} />

      <Route path="*" element={<Navigate to="/" />} />
    </Routes>
  )
}
