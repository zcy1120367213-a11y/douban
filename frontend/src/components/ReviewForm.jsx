import { useState } from 'react'

const initialForm = {
  nickname: '',
  rating: 8,
  content: '',
}

export default function ReviewForm({ onSubmit, submitting }) {
  const [form, setForm] = useState(initialForm)
  const [errors, setErrors] = useState({})

  async function handleSubmit(event) {
    event.preventDefault()
    setErrors({})

    try {
      await onSubmit(form)
      setForm(initialForm)
    } catch (error) {
      setErrors(error.details || { common: error.message })
    }
  }

  function updateField(event) {
    const { name, value } = event.target
    setForm((current) => ({
      ...current,
      [name]: name === 'rating' ? Number(value) : value,
    }))
  }

  return (
    <form className="panel review-form" onSubmit={handleSubmit}>
      <div className="section-head">
        <div>
          <p className="eyebrow">Write Review</p>
          <h2>写短评</h2>
        </div>
      </div>

      <label>
        <span>昵称</span>
        <input name="nickname" value={form.nickname} onChange={updateField} placeholder="比如：阿周" />
        {errors.nickname ? <small className="error">{errors.nickname}</small> : null}
      </label>

      <label>
        <span>评分</span>
        <input
          type="number"
          name="rating"
          min="1"
          max="10"
          value={form.rating}
          onChange={updateField}
        />
        {errors.rating ? <small className="error">{errors.rating}</small> : null}
      </label>

      <label>
        <span>评论</span>
        <textarea
          name="content"
          rows="5"
          value={form.content}
          onChange={updateField}
          placeholder="写下你为什么喜欢，或者不喜欢它"
        />
        {errors.content ? <small className="error">{errors.content}</small> : null}
      </label>

      {errors.common ? <p className="error form-error">{errors.common}</p> : null}

      <button type="submit" disabled={submitting}>
        {submitting ? '提交中...' : '提交评分'}
      </button>
    </form>
  )
}
