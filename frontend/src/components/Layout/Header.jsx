import React from 'react'
import { Link, useNavigate } from 'react-router-dom'
import { useAuth } from '../../context/AuthContext'

function Header() {
  const { user, logout, isLoggedIn } = useAuth()
  const navigate = useNavigate()

  const handleLogout = () => {
    logout()
    navigate('/login')
  }

  const getHomeLink = () => {
    if (!user) return '/'
    if (user.userType === 1) return '/patient/home'
    if (user.userType === 2) return '/doctor/home'
    if (user.userType === 3) return '/manufacturer/home'
    return '/'
  }

  const getUserTypeLabel = () => {
    if (!user) return ''
    if (user.userType === 1) return 'Patient'
    if (user.userType === 2) return 'Doctor'
    if (user.userType === 3) return 'Manufacturer'
    return ''
  }

  return (
    <header className="bg-blue-600 text-white shadow-md">
      <div className="max-w-7xl mx-auto px-4 py-3 flex items-center justify-between">
        <Link to={getHomeLink()} className="flex items-center gap-2 text-xl font-bold">
          <span className="text-2xl">🏥</span>
          <span>HMS</span>
        </Link>
        <nav className="flex items-center gap-4">
          {isLoggedIn && user ? (
            <>
              {user.userType === 1 && (
                <>
                  <Link to="/patient/home" className="hover:text-blue-200 text-sm">Home</Link>
                  <Link to="/patient/find-doctor" className="hover:text-blue-200 text-sm">Find Doctor</Link>
                  <Link to="/patient/appointments" className="hover:text-blue-200 text-sm">Appointments</Link>
                  <Link to="/patient/prescriptions" className="hover:text-blue-200 text-sm">Prescriptions</Link>
                </>
              )}
              {user.userType === 2 && (
                <>
                  <Link to="/doctor/home" className="hover:text-blue-200 text-sm">Home</Link>
                  <Link to="/doctor/dashboard" className="hover:text-blue-200 text-sm">Dashboard</Link>
                  <Link to="/doctor/clinics" className="hover:text-blue-200 text-sm">My Clinics</Link>
                  <Link to="/doctor/medicine-market" className="hover:text-blue-200 text-sm">Medicine Market</Link>
                </>
              )}
              {user.userType === 3 && (
                <>
                  <Link to="/manufacturer/home" className="hover:text-blue-200 text-sm">Home</Link>
                  <Link to="/manufacturer/medicines" className="hover:text-blue-200 text-sm">My Medicines</Link>
                </>
              )}
              <div className="flex items-center gap-3 ml-4 pl-4 border-l border-blue-400">
                <div className="text-sm">
                  <span className="text-blue-200 text-xs">{getUserTypeLabel()}</span>
                  <p className="font-medium">{user.name}</p>
                </div>
                <button
                  onClick={handleLogout}
                  className="bg-white text-blue-600 px-3 py-1 rounded text-sm font-medium hover:bg-blue-50"
                >
                  Logout
                </button>
              </div>
            </>
          ) : (
            <>
              <Link to="/login" className="hover:text-blue-200 text-sm">Login</Link>
              <Link
                to="/signup"
                className="bg-white text-blue-600 px-3 py-1 rounded text-sm font-medium hover:bg-blue-50"
              >
                Sign Up
              </Link>
            </>
          )}
        </nav>
      </div>
    </header>
  )
}

export default Header
