import React from 'react';
import { render, screen, fireEvent } from '@testing-library/react';
import Game from './components/Game';

// Mock fetch API
global.fetch = jest.fn();

describe('Game Component', () => {
  beforeEach(() => {
    fetch.mockClear();
  });

  test('renders start button initially', () => {
    render(<Game />);
    expect(screen.getByText('Start Game')).toBeInTheDocument();
  });

  test('starts game when start button is clicked', async () => {
    // Mock the fetch responses
    fetch.mockResolvedValueOnce({
      json: () => Promise.resolve({ success: true, data: { id: 'player1', name: 'Test Player', score: 0 } })
    }).mockResolvedValueOnce({
      json: () => Promise.resolve({ 
        success: true, 
        data: { id: '1', text: 'What is 2+2?', timeLimitSeconds: 5 } 
      })
    });

    render(<Game />);
    
    // Click start button
    fireEvent.click(screen.getByText('Start Game'));
    
    // Wait for async operations
    await screen.findByText('What is 2+2?');
    
    // Check that question is displayed
    expect(screen.getByText('What is 2+2?')).toBeInTheDocument();
  });
});