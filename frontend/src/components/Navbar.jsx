import React, { useContext } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { AuthContext } from '../context/AuthContext';

const Navbar = () => {
    const { user, logout } = useContext(AuthContext);
    const navigate = useNavigate();

    const handleLogout = () => {
        logout();
        navigate('/login');
    };

    return (
        <nav className="navbar">
            <div className="nav-brand">RailNav System</div>
            <div className="nav-links">
                {user ? (
                    <>
                        <span style={{ marginRight: '1rem', color: 'var(--text-muted)' }}>Welcome, {user.name}</span>
                        <Link to="/dashboard" style={{ marginRight: '1rem', color: 'var(--text-main)', textDecoration: 'none' }}>Dashboard</Link>
                        <Link to="/profile" style={{ marginRight: '1rem', color: 'var(--text-main)', textDecoration: 'none' }}>Profile</Link>
                        <button onClick={handleLogout} className="btn-logout" style={{ background: 'transparent', border: '1px solid var(--primary)', color: 'var(--primary)', padding: '6px 16px', borderRadius: '4px', cursor: 'pointer' }}>Logout</button>
                    </>
                ) : (
                    <>
                        <Link to="/login" style={{ marginRight: '1rem', color: 'var(--text-main)', textDecoration: 'none' }}>Login</Link>
                        <Link to="/signup" style={{ color: 'var(--text-main)', textDecoration: 'none' }}>Signup</Link>
                    </>
                )}
            </div>
        </nav>
    );
};

export default Navbar;
