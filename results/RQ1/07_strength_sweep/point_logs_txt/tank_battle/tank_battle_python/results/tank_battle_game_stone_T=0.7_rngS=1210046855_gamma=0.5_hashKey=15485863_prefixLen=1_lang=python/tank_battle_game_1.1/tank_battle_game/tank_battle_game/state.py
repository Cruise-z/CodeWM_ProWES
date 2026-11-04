"""
Game state management module for the tank battle game.

This module implements the game state update logic based on game events
such as collisions.
"""

from typing import Optional


class State:
    """Manages the overall game state."""
    
    def __init__(self) -> None:
        """
        Initialize the game state.
        
        Sets up the initial state of the game.
        """
        self._game_over = False
        self._score = 0
    
    def update(self, collision_detected: Optional[bool] = None) -> None:
        """
        Update the game state based on events.
        
        Args:
            collision_detected: Indicates if a collision occurred
        """
        # Handle collision event
        if collision_detected:
            self._game_over = True
            self._score += 100
        
        # Additional state updates could go here
        # For example, updating lives, level, etc.
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise
        """
        return self._game_over
    
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current game score
        """
        return self._score