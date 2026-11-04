"""
Game state update module for the tank battle game.

This module implements the State class which handles game state updates
based on collision events and other game logic.
"""

from typing import Optional, Tuple


class State:
    """Manages the game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up default game state parameters.
        """
        self._score: int = 0
        self._game_over: bool = False
        
    def update(self, collision_result: Optional[Tuple[float, float]]) -> None:
        """
        Update the game state based on collision events.
        
        Args:
            collision_result: Optional tuple containing collision point (x, y) 
                             if a collision occurred, None otherwise.
        """
        # If there was a collision, increment the score
        if collision_result is not None:
            self._score += 1
            
        # In a more complex game, this could check for win/lose conditions
        # and set game_over flag accordingly
        # For now, we'll keep it simple and just track the score
        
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
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
        
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method resets the score and game over status.
        """
        self._score = 0
        self._game_over = False