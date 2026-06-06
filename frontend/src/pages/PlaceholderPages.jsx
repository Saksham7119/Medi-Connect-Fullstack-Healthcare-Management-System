import React from 'react'
import { Link } from 'react-router-dom'

export function LandingPage() {
  return (
    <div className="min-h-screen flex flex-col items-center justify-center bg-blue-50">
      <div className="text-center">
        <div className="text-6xl mb-4">🏥</div>
        <h1 className="text-4xl font-bold text-blue-700 mb-2">Healthcare Management System</h1>
        <p className="text-gray-500 mb-8">Connecting Patients, Doctors and Manufacturers</p>
        <div className="flex gap-4 justify-center">
          <Link to="/login" className="bg-blue-600 text-white px-6 py-2 rounded-lg hover:bg-blue-700">
            Login
          </Link>
          <Link to="/signup" className="border border-blue-600 text-blue-600 px-6 py-2 rounded-lg hover:bg-blue-50">
            Sign Up
          </Link>
        </div>
      </div>
    </div>
  )
}

export function PlaceholderPage({ title }) {
  return (
    <div className="min-h-screen flex items-center justify-center bg-gray-50">
      <div className="text-center p-8 bg-white rounded-lg shadow">
        <div className="text-5xl mb-4">🚧</div>
        <h2 className="text-2xl font-bold text-gray-700">{title}</h2>
        <p className="text-gray-400 mt-2">Coming in next phase...</p>
      </div>
    </div>
  )
}
