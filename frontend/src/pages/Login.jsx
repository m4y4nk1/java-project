import React, { useState, useContext } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import axiosConfig from '../api/axiosConfig';
import { AuthContext } from '../context/AuthContext';

const Login = () => {
    const [email, setEmail] = useState('');
    const [password, setPassword] = useState('');
    const [error, setError] = useState('');
    const [loading, setLoading] = useState(false);
    
    const { login } = useContext(AuthContext);
    const navigate = useNavigate();

    const handleLogin = async (e) => {
        e.preventDefault();
        setError('');
        setLoading(true);

        try {
            const response = await axiosConfig.post('/auth/login', { email, password });
            await login(response.data.accessToken);
            navigate('/dashboard');
        } catch (err) {
            setError(err.response?.data?.message || 'Login failed. Please check credentials.');
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="auth-container glass">
            <div className="auth-header">
                <h1 className="text-gradient">Welcome Back</h1>
                <p style={{color: 'var(--text-muted)'}}>Log in to access your Train Navigation dashboard.</p>
            </div>
            {error && <div style={{color: 'var(--error)', fontSize: '0.875rem'}}>{error}</div>}
            <form className="auth-form" onSubmit={handleLogin}>
                <div className="form-group">
                    <label>Email</label>
                    <input 
                        type="email" 
                        value={email} 
                        onChange={(e) => setEmail(e.target.value)} 
                        required 
                        placeholder="you@example.com"
                    />
                </div>
                <div className="form-group">
                    <label>Password</label>
                    <input 
                        type="password" 
                        value={password} 
                        onChange={(e) => setPassword(e.target.value)} 
                        required 
                        placeholder="Enter your password"
                    />
                </div>
                <button type="submit" disabled={loading}>
                    {loading ? 'Logging in...' : 'Log In'}
                </button>
            </form>
            <div className="auth-footer">
                Don't have an account? <Link to="/signup">Sign up here</Link>
            </div>
        </div>
    );
};

export default Login;
