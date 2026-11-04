"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state."""
    
    def __init__(self) -> None:
        """
        Initialize the game state.
        
        Sets up default state variables.
        """
        self._score: int = 0
        self._game_over: bool = False
        self._level: int = 1
    
    def update(self) -> None:
        """
        Update the game state.
        
        This method should be called each frame to update the game state.
        It currently increments the score and level, but can be extended
        to handle more complex state transitions.
        """
        # Simple state update logic
        self._score += 1
        
        # Level progression logic
        if self._score % 100 == 0:
            self._level += 1
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: A dictionary containing the current game state.
        """
        return {
            "score": self._score,
            "game_over": self._game_over,
            "level": self._level
        }
    
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over state.
        
        Args:
            game_over (bool): True to set game over, False otherwise.
        """
        self._game_over = game_over
    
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
        
        Clears the score, sets game over to False, and resets level.
        """
        self._score = 0
        self._game_over = False
        self._level = 1