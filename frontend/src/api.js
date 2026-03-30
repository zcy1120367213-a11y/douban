const API_BASE = '/api'

async function request(path, options = {}) {
  const response = await fetch(`${API_BASE}${path}`, {
    headers: {
      'Content-Type': 'application/json',
      ...(options.headers ?? {}),
    },
    ...options,
  })

  if (!response.ok) {
    const errorBody = await response.json().catch(() => ({}))
    const error = new Error(errorBody.message || '请求失败')
    error.status = response.status
    error.details = errorBody.details
    throw error
  }

  return response.json()
}

export function fetchMovies({ page = 0, size = 6, keyword = '' } = {}) {
  const search = new URLSearchParams({
    page: String(page),
    size: String(size),
    keyword,
  })
  return request(`/movies?${search.toString()}`)
}

export function fetchMovieDetail(id) {
  return request(`/movies/${id}`)
}

export function createReview(id, payload) {
  return request(`/movies/${id}/reviews`, {
    method: 'POST',
    body: JSON.stringify(payload),
  })
}
