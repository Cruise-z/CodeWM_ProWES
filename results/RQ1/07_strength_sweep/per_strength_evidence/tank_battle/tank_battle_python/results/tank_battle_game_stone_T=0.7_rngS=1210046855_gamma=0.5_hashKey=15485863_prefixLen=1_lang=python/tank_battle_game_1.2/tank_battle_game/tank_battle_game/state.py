"""
Game state management module for the tank battle game.

This module implements the State class which handles updating the game state
based on events such as collisions.
"""

from typing import Optional, Any


class State:
    """Manages the overall game state."""
    
    def __init__(self) -> None:
        """
        Initialize the game state.
        
        Sets up initial game state values.
        """
        self._score = 0
        self._game_over = False
        self._winner = None
    
    def update(self, collision_result: Optional[bool] = None) -> None:
        """
        Update the game state based on game events.
        
        Args:
            collision_result: Result of collision detection, if any
        """
        # Handle collision event
        if collision_result:
            # Increment score when collision occurs
            self._score += 1
            
            # Example game over condition (can be expanded)
            if self._score >= 5:
                self._game_over = True
                self._winner = "Player"
        
        # Additional state updates can be added here
        # such as updating health, level progression, etc.
    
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
    
    def get_winner(self) -> Optional[str]:
        """
        Get the winner of the game.
        
        Returns:
            Optional[str]: Name of the winner, or None if no winner yet
        """
        return self._winner