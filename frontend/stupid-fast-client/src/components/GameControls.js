import React from 'react';

const GameControls = ({ onStart }) => {
  return (
    <div className="game-controls">
      <button onClick={onStart} className="start-button">
        Start Game
      </button>
    </div>
  );
};

export default GameControls;