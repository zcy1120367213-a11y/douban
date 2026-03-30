import { NavLink, Outlet } from 'react-router-dom'

export default function Layout() {
  return (
    <div className="app-shell">
      <header className="topbar">
        <NavLink to="/" className="brand">
          <span className="brand-mark">M</span>
          <div>
            <strong>Movie Notebook</strong>
            <p>React Frontend</p>
          </div>
        </NavLink>
      </header>
      <main className="page">
        <Outlet />
      </main>
    </div>
  )
}
