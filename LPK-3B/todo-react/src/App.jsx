import { useState, useEffect } from "react";
import TodoForm from "./components/TodoForm";
import TodoList from "./components/TodoList";
import TodoStats from "./components/TodoStats";
import "./App.css";

export default function App() {
  const [todos, setTodos] = useState([]);
  const [filter, setFilter] = useState("semua");

  useEffect(() => {
    const saved = JSON.parse(localStorage.getItem("todos")) || [];
    setTodos(saved);
  }, []);

  useEffect(() => {
    localStorage.setItem("todos", JSON.stringify(todos));
  }, [todos]);

  const tambah = (teks) => {
    setTodos([...todos, { id: Date.now(), teks, selesai: false }]);
  };

  const hapus = (id) => {
    setTodos(todos.filter((t) => t.id !== id));
  };

  const toggle = (id) => {
    setTodos(todos.map((t) =>
      t.id === id ? { ...t, selesai: !t.selesai } : t
    ));
  };

  const filteredTodos = todos.filter((t) => {
    if (filter === "belum") return !t.selesai;
    if (filter === "selesai") return t.selesai;
    return true;
  });

  return (
    <div className="app">
      <h1>✨ To-Do List Pro</h1>
      <TodoForm onTambah={tambah} />
      <TodoStats todos={todos} />
      
      <div className="filter-buttons">
        <button className={filter === "semua" ? "active" : ""} onClick={() => setFilter("semua")}>Semua</button>
        <button className={filter === "belum" ? "active" : ""} onClick={() => setFilter("belum")}>Belum</button>
        <button className={filter === "selesai" ? "active" : ""} onClick={() => setFilter("selesai")}>Selesai</button>
      </div>

      <TodoList todos={filteredTodos} onHapus={hapus} onToggle={toggle} />
      
      {todos.length > 0 && (
        <button className="clear-btn" onClick={() => setTodos([])}>Hapus Semua Tugas</button>
      )}
    </div>
  );
}