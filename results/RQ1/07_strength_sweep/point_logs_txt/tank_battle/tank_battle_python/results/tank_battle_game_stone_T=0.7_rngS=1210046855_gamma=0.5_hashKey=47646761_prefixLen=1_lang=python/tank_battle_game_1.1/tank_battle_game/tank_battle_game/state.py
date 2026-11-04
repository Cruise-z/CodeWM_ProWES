"""
Game state update module for the tank battle game.

This module implements the game state management logic,
handling updates to the overall game state based on events.
"""

from typing import Dict, Any


class State:
    """
    Game state manager for the tank battle game.
    
    This class encapsulates the management of the game's overall state,
    including tracking scores, lives, and other game progress indicators.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial state of the game including score, lives,
        and other relevant game statistics.
        """
        self._score: int = 0
        self._lives: int = 3
        self._game_over: bool = False
        self._level: int = 1
    
    def update(self) -> None:
        """
        Update the game state based on recent events.
        
        This method processes any changes to the game state that have occurred
        since the last update, such as scoring points or losing lives.
        """
        # In a real implementation, this would contain logic for
        # updating game state based on collisions, scoring, etc.
        # For this simplified version, we'll just ensure the state remains consistent
        
        # Example state update logic (can be expanded)
        if self._lives <= 0:
            self._game_over = True
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: A dictionary containing the current game state values.
        """
        return {
            "score": self._score,
            "lives": self._lives,
            "game_over": self._game_over,
            "level": self._level
        }
    
    def set_score(self, score: int) -> None:
        """
        Set the current game score.
        
        Args:
            score (int): The new score value to set.
        """
        self._score = score
    
    def add_score(self, points: int) -> None:
        """
        Add points to the current game score.
        
        Args:
            points (int): The number of points to add to the score.
        """
        self._score += points
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current game score.
        """
        return self._score
    
    def set_lives(self, lives: int) -> None:
        """
        Set the current number of lives.
        
        Args:
            lives (int): The new number of lives to set.
        """
        self._lives = lives
    
    def reduce_lives(self) -> None:
        """
        Reduce the number of lives by one.
        """
        self._lives -= 1
    
    def get_lives(self) -> int:
        """
        Get the current number of lives.
        
        Returns:
            int: The current number of lives.
        """
        return self._lives
    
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
            game_over (bool): The new game over state to set.
        """
        self._game_over = game_over
    
    def get_level(self) -> int:
        """
        Get the current game level.
        
        Returns:
            int: The current game level.
        """
        return self._level
    
    def set_level(self, level: int) -> None:
        """
        Set the current game level.
        
        Args:
            level (int): The new game level to set.
        """
        self._level = level