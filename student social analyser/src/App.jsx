import { useEffect, useMemo, useState } from 'react'
import './App.css'

const API_BASE = 'http://localhost:8080/api'

function App() {
  const [email, setEmail] = useState('student1@ssa.local')
  const [password, setPassword] = useState('student123')
  const [user, setUser] = useState(null)
  const [loading, setLoading] = useState(false)
  const [message, setMessage] = useState('')

  const [studentProfile, setStudentProfile] = useState(null)
  const [engagement, setEngagement] = useState(null)
  const [problems, setProblems] = useState([])
  const [submissionForm, setSubmissionForm] = useState({ problemId: '', status: 'ACCEPTED' })

  const [instructorDashboard, setInstructorDashboard] = useState(null)

  const [adminProblem, setAdminProblem] = useState({ title: '', difficulty: 'EASY' })
  const [adminStudent, setAdminStudent] = useState({
    name: '',
    email: '',
    password: '',
    role: 'STUDENT',
  })

  const roleTitle = useMemo(() => {
    if (!user) return 'Sign in'
    if (user.role === 'STUDENT') return 'Student Dashboard'
    if (user.role === 'INSTRUCTOR') return 'Instructor Dashboard'
    return 'Admin Console'
  }, [user])

  useEffect(() => {
    if (!user) return

    const loadData = async () => {
      try {
        if (user.role === 'STUDENT') {
          const [profileRes, engagementRes, problemsRes] = await Promise.all([
            fetch(`${API_BASE}/students/${user.id}`),
            fetch(`${API_BASE}/engagement/${user.id}`),
            fetch(`${API_BASE}/admin/problems`),
          ])

          setStudentProfile(await profileRes.json())
          setEngagement(await engagementRes.json())
          setProblems(await problemsRes.json())
        }

        if (user.role === 'INSTRUCTOR') {
          const response = await fetch(`${API_BASE}/instructor/dashboard`)
          setInstructorDashboard(await response.json())
        }

        if (user.role === 'ADMIN') {
          const response = await fetch(`${API_BASE}/admin/problems`)
          setProblems(await response.json())
        }
      } catch {
        setMessage('Unable to fetch dashboard data. Ensure backend is running on port 8080.')
      }
    }

    loadData()
  }, [user])

  const login = async (event) => {
    event.preventDefault()
    setLoading(true)
    setMessage('')

    try {
      const response = await fetch(`${API_BASE}/login`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ email, password }),
      })

      if (!response.ok) {
        setMessage('Invalid credentials')
        setLoading(false)
        return
      }

      const payload = await response.json()
      setUser(payload)
    } catch {
      setMessage('Backend unavailable. Start Spring Boot server first.')
    }

    setLoading(false)
  }

  const submitProblem = async (event) => {
    event.preventDefault()

    if (!submissionForm.problemId) {
      setMessage('Select a problem before submitting.')
      return
    }

    const response = await fetch(`${API_BASE}/submissions`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        studentId: user.id,
        problemId: Number(submissionForm.problemId),
        status: submissionForm.status,
      }),
    })

    if (!response.ok) {
      setMessage('Failed to record submission.')
      return
    }

    const engagementRes = await fetch(`${API_BASE}/engagement/${user.id}`)
    setEngagement(await engagementRes.json())
    setMessage('Submission saved and engagement score updated.')
  }

  const createProblem = async (event) => {
    event.preventDefault()

    const response = await fetch(`${API_BASE}/admin/problems`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(adminProblem),
    })

    if (!response.ok) {
      setMessage('Failed to create problem.')
      return
    }

    const listRes = await fetch(`${API_BASE}/admin/problems`)
    setProblems(await listRes.json())
    setAdminProblem({ title: '', difficulty: 'EASY' })
    setMessage('Problem created.')
  }

  const createStudent = async (event) => {
    event.preventDefault()

    const response = await fetch(`${API_BASE}/admin/students`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(adminStudent),
    })

    if (!response.ok) {
      setMessage('Failed to create student/user.')
      return
    }

    setAdminStudent({ name: '', email: '', password: '', role: 'STUDENT' })
    setMessage('User created.')
  }

  const logout = () => {
    setUser(null)
    setMessage('')
    setStudentProfile(null)
    setEngagement(null)
    setInstructorDashboard(null)
  }

  return (
    <div className="page">
      <main className="container">
        <header className="topbar">
          <h1>Student Social Analyser</h1>
          <div>
            <strong>{roleTitle}</strong>
            {user ? <button onClick={logout}>Logout</button> : null}
          </div>
        </header>

        {!user ? (
          <section className="panel">
            <h2>Login</h2>
            <p>Sample users: admin@ssa.local / instructor@ssa.local / student1@ssa.local</p>
            <form onSubmit={login} className="grid two-col">
              <label>
                Email
                <input value={email} onChange={(e) => setEmail(e.target.value)} required />
              </label>
              <label>
                Password
                <input
                  type="password"
                  value={password}
                  onChange={(e) => setPassword(e.target.value)}
                  required
                />
              </label>
              <button type="submit" disabled={loading}>
                {loading ? 'Logging in...' : 'Login'}
              </button>
            </form>
          </section>
        ) : null}

        {user?.role === 'STUDENT' ? (
          <>
            <section className="panel stats">
              <article>
                <h3>Student</h3>
                <p>{studentProfile?.name}</p>
              </article>
              <article>
                <h3>Total Score</h3>
                <p>{engagement?.totalScore ?? '-'}</p>
              </article>
              <article>
                <h3>Risk Level</h3>
                <p>{engagement?.riskLevel ?? '-'}</p>
              </article>
            </section>

            <section className="panel">
              <h2>Submit Problem Attempt</h2>
              <form className="grid three-col" onSubmit={submitProblem}>
                <label>
                  Problem
                  <select
                    value={submissionForm.problemId}
                    onChange={(e) => setSubmissionForm({ ...submissionForm, problemId: e.target.value })}
                    required
                  >
                    <option value="">Select</option>
                    {problems.map((problem) => (
                      <option value={problem.id} key={problem.id}>
                        {problem.title} ({problem.difficulty})
                      </option>
                    ))}
                  </select>
                </label>
                <label>
                  Status
                  <select
                    value={submissionForm.status}
                    onChange={(e) => setSubmissionForm({ ...submissionForm, status: e.target.value })}
                  >
                    <option value="ACCEPTED">ACCEPTED</option>
                    <option value="REJECTED">REJECTED</option>
                  </select>
                </label>
                <button type="submit">Record Submission</button>
              </form>
            </section>
          </>
        ) : null}

        {user?.role === 'INSTRUCTOR' ? (
          <>
            <section className="panel stats">
              <article>
                <h3>Total Students</h3>
                <p>{instructorDashboard?.totalStudents ?? '-'}</p>
              </article>
              <article>
                <h3>High Risk</h3>
                <p>{instructorDashboard?.highRiskStudents ?? '-'}</p>
              </article>
              <article>
                <h3>Medium Risk</h3>
                <p>{instructorDashboard?.mediumRiskStudents ?? '-'}</p>
              </article>
              <article>
                <h3>Low Risk</h3>
                <p>{instructorDashboard?.lowRiskStudents ?? '-'}</p>
              </article>
            </section>

            <section className="panel">
              <h2>High Risk Students</h2>
              <ul>
                {(instructorDashboard?.highRiskList ?? []).map((student) => (
                  <li key={student.id}>
                    {student.name} ({student.email}) - Score {student.score}
                  </li>
                ))}
              </ul>
            </section>

            <section className="panel">
              <h2>Weekly Submission Trends</h2>
              <ul>
                {(instructorDashboard?.weeklySubmissionTrends ?? []).map((trend) => (
                  <li key={trend.week}>
                    {trend.week}: {trend.submissions} submissions
                  </li>
                ))}
              </ul>
            </section>
          </>
        ) : null}

        {user?.role === 'ADMIN' ? (
          <>
            <section className="panel">
              <h2>Create Student/User</h2>
              <form onSubmit={createStudent} className="grid four-col">
                <label>
                  Name
                  <input
                    value={adminStudent.name}
                    onChange={(e) => setAdminStudent({ ...adminStudent, name: e.target.value })}
                    required
                  />
                </label>
                <label>
                  Email
                  <input
                    type="email"
                    value={adminStudent.email}
                    onChange={(e) => setAdminStudent({ ...adminStudent, email: e.target.value })}
                    required
                  />
                </label>
                <label>
                  Password
                  <input
                    value={adminStudent.password}
                    onChange={(e) => setAdminStudent({ ...adminStudent, password: e.target.value })}
                    required
                  />
                </label>
                <label>
                  Role
                  <select
                    value={adminStudent.role}
                    onChange={(e) => setAdminStudent({ ...adminStudent, role: e.target.value })}
                  >
                    <option value="STUDENT">STUDENT</option>
                    <option value="INSTRUCTOR">INSTRUCTOR</option>
                    <option value="ADMIN">ADMIN</option>
                  </select>
                </label>
                <button type="submit">Create User</button>
              </form>
            </section>

            <section className="panel">
              <h2>Create Problem</h2>
              <form onSubmit={createProblem} className="grid three-col">
                <label>
                  Title
                  <input
                    value={adminProblem.title}
                    onChange={(e) => setAdminProblem({ ...adminProblem, title: e.target.value })}
                    required
                  />
                </label>
                <label>
                  Difficulty
                  <select
                    value={adminProblem.difficulty}
                    onChange={(e) => setAdminProblem({ ...adminProblem, difficulty: e.target.value })}
                  >
                    <option value="EASY">EASY</option>
                    <option value="MEDIUM">MEDIUM</option>
                    <option value="HARD">HARD</option>
                  </select>
                </label>
                <button type="submit">Create Problem</button>
              </form>

              <h3>Problem List</h3>
              <ul>
                {problems.map((problem) => (
                  <li key={problem.id}>
                    {problem.title} - {problem.difficulty}
                  </li>
                ))}
              </ul>
            </section>
          </>
        ) : null}

        {message ? <p className="message">{message}</p> : null}
      </main>
    </div>
  )
}

export default App
