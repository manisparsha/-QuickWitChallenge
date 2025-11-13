import React, { useState, useEffect } from 'react';
import QuestionDisplay from './QuestionDisplay';
import AnswerInput from './AnswerInput';
import ScoreDisplay from './ScoreDisplay';
import GameControls from './GameControls';

const Game = () => {
  const [gameState, setGameState] = useState('idle'); // idle, playing, finished
  const [playerId, setPlayerId] = useState('');
  const [currentQuestion, setCurrentQuestion] = useState(null);
  const [score, setScore] = useState(0);
  const [feedback, setFeedback] = useState('');
  const [timeLeft, setTimeLeft] = useState(0);

  // Initialize player
  useEffect(() => {
    const id = 'player_' + Math.random().toString(36).substr(2, 9);
    setPlayerId(id);
  }, []);

  const startGame = async () => {
    // Ensure playerId is set before making the API call
    if (!playerId) {
      console.error('Player ID not set yet');
      return;
    }
    
    try {
      const response = await fetch('/api/start?playerId=' + playerId, {
        method: 'POST'
      });
      const data = await response.json();
      if (data.success) {
        setGameState('playing');
        setScore(0);
        fetchNewQuestion();
      } else {
        console.error('Failed to start game:', data.message);
      }
    } catch (error) {
      console.error('Error starting game:', error);
    }
  };

  const fetchNewQuestion = async () => {
    try {
      const response = await fetch('/api/question');
      const data = await response.json();
      if (data.success) {
        setCurrentQuestion(data.data);
        setTimeLeft(data.data.timeLimitSeconds);
        setFeedback('');
      }
    } catch (error) {
      console.error('Error fetching question:', error);
    }
  };

  const submitAnswer = async (answer) => {
    if (!currentQuestion) return;

    try {
      const submission = {
        playerId: playerId,
        questionId: currentQuestion.id,
        answer: answer,
        submissionTime: Date.now()
      };

      const response = await fetch('/api/answer', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        },
        body: JSON.stringify(submission)
      });

      const data = await response.json();
      
      if (data.success) {
        setFeedback(data.message);
        // Update score
        const scoreResponse = await fetch(`/api/score/${playerId}`);
        const scoreData = await scoreResponse.json();
        if (scoreData.success) {
          setScore(scoreData.data);
        }
        
        // Move to next question after delay
        setTimeout(() => {
          fetchNewQuestion();
        }, 2000);
      }
    } catch (error) {
      console.error('Error submitting answer:', error);
    }
  };

  // Timer effect
  useEffect(() => {
    let timer;
    if (gameState === 'playing' && timeLeft > 0) {
      timer = setInterval(() => {
        setTimeLeft(prev => {
          if (prev <= 1) {
            clearInterval(timer);
            // Time's up - submit empty answer
            submitAnswer('');
            return 0;
          }
          return prev - 1;
        });
      }, 1000);
    }
    return () => clearInterval(timer);
  }, [gameState, timeLeft]);

  return (
    <div className="game-container">
      <h1>Stupid Fast!</h1>
      <p>Answer each question <strong>wrong</strong> as fast as possible!</p>
      
      {gameState === 'idle' && (
        <GameControls onStart={startGame} />
      )}
      
      {gameState === 'playing' && (
        <>
          <ScoreDisplay score={score} />
          <div className="timer">Time left: {timeLeft}s</div>
          {currentQuestion && (
            <>
              <QuestionDisplay question={currentQuestion} />
              <AnswerInput onSubmit={submitAnswer} disabled={feedback !== ''} />
            </>
          )}
          {feedback && (
            <div className="feedback">{feedback}</div>
          )}
        </>
      )}
    </div>
  );
};

export default Game;