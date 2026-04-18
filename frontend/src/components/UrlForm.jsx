import { useState } from 'react'
import './UrlForm.css'

function UrlForm({ onSubmit, loading, error }) {
  const [url, setUrl] = useState('')

  const handleSubmit = (e) => {
    e.preventDefault()
    if (url.trim()) {
      onSubmit(url)
    }
  }

  const isValid = url.trim().length > 0

  return (
    <form onSubmit={handleSubmit} className="url-form">
      <div className="input-group">
        <input
          type="url"
          value={url}
          onChange={(e) => setUrl(e.target.value)}
          placeholder="Paste your long URL here..."
          disabled={loading}
          className="url-input"
          required
        />
        <button
          type="submit"
          disabled={!isValid || loading}
          className="submit-btn"
        >
          {loading ? 'Shortening...' : 'Shorten URL'}
        </button>
      </div>

      {error && (
        <div className="error-message">
          <span>⚠️ {error}</span>
        </div>
      )}
    </form>
  )
}

export default UrlForm
