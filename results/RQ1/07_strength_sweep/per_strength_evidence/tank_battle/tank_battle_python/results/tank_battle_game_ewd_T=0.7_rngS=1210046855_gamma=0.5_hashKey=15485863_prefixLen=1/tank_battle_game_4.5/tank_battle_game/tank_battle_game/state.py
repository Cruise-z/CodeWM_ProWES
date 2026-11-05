"""
Game state update module for the tank battle game.

This module implements the State class which handles game state updates
based on collision events and other game logic.
"""

from typing import Optional


class State:
    """Manages the game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """
        Initialize the game state.
        
        Sets up the initial game state variables.
        """
        self._score: int = 0
        self._game_over: bool = False
        
    def update(self, collision_result: Optional[bool]) -> None:
        """
        Update the game state based on collision events.
        
        Args:
            collision_result: Result of collision detection. 
                             True if collision occurred, False if no collision,
                             None if invalid input.
        """
        # Handle collision result
        if collision_result is True:
            # Increment score when collision occurs
            self._score += 10
            
        elif collision_result is False:
            # No change to score or game state
            pass
            
        elif collision_result is None:
            # Invalid input - could log error or handle gracefully
            pass
            
        # Example game over condition (simplified)
        if self._score >= 100:
            self._game_over = True
            
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current game score.
        """
        return self._score
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self._game_over