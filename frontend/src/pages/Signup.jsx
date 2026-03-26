import React, { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import axiosConfig from '../api/axiosConfig';

const Signup = () => {
    const [name, setName] = useState('');
    const [email, setEmail] = useState('');
    const [password, setPassword] = useState('');
    const [error, setError] = useState('');
    const [success, setSuccess] = useState('');
    const [loading, setLoading] = useState(false);
    
    const navigate = useNavigate();

    const handleSignup = async (e) => {
        e.preventDefault();
        setError('');
        setSuccess('');
        setLoading(true);

        try {
            const response = await axiosConfig.post('/auth/signup', { name, email, password });
            setSuccess('Registration successful! Redirecting to login...');
            setTimeout(() => {
                navigate('/login');
            }, 2000);
        } catch (err) {
            setError(err.response?.data?.message || 'Registration failed. Please try again.');
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="auth-container glass">
            <div className="auth-header">
                <h1 className="text-gradient">Create Account</h1>
                <p style={{color: 'var(--text-muted)'}}>Join RailNav to search train routes instantly.</p>
            </div>
            {error && <div style={{color: 'var(--error)', fontSize: '0.875rem'}}>{error}</div>}
            {success && <div style={{color: 'var(--success)', fontSize: '0.875rem'}}>{success}</div>}
            <form className="auth-form" onSubmit={handleSignup}>
                <div className="form-group">
                    <label>Full Name</label>
                    <input 
                        type="text" 
                        value={name} 
                        onChange={(e) => setName(e.target.value)} 
                        required 
                        placeholder="John Doe"
                    />
                </div>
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
                        placeholder="Create a strong password"
                    />
                </div>
                <button type="submit" disabled={loading}>
                    {loading ? 'Registering...' : 'Sign Up'}
                </button>
            </form>
            <div className="auth-footer">
                Already have an account? <Link to="/login">Log in here</Link>
            </div>
        </div>
    );
};

export default Signup;
