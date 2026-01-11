import React from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate, useParams } from 'react-router-dom';
import TaskList from './components/TaskList';
import Task from './components/Task';
import './App.css';

function App() {
  return (
    <Router>
      <Routes>
        <Route path="/" element={<TaskList />} />
        <Route path="/tasklist/:id" element={<TaskWrapper />} />
        {/* Redirect any unknown routes to home */}
        <Route path="*" element={<Navigate to="/" replace />} />
      </Routes>
    </Router>
  );
}

// Wrapper component to extract the taskListId param and pass to Task component
function TaskWrapper() {
  const { id } = useParams();
  return <Task taskListId={id} />;
}

export default App;
