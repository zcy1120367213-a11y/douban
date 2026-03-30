import { useEffect, useState } from 'react'
import MovieCard from '../components/MovieCard'
import { fetchMovies } from '../api'

export default function HomePage() {
  const [moviePage, setMoviePage] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')
  const [page, setPage] = useState(0)
  const [keywordInput, setKeywordInput] = useState('')
  const [keyword, setKeyword] = useState('')

  useEffect(() => {
    let cancelled = false

    fetchMovies({ page, size: 6, keyword })
      .then((data) => {
        if (!cancelled) {
          setMoviePage(data)
          setError('')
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
  }, [page, keyword])

  function changePage(nextPage) {
    setLoading(true)
    setError('')
    setPage(nextPage)
  }

  function handleSearchSubmit(event) {
    event.preventDefault()
    setLoading(true)
    setError('')
    setPage(0)
    setKeyword(keywordInput.trim())
  }

  return (
    <>
      <section className="hero">
        <div className="hero__copy">
          <p className="eyebrow">Movie Notebook</p>
          <h1>独立 React 前端，直接对接你的电影评分后端。</h1>
          <p className="subtle">
            列表、详情和评论都从 Spring Boot API 获取，前端可以独立部署和迭代。
          </p>
        </div>
      </section>

      <section className="section-head">
        <div>
          <h2>电影列表</h2>
          <p className="subtle">点击卡片进入详情页并提交评分。支持按电影名搜索。</p>
        </div>
        {moviePage ? (
          <p className="subtle">
            第 {moviePage.page + 1} / {Math.max(moviePage.totalPages, 1)} 页，共 {moviePage.totalElements} 部
          </p>
        ) : null}
      </section>

      <form className="search-bar" onSubmit={handleSearchSubmit}>
        <input
          type="text"
          value={keywordInput}
          onChange={(event) => setKeywordInput(event.target.value)}
          placeholder="搜索中文名或原名，比如：霸王别姬 / Inception"
        />
        <button type="submit">搜索</button>
      </form>

      {loading ? <div className="panel">加载中...</div> : null}
      {error ? <div className="panel error">{error}</div> : null}

      {!loading && !error ? (
        <>
          {keyword ? (
            <div className="panel search-result">
              当前关键词：<strong>{keyword}</strong>
            </div>
          ) : null}

          <section className="movie-grid">
            {moviePage.content.map((movie) => (
              <MovieCard key={movie.id} movie={movie} />
            ))}
          </section>

          {moviePage.content.length === 0 ? (
            <div className="panel">没有找到匹配的电影。</div>
          ) : null}

          <nav className="pagination">
            <button
              type="button"
              className="pagination__button"
              onClick={() => changePage(Math.max(page - 1, 0))}
              disabled={moviePage.first}
            >
              上一页
            </button>
            <span className="pagination__status">
              当前第 {moviePage.page + 1} 页 / 共 {Math.max(moviePage.totalPages, 1)} 页
            </span>
            <button
              type="button"
              className="pagination__button"
              onClick={() => changePage(page + 1)}
              disabled={moviePage.last}
            >
              下一页
            </button>
          </nav>
        </>
      ) : null}
    </>
  )
}
