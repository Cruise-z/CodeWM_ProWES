"""
Game state update module for the tank battle game.

This module implements the State class with methods to update game state
based on collision events and other game conditions.
"""

from typing import Optional


class State:
    """Manages the overall game state and updates it based on events."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state variables.
        """
        self._game_over: bool = False
        self._score: int = 0
    
    def update(self, collision_occurred: Optional[bool]) -> None:
        """
        Update the game state based on the given event.
        
        Args:
            collision_occurred: Boolean indicating if a collision occurred
        """
        # If a collision occurred, increment the score
        if collision_occurred:
            self._score += 1
            
        # In a more complex game, this could check for win/lose conditions
        # For now, we'll just keep track of the score
        # Game over condition could be added here if needed
        pass
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score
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
        Set the game over state.
        
        Args:
            game_over: Boolean indicating if game should be marked as over
        """
        self._game_over = game_over