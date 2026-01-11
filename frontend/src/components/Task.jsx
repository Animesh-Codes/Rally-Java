import React, { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import { fetchTasks, createTask, updateTask, deleteTask } from '../api';
import TaskForm from './TaskForm';

function Task({ taskListId }) {
    const [tasks, setTasks] = useState([]);
    const [editing, setEditing] = useState(null);
    const [showForm, setShowForm] = useState(false);

    const loadTasks = async () => {
        try {
            const response = await fetchTasks(taskListId);
            setTasks(response.data);
        } catch (err) {
            console.error('Failed to fetch tasks', err);
        }
    };

    useEffect(() => {
        if (taskListId) loadTasks();
    }, [taskListId]);

    const handleCreate = async (data) => {
        try {
            const payload = { ...data };
            if (payload.dueDate && !payload.dueDate.includes('T')) {
                payload.dueDate = `${payload.dueDate}T00:00:00`;
            }
            console.log('Creating task with payload:', payload);
            await createTask(taskListId, payload);
            await loadTasks();
        } catch (err) {
            console.error('Create task failed', err.response ? err.response.data : err);
        }
    };

    const handleUpdate = async (id, data) => {
        try {
            const payload = { ...data, id: id };
            if (payload.dueDate && !payload.dueDate.includes('T')) {
                payload.dueDate = `${payload.dueDate}T00:00:00`;
            }
            console.log('Updating task with payload:', payload);
            await updateTask(taskListId, id, payload);
            await loadTasks();
        } catch (err) {
            console.error('Update task failed', err.response ? err.response.data : err);
        }
    };

    const handleDelete = async (id) => {
        if (!window.confirm('Delete this task?')) return;
        try {
            await deleteTask(taskListId, id);
            await loadTasks();
        } catch (err) {
            console.error('Delete task failed', err);
        }
    };

    const handleStatusCycle = async (task) => {
        const statuses = ['OPEN', 'IN_PROGRESS', 'CLOSED'];
        const currentStatus = task.status || 'OPEN';
        // 'DONE' maps to 'CLOSED' in new logic, handle compatibility
        const normalizedCurrent = currentStatus === 'DONE' ? 'CLOSED' : currentStatus;

        const currentIndex = statuses.indexOf(normalizedCurrent);
        const nextStatus = statuses[(currentIndex + 1) % statuses.length];

        try {
            const payload = { ...task, status: nextStatus };
            // Ensure date format is correct for update
            if (payload.dueDate && !payload.dueDate.includes('T')) {
                payload.dueDate = `${payload.dueDate}T00:00:00`;
            }
            await updateTask(taskListId, task.id, payload);
            await loadTasks();
        } catch (err) {
            console.error('Status update failed', err);
        }
    };

    // Calculate progress: if no tasks, consider it 100% complete per user request.
    const completedCount = tasks.filter(t => t.status && (t.status === 'CLOSED' || t.status === 'DONE')).length;
    const progress = tasks.length === 0 ? 100 : Math.round((completedCount / tasks.length) * 100);

    return (
        <div className="task-container">
            <Link to="/" className="btn-secondary" style={{
                position: 'absolute',
                top: '1rem',
                left: '1rem',
                textDecoration: 'none',
                zIndex: 10
            }}>&larr; Back to Lists</Link>
            <h3>Tasks</h3>

            {/* Percentage Progress Bar */}
            <div className="task-progress" style={{ marginBottom: '1.5rem' }}>
                <div style={{ display: 'flex', justifyContent: 'space-between', marginBottom: '0.25rem' }}>
                    <span style={{ fontSize: '0.9rem', color: 'var(--text-secondary)' }}>Progress</span>
                    <span style={{ fontSize: '0.9rem', fontWeight: 'bold' }}>{progress}%</span>
                </div>
                <progress value={progress} max="100" style={{ width: '100%', height: '8px', borderRadius: '4px' }}></progress>
            </div>

            <button className="btn-primary" style={{ marginBottom: '1rem' }} onClick={() => { setEditing(null); setShowForm(true); }}>
                Add Task
            </button>

            {showForm && (
                <TaskForm
                    initialData={editing ? editing : { title: '', description: '', dueDate: '', priority: 'LOW', status: 'OPEN' }}
                    onSubmit={(data) => {
                        if (editing) {
                            handleUpdate(editing.id, data);
                        } else {
                            handleCreate(data);
                        }
                        setShowForm(false);
                        setEditing(null);
                    }}
                    onCancel={() => { setShowForm(false); setEditing(null); }}
                />
            )}

            <ul className="task-list">
                {tasks.map((task) => (
                    <li key={task.id} className="task-item" style={{
                        background: 'var(--surface-color)',
                        padding: '1rem',
                        borderRadius: 'var(--radius-md)',
                        marginBottom: '0.75rem',
                        display: 'flex',
                        justifyContent: 'space-between',
                        alignItems: 'flex-start',
                        border: '1px solid var(--surface-border)'
                    }}>
                        <div style={{ flex: 1 }}>
                            <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem', marginBottom: '0.25rem' }}>
                                <span className="task-title" style={{ fontSize: '1.1rem', fontWeight: '600' }}>{task.title}</span>
                                <span
                                    className={`badge status-${task.status ? task.status.toLowerCase() : 'open'}`}
                                    onClick={() => handleStatusCycle(task)}
                                    title="Click to change status"
                                    style={{
                                        fontSize: '0.75rem',
                                        padding: '0.2rem 0.5rem',
                                        borderRadius: '4px',
                                        background: 'rgba(255,255,255,0.1)',
                                        textTransform: 'uppercase',
                                        cursor: 'pointer',
                                        userSelect: 'none'
                                    }}>
                                    {task.status || 'OPEN'}
                                </span>
                                <span className={`badge priority-${task.priority ? task.priority.toLowerCase() : 'low'}`} style={{
                                    fontSize: '0.75rem',
                                    padding: '0.2rem 0.5rem',
                                    borderRadius: '4px',
                                    border: '1px solid rgba(255,255,255,0.2)',
                                    textTransform: 'uppercase'
                                }}>
                                    {task.priority || 'LOW'}
                                </span>
                            </div>

                            {task.description && <p className="task-description" style={{ marginBottom: '0.5rem' }}>{task.description}</p>}

                            {task.dueDate && (
                                <div style={{ fontSize: '0.85rem', color: 'var(--text-secondary)' }}>
                                    Due: {task.dueDate}
                                </div>
                            )}
                        </div>

                        <div className="actions" style={{ display: 'flex', gap: '0.5rem', marginLeft: '1rem' }}>
                            <button className="btn-secondary" style={{ padding: '0.4rem 0.8rem', fontSize: '0.85rem' }} onClick={() => { setEditing(task); setShowForm(true); }}>Edit</button>
                            <button className="btn-danger" style={{ padding: '0.4rem 0.8rem', fontSize: '0.85rem', background: 'transparent', border: '1px solid var(--danger-color)', color: 'var(--danger-color)' }} onClick={() => handleDelete(task.id)}>Delete</button>
                        </div>
                    </li>
                ))}
                {tasks.length === 0 && <p style={{ color: 'var(--text-secondary)', fontStyle: 'italic' }}>No tasks in this list.</p>}
            </ul>
        </div>
    );
}

export default Task;
