import React, { useState, useEffect, useContext } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import axiosConfig from '../api/axiosConfig';
import { AuthContext } from '../context/AuthContext';

const Checkout = () => {
    const { routeId } = useParams();
    const navigate = useNavigate();
    const { user } = useContext(AuthContext);
    const [route, setRoute] = useState(null);
    const [loading, setLoading] = useState(true);
    const [processing, setProcessing] = useState(false);
    const [error, setError] = useState('');
    const [success, setSuccess] = useState('');
    const [cardNumber, setCardNumber] = useState('');
    const [expiry, setExpiry] = useState('');
    const [cvv, setCvv] = useState('');

    useEffect(() => {
        axiosConfig.get(`/routes/${routeId}`)
            .then(res => {
                setRoute(res.data);
                setLoading(false);
            })
            .catch(err => {
                setError('Failed to fetch route details.');
                setLoading(false);
            });
    }, [routeId]);

    const handlePayment = async (e) => {
        e.preventDefault();
        if (!user || !user.id) {
            setError("You must be logged in to book tickets.");
            return;
        }
        setProcessing(true);
        setError('');
        
        try {
            // 1. Create the Ticket
            const ticketRes = await axiosConfig.post('/tickets/book', {
                userId: user.id,
                routeId: routeId,
                seatNumber: 'A12' // Mock seat
            });
            const ticketId = ticketRes.data.id;
            const amount = ticketRes.data.price;

            // 2. Process Payment
            await axiosConfig.post('/payments/process', {
                ticketId,
                amount
            });

            setSuccess('Payment successful! Your ticket has been booked and an email receipt has been sent.');
            setTimeout(() => {
                navigate('/profile');
            }, 3000);
        } catch (err) {
            console.error(err);
            setError('Payment processing failed. Please try again.');
        } finally {
            setProcessing(false);
        }
    };

    if (loading) return <div style={{ textAlign: 'center', marginTop: '4rem', color: 'white' }}>Loading Checkout securely...</div>;
    if (!route) return <div style={{ color: 'var(--error)' }}>{error}</div>;

    return (
        <div style={{ width: '100%', maxWidth: '600px', display: 'flex', flexDirection: 'column', gap: '2rem' }}>
            <div className="glass" style={{ padding: '2rem' }}>
                <h1 className="text-gradient" style={{ marginBottom: '1.5rem' }}>Secure Checkout</h1>
                
                <div style={{ background: 'rgba(0,0,0,0.3)', padding: '1.5rem', borderRadius: '8px', marginBottom: '2rem' }}>
                    <h3 style={{ color: 'var(--text-main)', marginBottom: '0.5rem' }}>Order Summary</h3>
                    <p style={{ color: 'var(--text-muted)' }}>Train: {route.train.name} (#{route.train.trainNumber})</p>
                    <p style={{ color: 'var(--text-muted)' }}>From: {route.sourceStation.name}</p>
                    <p style={{ color: 'var(--text-muted)' }}>To: {route.destinationStation.name}</p>
                    <hr style={{ borderColor: 'var(--border-color)', margin: '1rem 0' }} />
                    <h2 style={{ color: 'var(--success)' }}>Total: $45.50</h2>
                </div>

                {success ? (
                    <div style={{ color: 'var(--success)', padding: '1rem', background: 'rgba(16, 185, 129, 0.1)', borderRadius: '8px', border: '1px solid var(--success)' }}>
                        {success} <br/><br/>Redirecting to your profile...
                    </div>
                ) : (
                    <form className="auth-form" onSubmit={handlePayment}>
                        <div className="form-group">
                            <label>Card Number (Simulation)</label>
                            <input type="text" placeholder="1234 5678 9101 1121" value={cardNumber} onChange={e => setCardNumber(e.target.value)} required />
                        </div>
                        <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: '1rem' }}>
                            <div className="form-group">
                                <label>Expiry Date</label>
                                <input type="text" placeholder="MM/YY" value={expiry} onChange={e => setExpiry(e.target.value)} required />
                            </div>
                            <div className="form-group">
                                <label>CVV</label>
                                <input type="text" placeholder="123" value={cvv} onChange={e => setCvv(e.target.value)} required />
                            </div>
                        </div>
                        {error && <div style={{ color: 'var(--error)', fontSize: '0.875rem' }}>{error}</div>}
                        <button type="submit" disabled={processing} style={{ marginTop: '1rem' }}>
                            {processing ? 'Processing Securely...' : `Pay $45.50`}
                        </button>
                    </form>
                )}
            </div>
        </div>
    );
};

export default Checkout;
