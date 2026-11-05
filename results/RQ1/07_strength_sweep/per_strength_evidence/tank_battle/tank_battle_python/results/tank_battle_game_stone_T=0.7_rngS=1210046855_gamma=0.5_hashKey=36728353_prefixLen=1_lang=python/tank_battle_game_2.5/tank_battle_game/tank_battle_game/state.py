"""
Game state update module for the tank battle game.

This module implements the logic for updating the game state
based on the current situation of game entities.
"""

from typing import Optional


class State:
    """Manages the game state updates."""
    
    def __init__(self) -> None:
        """Initialize the game state."""
        self._score = 0
        self._game_over = False
    
    def update(self) -> None:
        """Update the game state.
        
        This method handles the logic for updating various aspects of the game state,
        such as scoring, win/lose conditions, and other game progress tracking.
        """
        # In a simplified version, we just increment the score
        # A more complex implementation might check for win/lose conditions
        # or update other game statistics
        
        # Simulate score increase
        self._score += 1
        
        # Example condition for game over (could be based on lives, time, etc.)
        if self._score > 100:
            self._game_over = True
    
    def get_score(self) -> int:
        """Get the current game score.
        
        Returns:
            The current score of the game.
        """
        return self._score
    
    def is_game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_over