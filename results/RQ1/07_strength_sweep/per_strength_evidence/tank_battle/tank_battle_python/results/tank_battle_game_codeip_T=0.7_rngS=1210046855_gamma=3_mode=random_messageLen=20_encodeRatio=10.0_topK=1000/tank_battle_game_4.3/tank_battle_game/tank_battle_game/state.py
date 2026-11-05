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
        
        This method handles any state changes that occur during the game loop,
        such as scoring, level progression, or game over conditions.
        """
        # In a more complex game, this might check for win/lose conditions
        # or update score based on events
        pass
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score.
        """
        return self._score
    
    def increment_score(self, points: int) -> None:
        """
        Increment the game score.
        
        Args:
            points (int): Number of points to add to the score.
        """
        self._score += points
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
    
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over state.
        
        Args:
            game_over (bool): True to mark game as over, False otherwise.
        """
        self._game_over = game_over
    
    def get_level(self) -> int:
        """
        Get the current game level.
        
        Returns:
            int: The current level.
        """
        return self._level
    
    def next_level(self) -> None:
        """
        Advance to the next game level.
        """
        self._level += 1
    
    def get_state_dict(self) -> Dict[str, Any]:
        """
        Get a dictionary representation of the current game state.
        
        Returns:
            Dict[str, Any]: Dictionary containing current state information.
        """
        return {
            "score": self._score,
            "game_over": self._game_over,
            "level": self._level
        }