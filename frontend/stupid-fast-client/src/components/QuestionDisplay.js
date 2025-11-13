import React from 'react';

const QuestionDisplay = ({ question }) => {
  if (!question) return null;

  return (
    <div className="question-display">
      <h2>{question.text}</h2>
    </div>
  );
};

export default QuestionDisplay;