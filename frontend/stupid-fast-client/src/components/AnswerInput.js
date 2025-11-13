import React, { useState, useEffect, useRef } from 'react';

const AnswerInput = ({ onSubmit, disabled }) => {
  const [answer, setAnswer] = useState('');
  const inputRef = useRef(null);

  useEffect(() => {
    if (inputRef.current) {
      inputRef.current.focus();
    }
  }, []);

  const handleSubmit = (e) => {
    e.preventDefault();
    if (!disabled && answer.trim() !== '') {
      onSubmit(answer);
      setAnswer('');
    }
  };

  return (
    <form onSubmit={handleSubmit} className="answer-form">
      <input
        ref={inputRef}
        type="text"
        value={answer}
        onChange={(e) => setAnswer(e.target.value)}
        disabled={disabled}
        placeholder="Type your (wrong) answer..."
        autoFocus
      />
      <button type="submit" disabled={disabled || answer.trim() === ''}>
        Submit
      </button>
    </form>
  );
};

export default AnswerInput;