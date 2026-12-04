
function LoginForm({ email, password, setEmail, setPassword, formHandler }) {
    return(
        <form className="form-card" onSubmit={formHandler}>
        <h1 className="form-title">Taibah Connect</h1>
        <p className="form-subtitle">Sign in to continue</p>
        <label className="form-label" htmlFor="email">Email</label>
        <input className="form-input" id="email" type="text" value={email} onChange={(e) => setEmail(e.target.value)}></input>
        <label className="form-label" htmlFor="password">Password</label>
        <input className="form-input" id="password" type="password" value={password} onChange={(e) => setPassword(e.target.value)}></input>
        <input className="form-button" type="submit" value="Log in"></input>
        </form>
    )
}            

export default LoginForm