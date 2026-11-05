"""
Game state update module for the tank battle game.

This module implements the State class with methods to update game state
based on collision events and other game conditions.
"""

from typing import Optional


class State:
    """Manages the overall game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """
        Initialize the game state.
        
        Sets up initial game state variables.
        """
        self._game_over: bool = False
        self._score: int = 0
    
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
            # Collision occurred - increase score
            self._score += 10
        elif collision_result is False:
            # No collision - do nothing
            pass
        # If collision_result is None, we ignore the update
        
        # In a more complex game, we might check for game over conditions here
        # For example, if the player has lost all lives or reached a certain score
    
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
    
    def set_game_over(self) -> None:
        """
        Set the game state to over.
        
        This method can be called to end the game.
        """
        self._game_over = True