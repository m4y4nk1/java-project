import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import axiosConfig from '../api/axiosConfig';

const Dashboard = () => {
    const navigate = useNavigate();
    const [stations, setStations] = useState([]);
    const [sourceId, setSourceId] = useState('');
    const [destinationId, setDestinationId] = useState('');
    const [routes, setRoutes] = useState([]);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState('');

    const fetchStations = async () => {
        try {
            const response = await axiosConfig.get('/stations');
            setStations(response.data);
        } catch (err) {
            console.error('Failed to fetch stations', err);
        }
    };

    const fetchRoutes = async () => {
        try {
            const response = await axiosConfig.get(`/routes/search?sourceId=${sourceId}&destinationId=${destinationId}`);
            setRoutes(response.data);
            if(response.data.length === 0){
                setError('No routes found between these stations.');
            } else {
                setError('');
            }
        } catch (err) {
            setError(err.response?.data?.message || 'Failed to fetch routes.');
            setRoutes([]);
        }
    };

    useEffect(() => {
        fetchStations();
    }, []);

    useEffect(() => {
        let interval;
        if (sourceId && destinationId && sourceId !== destinationId) {
            // Initial fetch
            fetchRoutes();
            // Polling every 5 seconds
            interval = setInterval(fetchRoutes, 5000);
        }
        return () => {
            if (interval) clearInterval(interval);
        };
        // eslint-disable-next-line react-hooks/exhaustive-deps
    }, [sourceId, destinationId]);

    const handleSearch = (e) => {
        e.preventDefault();
        if (sourceId === destinationId) {
            setError('Source and Destination cannot be the same!');
            setRoutes([]);
            return;
        }
        setLoading(true);
        fetchRoutes().finally(() => setLoading(false));
    };

    const formatTime = (timeString) => {
        const d = new Date(timeString);
        return d.toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });
    };

    const getStatusStyle = (status) => {
        if (!status) return { color: 'var(--text-muted)' };
        if (status.includes('ON TIME')) return { color: 'var(--success)', fontWeight: 'bold' };
        if (status.includes('DELAYED')) return { color: 'var(--error)', fontWeight: 'bold' };
        return { color: 'var(--secondary)', fontWeight: 'bold' };
    };

    return (
        <div style={{ width: '100%', maxWidth: '900px', display: 'flex', flexDirection: 'column', gap: '2rem' }}>
            <div className="glass" style={{ padding: '2rem' }}>
                <h1 className="text-gradient" style={{ marginBottom: '1rem' }}>Find Train Routes</h1>
                <form className="auth-form" onSubmit={handleSearch} style={{ display: 'grid', gridTemplateColumns: '1fr 1fr auto', gap: '1rem', alignItems: 'end' }}>
                    <div className="form-group">
                        <label>Source Station</label>
                        <select 
                            value={sourceId} 
                            onChange={(e) => setSourceId(e.target.value)} 
                            required
                            style={{ padding: '12px 16px', background: 'rgba(15, 23, 42, 0.6)', color: 'white', borderRadius: '8px', border: '1px solid var(--border-color)', outline: 'none' }}
                        >
                            <option value="" disabled>Select Source</option>
                            {stations.map(st => (
                                <option key={st.id} value={st.id}>{st.name} ({st.locationCode})</option>
                            ))}
                        </select>
                    </div>
                    <div className="form-group">
                        <label>Destination Station</label>
                        <select 
                            value={destinationId} 
                            onChange={(e) => setDestinationId(e.target.value)} 
                            required
                            style={{ padding: '12px 16px', background: 'rgba(15, 23, 42, 0.6)', color: 'white', borderRadius: '8px', border: '1px solid var(--border-color)', outline: 'none' }}
                        >
                            <option value="" disabled>Select Destination</option>
                            {stations.map(st => (
                                <option key={st.id} value={st.id}>{st.name} ({st.locationCode})</option>
                            ))}
                        </select>
                    </div>
                    <button type="submit" disabled={loading} style={{ height: '45px' }}>
                        {loading ? 'Searching...' : 'Search'}
                    </button>
                </form>
                {error && <div style={{color: 'var(--error)', marginTop: '1rem', fontSize: '0.875rem'}}>{error}</div>}
            </div>

            {routes.length > 0 && (
                <div className="glass" style={{ padding: '2rem' }}>
                    <h2 style={{ marginBottom: '1.5rem', color: 'var(--text-main)' }}>Available Routes <span style={{fontSize: '0.8rem', color: 'var(--primary)', fontWeight: 'normal'}}>(Live Updates)</span></h2>
                    <div style={{ display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
                        {routes.map(route => (
                            <div key={route.id} style={{ display: 'flex', flexDirection: 'column', overflow: 'hidden', background: 'rgba(0,0,0,0.3)', borderRadius: '12px', border: '1px solid var(--border-color)' }}>
                                {route.train.imageUrl && (
                                    <div style={{ width: '100%', height: '180px', backgroundImage: `url(${route.train.imageUrl})`, backgroundSize: 'cover', backgroundPosition: 'center' }}></div>
                                )}
                                <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', padding: '1.5rem' }}>
                                    <div>
                                        <div style={{ fontSize: '1.2rem', fontWeight: 'bold', color: 'var(--primary)', display: 'flex', alignItems: 'center', gap: '1rem' }}>
                                            <span>{route.train.name} <span style={{ fontSize: '0.9rem', color: 'var(--text-muted)' }}>#{route.train.trainNumber}</span></span>
                                            <span style={{ fontSize: '0.9rem', padding: '4px 8px', background: 'rgba(0,0,0,0.5)', borderRadius: '4px', ...getStatusStyle(route.status)}}>
                                                {route.status || 'ON TIME'}
                                            </span>
                                        </div>
                                        <div style={{ display: 'flex', gap: '3rem', marginTop: '1rem', color: 'var(--text-main)' }}>
                                            <div>
                                                <div style={{ fontSize: '0.85rem', color: 'var(--text-muted)' }}>DEPARTURE</div>
                                                <div style={{ fontSize: '1.2rem' }}>{formatTime(route.departureTime)}</div>
                                                <div style={{ fontWeight: '600', color: 'var(--text-main)' }}>{route.sourceStation.name}</div>
                                            </div>
                                            <div>
                                                <div style={{ fontSize: '0.85rem', color: 'var(--text-muted)' }}>ARRIVAL</div>
                                                <div style={{ fontSize: '1.2rem' }}>{formatTime(route.arrivalTime)}</div>
                                                <div style={{ fontWeight: '600', color: 'var(--text-main)' }}>{route.destinationStation.name}</div>
                                            </div>
                                        </div>
                                    </div>
                                    <div style={{ display: 'flex', flexDirection: 'column', alignItems: 'flex-end', gap: '1rem' }}>
                                        <div style={{ fontSize: '1.5rem', fontWeight: 'bold', color: 'var(--success)' }}>$45.50</div>
                                        <button 
                                            style={{ padding: '10px 24px', fontSize: '1rem' }}
                                            onClick={() => navigate(`/checkout/${route.id}`)}
                                        >
                                            Book Ticket
                                        </button>
                                    </div>
                                </div>
                            </div>
                        ))}
                    </div>
                </div>
            )}
        </div>
    );
};

export default Dashboard;
