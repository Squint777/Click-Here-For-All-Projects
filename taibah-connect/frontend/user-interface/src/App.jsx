import { useState } from 'react'
import LoginForm from './form.jsx'
import './App.css'

function App() {
  const [user, setUser] = useState(null)
  const [email, setEmail] = useState('')
  const [password, setPassword] = useState('')

  const formHandler = async (e) => {
    e.preventDefault()
    const candidate = { email, password }

    const getResponse = await fetch('http://127.0.0.1:3000/students')
    const students = await getResponse.json()

    const exists = students.some(
      (student) => student.email === email && student.password === password
    )

    if(!exists){
      fetch('http://127.0.0.1:3000/students', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        },
        body: JSON.stringify(candidate)
      })
    }

    setUser(candidate)
  }


  const logoutHandler = () => {
    setUser(null)
  }


  if (user === null) {
    return (
      <div className="page-shell">
        <LoginForm email={email} password={password} setEmail={setEmail} setPassword={setPassword} formHandler={formHandler} />
      </div>
    )
  }
  return (
    <div className="page-shell">
      <section className="status-card">
        <h1 className="status-title">You're logged in</h1>
        <p className="status-subtitle">Welcome back, {user.email}</p>
        <input className="form-button" type="button" onClick={logoutHandler} value="Logout"></input>
      </section>
    </div>
  )




}

export default App
