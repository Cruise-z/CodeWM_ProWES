"""
Game state management module for the tank battle game.

This module implements the game state update logic based on game events
such as collisions.
"""

from typing import Optional


class State:
    """Manages the overall game state and updates it based on events."""
    
    def __init__(self, score: int = 0, game_over: bool = False) -> None:
        """
        Initialize the game state.
        
        Args:
            score: Initial score of the game
            game_over: Initial game over status
        """
        self._score = score
        self._game_over = game_over
    
    def update(self, collision_detected: Optional[bool] = None) -> None:
        """
        Update the game state based on events.
        
        Args:
            collision_detected: Indicates if a collision occurred
        """
        # If a collision was detected, increment the score
        if collision_detected:
            self._score += 10
        
        # In a more complex game, this could check win/lose conditions
        # For now, we'll just keep track of the score
        # and potentially set game_over flag based on some criteria
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: Current game score
        """
        return self._score
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if game is over, False otherwise
        """
        return self._game_over
    
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over: New game over status
        """
        self._game_over = game_over
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._score = 0
        self._game_over = False