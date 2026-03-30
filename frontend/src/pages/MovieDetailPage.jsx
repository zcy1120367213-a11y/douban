import { useEffect, useState } from 'react'
import { Link, useParams } from 'react-router-dom'
import ReviewForm from '../components/ReviewForm'
import { createReview, fetchMovieDetail } from '../api'

function MovieDetailPageInner() {
  const { id } = useParams()
  const [movie, setMovie] = useState(null)
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')
  const [submitting, setSubmitting] = useState(false)
  const [successMessage, setSuccessMessage] = useState('')

  useEffect(() => {
    let cancelled = false

    fetchMovieDetail(id)
      .then((data) => {
        if (!cancelled) {
          setMovie(data)
        }
      })
      .catch((err) => {
        if (!cancelled) {
          setError(err.message)
        }
      })
      .finally(() => {
        if (!cancelled) {
          setLoading(false)
        }
      })

    return () => {
      cancelled = true
    }
  }, [id])

  async function handleCreateReview(payload) {
    setSubmitting(true)
    setSuccessMessage('')

    try {
      const review = await createReview(id, payload)
      setMovie((current) => {
        const reviews = [review, ...(current?.reviews || [])]
        const reviewCount = reviews.length
        const totalScore = reviews.reduce((sum, item) => sum + item.rating, 0)

        return {
          ...current,
          reviews,
          reviewCount,
          averageRating: totalScore / reviewCount,
        }
      })
      setSuccessMessage('评分和评论已提交。')
    } finally {
      setSubmitting(false)
    }
  }

  if (loading) {
    return <div className="panel">加载中...</div>
  }

  if (error) {
    return <div className="panel error">{error}</div>
  }

  return (
    <>
      <Link to="/" className="back-link">
        ← 返回列表
      </Link>

      <section className="detail-hero">
        <img className="detail-poster" src={movie.posterUrl} alt={movie.title} />
        <div className="panel detail-copy">
          <p className="eyebrow">{movie.genre}</p>
          <h1>{movie.title}</h1>
          <p className="subtle">{movie.originalTitle}</p>

          <div className="detail-stats">
            <div>
              <span className="label">评分</span>
              <strong>{movie.averageRating.toFixed(1)}</strong>
            </div>
            <div>
              <span className="label">评论数</span>
              <strong>{movie.reviewCount}</strong>
            </div>
            <div>
              <span className="label">片长</span>
              <strong>{movie.durationMinutes} 分钟</strong>
            </div>
          </div>

          <dl className="detail-meta">
            <div>
              <dt>导演</dt>
              <dd>{movie.director}</dd>
            </div>
            <div>
              <dt>主演</dt>
              <dd>{movie.castMembers}</dd>
            </div>
            <div>
              <dt>地区</dt>
              <dd>{movie.region}</dd>
            </div>
            <div>
              <dt>上映</dt>
              <dd>{movie.releaseYear}</dd>
            </div>
          </dl>

          <p className="subtle">{movie.synopsis}</p>
        </div>
      </section>

      {successMessage ? <div className="panel success">{successMessage}</div> : null}

      <ReviewForm onSubmit={handleCreateReview} submitting={submitting} />

      <section className="panel">
        <div className="section-head">
          <div>
            <p className="eyebrow">Reviews</p>
            <h2>全部评论</h2>
          </div>
          <p className="subtle">共 {movie.reviewCount} 条</p>
        </div>

        {movie.reviews.length === 0 ? (
          <p className="subtle">还没有人评论，成为第一个打分的人。</p>
        ) : (
          <div className="review-list">
            {movie.reviews.map((review) => (
              <article key={review.id} className="review-item">
                <div className="review-item__head">
                  <strong>{review.nickname}</strong>
                  <span>{review.rating} / 10</span>
                  <time>{new Date(review.createdAt).toLocaleString()}</time>
                </div>
                <p className="subtle">{review.content}</p>
              </article>
            ))}
          </div>
        )}
      </section>
    </>
  )
}

export default function MovieDetailPage() {
  const { id } = useParams()
  return <MovieDetailPageInner key={id} />
}
