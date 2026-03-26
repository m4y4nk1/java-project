import React, { useState, useEffect, useContext } from 'react';
import { AuthContext } from '../context/AuthContext';
import axiosConfig from '../api/axiosConfig';

const Profile = () => {
    const { user } = useContext(AuthContext);
    const [tickets, setTickets] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState('');

    useEffect(() => {
        if (!user) {
            setLoading(false);
            return;
        }
        if (user && user.id) {
            axiosConfig.get(`/tickets/user/${user.id}`)
                .then(res => {
                    setTickets(res.data);
                    setLoading(false);
                })
                .catch(err => {
                    setError('Failed to fetch your tickets.');
                    setLoading(false);
                });
        }
    }, [user]);

    const formatTime = (timeString) => {
        const d = new Date(timeString);
        return d.toLocaleDateString() + " " + d.toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });
    };

    if (loading) return <div style={{ textAlign: 'center', marginTop: '4rem', color: 'white' }}>Loading Profile...</div>;

    return (
        <div style={{ width: '100%', maxWidth: '900px', display: 'flex', flexDirection: 'column', gap: '2rem' }}>
            <div className="glass" style={{ padding: '2rem', display: 'flex', flexDirection: 'column', gap: '0.5rem' }}>
                <h1 className="text-gradient" style={{ marginBottom: '1rem' }}>User Profile</h1>
                <h3 style={{ color: 'white' }}>Name: <span style={{ color: 'var(--text-main)', fontWeight: 'normal' }}>{user.name}</span></h3>
                <h3 style={{ color: 'white' }}>Email: <span style={{ color: 'var(--text-main)', fontWeight: 'normal' }}>{user.email}</span></h3>
            </div>

            <div className="glass" style={{ padding: '2rem' }}>
                <h2 style={{ marginBottom: '1.5rem', color: 'var(--text-main)' }}>Your Bookings</h2>
                {error && <div style={{ color: 'var(--error)', marginBottom: '1rem' }}>{error}</div>}
                
                {tickets.length === 0 ? (
                    <div style={{ color: 'var(--text-muted)' }}>You have not booked any tickets yet.</div>
                ) : (
                    <div style={{ display: 'flex', flexDirection: 'column', gap: '1rem' }}>
                        {tickets.map(ticket => (
                            <div key={ticket.id} style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', padding: '1.5rem', background: 'rgba(0,0,0,0.3)', borderRadius: '12px', border: '1px solid var(--primary)' }}>
                                <div>
                                    <div style={{ fontSize: '1.2rem', fontWeight: 'bold', color: 'var(--primary)', marginBottom: '0.5rem' }}>
                                        Ticket #{ticket.id} - ${ticket.price.toFixed(2)}
                                    </div>
                                    <div style={{ color: 'var(--text-main)' }}>
                                        <strong>Route:</strong> {ticket.route.sourceStation.name} &rarr; {ticket.route.destinationStation.name}
                                    </div>
                                    <div style={{ color: 'var(--text-main)' }}>
                                        <strong>Train:</strong> {ticket.route.train.name} (#{ticket.route.train.trainNumber})
                                    </div>
                                    <div style={{ color: 'var(--text-main)' }}>
                                        <strong>Seat:</strong> {ticket.seatNumber}
                                    </div>
                                    <div style={{ color: 'var(--text-muted)', fontSize: '0.85rem', marginTop: '0.5rem' }}>
                                        Departs: {formatTime(ticket.route.departureTime)}
                                    </div>
                                </div>
                                <div style={{ display: 'flex', flexDirection: 'column', alignItems: 'flex-end', gap: '0.5rem' }}>
                                    <span style={{ padding: '4px 12px', background: 'var(--success)', color: 'white', borderRadius: '4px', fontSize: '0.85rem', fontWeight: 'bold' }}>CONFIRMED</span>
                                    <span style={{ fontSize: '0.8rem', color: 'var(--text-muted)' }}>Booked on: {formatTime(ticket.bookingTime)}</span>
                                </div>
                            </div>
                        ))}
                    </div>
                )}
            </div>
        </div>
    );
};

export default Profile;
