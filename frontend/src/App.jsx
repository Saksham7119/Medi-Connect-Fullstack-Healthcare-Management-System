import React from 'react'
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom'
import { AuthProvider } from './context/AuthContext'
import ProtectedRoute from './components/common/ProtectedRoute'
import Header from './components/Layout/Header'
import Footer from './components/Layout/Footer'
import { LandingPage, PlaceholderPage } from './pages/PlaceholderPages'

function App() {
  return (
    <BrowserRouter>
      <AuthProvider>
        <div className="min-h-screen flex flex-col">
          <Header />
          <main className="flex-grow">
            <Routes>
              <Route path="/" element={<LandingPage />} />
              <Route path="/login" element={<PlaceholderPage title="Login Page - Phase 2" />} />
              <Route path="/signup" element={<PlaceholderPage title="Signup Page - Phase 2" />} />
              <Route path="/patient/home" element={
                <ProtectedRoute>
                  <PlaceholderPage title="Patient Home - Phase 4" />
                </ProtectedRoute>
              } />
              <Route path="/patient/find-doctor" element={
                <ProtectedRoute>
                  <PlaceholderPage title="Find Doctor - Phase 4" />
                </ProtectedRoute>
              } />
              <Route path="/patient/appointments" element={
                <ProtectedRoute>
                  <PlaceholderPage title="My Appointments - Phase 4" />
                </ProtectedRoute>
              } />
              <Route path="/patient/prescriptions" element={
                <ProtectedRoute>
                  <PlaceholderPage title="My Prescriptions - Phase 5" />
                </ProtectedRoute>
              } />
              <Route path="/doctor/home" element={
                <ProtectedRoute>
                  <PlaceholderPage title="Doctor Home - Phase 3" />
                </ProtectedRoute>
              } />
              <Route path="/doctor/dashboard" element={
                <ProtectedRoute>
                  <PlaceholderPage title="Doctor Dashboard - Phase 3" />
                </ProtectedRoute>
              } />
              <Route path="/doctor/clinics" element={
                <ProtectedRoute>
                  <PlaceholderPage title="My Clinics - Phase 3" />
                </ProtectedRoute>
              } />
              <Route path="/doctor/profile" element={
                <ProtectedRoute>
                  <PlaceholderPage title="Doctor Profile - Phase 3" />
                </ProtectedRoute>
              } />
              <Route path="/doctor/medicine-market" element={
                <ProtectedRoute>
                  <PlaceholderPage title="Medicine Market - Phase 7" />
                </ProtectedRoute>
              } />
              <Route path="/doctor/prescription/:appointmentId" element={
                <ProtectedRoute>
                  <PlaceholderPage title="Generate Prescription - Phase 5" />
                </ProtectedRoute>
              } />
              <Route path="/manufacturer/home" element={
                <ProtectedRoute>
                  <PlaceholderPage title="Manufacturer Home - Phase 6" />
                </ProtectedRoute>
              } />
              <Route path="/manufacturer/medicines" element={
                <ProtectedRoute>
                  <PlaceholderPage title="Medicine Store - Phase 6" />
                </ProtectedRoute>
              } />
              <Route path="/manufacturer/profile" element={
                <ProtectedRoute>
                  <PlaceholderPage title="Manufacturer Profile - Phase 6" />
                </ProtectedRoute>
              } />
              <Route path="*" element={<Navigate to="/" replace />} />
            </Routes>
          </main>
          <Footer />
        </div>
      </AuthProvider>
    </BrowserRouter>
  )
}

export default App
