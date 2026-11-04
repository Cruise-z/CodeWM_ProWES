"""
Game state update module for the tank battle game.

This module implements the State class which handles game state updates
based on collision events and other game logic.
"""

from typing import Optional, Tuple


class State:
    """Handles updating the game state based on events like collisions."""
    
    def __init__(self) -> None:
        """
        Initialize the state manager.
        
        Sets up default game state parameters.
        """
        self._score: int = 0
        self._game_over: bool = False
        
    def update(self, collision_point: Optional[Tuple[float, float]]) -> None:
        """
        Update the game state based on collision events.
        
        Args:
            collision_point: The coordinates where a collision occurred,
                           or None if no collision occurred.
        """
        # If there was a collision, increment the score
        if collision_point is not None:
            self._score += 1
            
        # In a more complex game, this could check for game over conditions
        # For example, if a tank is hit multiple times or reaches certain criteria
        # self._game_over = self._check_game_over_conditions()
        
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self._score
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over