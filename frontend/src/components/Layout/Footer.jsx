import React from 'react'

function Footer() {
  return (
    <footer className="bg-gray-800 text-gray-300 mt-auto">
      <div className="max-w-7xl mx-auto px-4 py-6">
        <div className="flex flex-col md:flex-row items-center justify-between gap-4">
          <div className="flex items-center gap-2">
            <span className="text-xl">🏥</span>
            <span className="font-semibold text-white">Healthcare Management System</span>
          </div>
          <p className="text-sm text-gray-400">
            Connecting Patients, Doctors and Manufacturers
          </p>
          <p className="text-sm text-gray-400">
            © 2024 HMS. Built with React + Spring Boot
          </p>
        </div>
      </div>
    </footer>
  )
}

export default Footer
