"""
Game state update module for the tank battle game.

This module implements the logic for updating the game state
based on events such as collisions and player actions.
"""

from typing import Optional


class State:
    """Manages the overall game state and updates it based on events."""
    
    def __init__(self) -> None:
        """Initialize the game state manager."""
        self._score = 0
        self._game_over = False
        self._round_complete = False
    
    def update(self) -> None:
        """Update the game state based on current conditions.
        
        This method handles state transitions and updates scores,
        game over conditions, and round completion status.
        """
        # In a more complex implementation, this might check for win/lose conditions,
        # update scores based on collisions, or manage round progression.
        # For now, we'll just ensure the state remains valid.
        pass
    
    def get_score(self) -> int:
        """Get the current game score.
        
        Returns:
            The current score as an integer.
        """
        return self._score
    
    def increment_score(self, points: int = 1) -> None:
        """Increment the game score by the specified amount.
        
        Args:
            points: The number of points to add to the score.
        """
        self._score += points
    
    def is_game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_over
    
    def set_game_over(self, game_over: bool = True) -> None:
        """Set the game over state.
        
        Args:
            game_over: Boolean indicating whether the game is over.
        """
        self._game_over = game_over
    
    def is_round_complete(self) -> bool:
        """Check if the current round is complete.
        
        Returns:
            True if the round is complete, False otherwise.
        """
        return self._round_complete
    
    def set_round_complete(self, complete: bool = True) -> None:
        """Set the round completion state.
        
        Args:
            complete: Boolean indicating whether the round is complete.
        """
        self._round_complete = complete