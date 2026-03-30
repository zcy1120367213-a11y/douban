import { Link } from 'react-router-dom'

export default function MovieCard({ movie }) {
  return (
    <article className="movie-card">
      <Link to={`/movies/${movie.id}`} className="movie-card__poster-link">
        <img className="movie-card__poster" src={movie.posterUrl} alt={movie.title} />
      </Link>
      <div className="movie-card__body">
        <div className="movie-card__meta">
          <span>{movie.genre}</span>
          <span>{movie.releaseYear}</span>
        </div>
        <h2>
          <Link to={`/movies/${movie.id}`}>{movie.title}</Link>
        </h2>
        <p className="subtle">{movie.originalTitle}</p>
        <p className="movie-card__rating">
          <strong>{movie.averageRating.toFixed(1)}</strong>
          <span>{movie.reviewCount} 条评论</span>
        </p>
        <p className="subtle">{movie.synopsis}</p>
      </div>
    </article>
  )
}
