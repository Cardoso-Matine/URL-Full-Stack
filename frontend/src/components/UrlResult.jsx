import { useState } from 'react'
import './UrlResult.css'

function UrlResult({ result, onReset }) {
  const [copied, setCopied] = useState(false)

  const handleCopy = () => {
    navigator.clipboard.writeText(result.shortUrl)
    setCopied(true)
    setTimeout(() => setCopied(false), 2000)
  }

  return (
    <div className="url-result">
      <div className="success-icon">✓</div>
      <h2>Your URL has been shortened!</h2>

      <div className="result-box">
        <div className="result-item">
          <label>Short URL</label>
          <div className="result-content">
            <span className="result-text">{result.shortUrl}</span>
            <button
              onClick={handleCopy}
              className={`copy-btn ${copied ? 'copied' : ''}`}
              title="Copy to clipboard"
            >
              {copied ? '✓ Copied!' : 'Copy'}
            </button>
          </div>
        </div>

        <div className="result-item">
          <label>Original URL</label>
          <span className="original-url">{result.originalUrl}</span>
        </div>

        <div className="result-item">
          <label>Short Code</label>
          <span className="short-code">{result.shortCode}</span>
        </div>

        {result.accessCount !== undefined && (
          <div className="result-item">
            <label>Access Count</label>
            <span className="access-count">{result.accessCount}</span>
          </div>
        )}
      </div>

      <div className="action-buttons">
        <button onClick={onReset} className="reset-btn">
          Shorten Another URL
        </button>
      </div>
    </div>
  )
}

export default UrlResult
