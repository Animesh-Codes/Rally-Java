import React, { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';

import { fetchTaskLists, createTaskList, updateTaskList, deleteTaskList } from '../api';
import TaskForm from './TaskForm';

function TaskList() {
    const [taskLists, setTaskLists] = useState([]);
    const [editing, setEditing] = useState(null); // holds tasklist being edited
    const [showForm, setShowForm] = useState(false);

    const loadTaskLists = async () => {
        try {
            const response = await fetchTaskLists();
            setTaskLists(response.data);
        } catch (err) {
            console.error('Failed to fetch task lists', err);
        }
    };

    useEffect(() => {
        loadTaskLists();
    }, []);
    // Create a new task list via POST API and update UI
    const handleCreate = async (data) => {
        try {
            const payload = {
                title: data.title,
                description: data.description,
                countOfTasks: 0,
                progressPercentage: 0.0,
                tasks: []
            };
            console.log('Creating task list with payload', payload);
            const response = await createTaskList(payload);
            console.log('Create response', response);
            await loadTaskLists();
        } catch (err) {
            console.error('Create failed', err);
        }
    };


    const handleUpdate = async (id, data) => {
        try {
            await updateTaskList(id, data);
            await loadTaskLists();
        } catch (err) {
            console.error('Update failed', err);
        }
    };

    const handleDelete = async (id) => {
        if (!window.confirm('Delete this task list?')) return;
        try {
            await deleteTaskList(id);
            await loadTaskLists();
        } catch (err) {
            console.error('Delete failed', err);
        }
    };

    return (
        <div className="tasklist-container">
            <h2>Task Lists</h2>
            <button className="btn-primary" onClick={() => { setEditing(null); setShowForm(true); }}>Add New List</button>
            {showForm && (
                <TaskForm
                    initialData={editing ? editing : { title: '', description: '' }}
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
            <ul className="tasklist-list">
                {taskLists.map((list) => (
                    <li key={list.id} className="tasklist-item">
                        <Link to={`/tasklist/${list.id}`} className="tasklist-link">{list.title || list.name}</Link>
                        {list.description && <p className="tasklist-description">{list.description}</p>}
                        <div className="actions">
                            <button onClick={() => { setEditing(list); setShowForm(true); }}>Edit</button>
                            <button onClick={() => handleDelete(list.id)}>Delete</button>
                        </div>
                    </li>
                ))}
            </ul>
        </div>
    );
}

export default TaskList;
