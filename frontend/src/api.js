import axios from 'axios';

const api = axios.create({
  baseURL: 'http://localhost:8080', // backend base URL without /api prefix
  headers: {
    'Content-Type': 'application/json',
  },
});

// TaskList APIs (backend uses /task-lists)
export const fetchTaskLists = () => api.get('/task-lists');
export const createTaskList = (data) => api.post('/task-lists', data);
export const updateTaskList = (id, data) => api.put(`/task-lists/${id}`, data);
export const deleteTaskList = (id) => api.delete(`/task-lists/${id}`);

// Task APIs (nested under a tasklist, backend uses /task-lists/{task_list_id}/tasks)
export const fetchTasks = (taskListId) => api.get(`/task-lists/${taskListId}/tasks`);
export const createTask = (taskListId, data) => api.post(`/task-lists/${taskListId}/tasks`, data);
export const updateTask = (taskListId, taskId, data) => api.put(`/task-lists/${taskListId}/tasks/${taskId}`, data);
export const deleteTask = (taskListId, taskId) => api.delete(`/task-lists/${taskListId}/tasks/${taskId}`);
