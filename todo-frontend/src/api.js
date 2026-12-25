const BASE = '/api/todo'

async function request(path, options = {}) {
  const res = await fetch(BASE + path, {
    headers: { 'Content-Type': 'application/json' },
    ...options,
  })
  if (!res.ok) throw new Error(`Request failed (${res.status})`)
  return res.status === 204 ? null : res.json()
}

export const getTodos = (page, size = 5) =>
  request(`/page?page=${page}&size=${size}&sort=id,desc`)

export const createTodo = (todo) =>
  request('/posttodo', { method: 'POST', body: JSON.stringify(todo) })

export const updateTodo = (id, todo) =>
  request(`/updatetodo/${id}`, { method: 'POST', body: JSON.stringify(todo) })

export const deleteTodo = (id) =>
  request(`/deletetodo/${id}`, { method: 'DELETE' })