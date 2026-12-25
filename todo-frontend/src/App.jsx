import { useEffect, useState } from 'react'
import { getTodos, createTodo, updateTodo, deleteTodo } from './api'
import './App.css'

const empty = { title: '', description: '', completed: false }

export default function App() {
  const [todos, setTodos] = useState([])
  const [page, setPage] = useState(0)
  const [totalPages, setTotalPages] = useState(0)
  const [form, setForm] = useState(empty)
  const [editId, setEditId] = useState(null)
  const [error, setError] = useState('')

  async function load(p = page) {
    try {
      const data = await getTodos(p)
      // last page-la ellam delete aana, previous page-ku po
      if (data.content.length === 0 && p > 0) return setPage(p - 1)
      setTodos(data.content)
      setTotalPages(data.totalPages)
      setError('')
    } catch (e) {
      setError(e.message)
    }
  }

  useEffect(() => {
    load(page)
  }, [page])

  async function run(action) {
    try {
      await action()
      await load()
    } catch (e) {
      setError(e.message)
    }
  }

  function resetForm() {
    setForm(empty)
    setEditId(null)
  }

  function handleSubmit(e) {
    e.preventDefault()
    if (!form.title.trim()) return setError('Title kudunga')

    run(async () => {
      if (editId) {
        await updateTodo(editId, form)
      } else {
        await createTodo(form)
        setPage(0)
      }
      resetForm()
    })
  }

  function startEdit(t) {
    setEditId(t.id)
    setForm({ title: t.title, description: t.description ?? '', completed: t.completed })
  }

  return (
    <main className="container">
      <h1>My Todo List</h1>

      <form onSubmit={handleSubmit}>
        <input
          placeholder="Title"
          value={form.title}
          onChange={(e) => setForm({ ...form, title: e.target.value })}
        />
        <textarea
          placeholder="Description"
          value={form.description}
          onChange={(e) => setForm({ ...form, description: e.target.value })}
        />
        <div className="row">
          <button type="submit">{editId ? 'Update' : 'Add'}</button>
          {editId && <button type="button" onClick={resetForm}>Cancel</button>}
        </div>
      </form>

      {error && <p className="error">{error}</p>}

      <ul>
        {todos.map((t) => (
          <li key={t.id}>
            <input
              type="checkbox"
              checked={t.completed}
              onChange={() => run(() => updateTodo(t.id, { ...t, completed: !t.completed }))}
            />
            <div className={t.completed ? 'text done' : 'text'}>
              <strong>{t.title}</strong>
              <p>{t.description}</p>
            </div>
            <button onClick={() => startEdit(t)}>Edit</button>
            <button onClick={() => run(async () => {
              await deleteTodo(t.id)
              if (editId === t.id) resetForm()
            })}>Delete</button>
          </li>
        ))}
      </ul>

      <div className="row">
        <button disabled={page === 0} onClick={() => setPage(page - 1)}>Prev</button>
        <span>Page {page + 1} of {Math.max(totalPages, 1)}</span>
        <button disabled={page + 1 >= totalPages} onClick={() => setPage(page + 1)}>Next</button>
      </div>
    </main>
  )
}