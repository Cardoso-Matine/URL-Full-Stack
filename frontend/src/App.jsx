import { useState } from 'react'
import axios from 'axios'
import './App.css'
import UrlForm from './components/UrlForm'
import UrlResult from './components/UrlResult'

function App() {
  const [result, setResult] = useState(null)
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState(null)

  const API_BASE_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080/api'

  const handleShortenUrl = async (longUrl) => {
    setLoading(true)
    setError(null)
    setResult(null)

    try {
      const response = await axios.post(`${API_BASE_URL}/v1/shorten`, {
        originalUrl: longUrl
      })
      setResult(response.data)
    } catch (err) {
      const errorMessage = err.response?.data?.message || 
                          err.message || 
                          'Failed to shorten URL. Please try again.'
      setError(errorMessage)
    } finally {
      setLoading(false)
    }
  }

  const handleReset = () => {
    setResult(null)
    setError(null)
  }

  return (
    <div className="app">
      <div className="container">
        <h1>URL Shortener</h1>
        <p className="subtitle">Make your long URLs short and shareable</p>

        {!result ? (
          <UrlForm onSubmit={handleShortenUrl} loading={loading} error={error} />
        ) : (
          <UrlResult result={result} onReset={handleReset} />
        )}
      </div>
    </div>
  )
}

export default App
