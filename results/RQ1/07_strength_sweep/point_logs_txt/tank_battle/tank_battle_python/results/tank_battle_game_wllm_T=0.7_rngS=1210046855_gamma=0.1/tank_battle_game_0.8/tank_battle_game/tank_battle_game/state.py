"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and interactions during the game.
"""

from typing import Dict, Any


class State:
    """Handles updating and managing the overall game state."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False
        }
    
    def update(self) -> None:
        """
        Update the game state based on recent events.
        
        This method would typically process game events and update
        the internal state accordingly.
        """
        # In a real implementation, this would contain logic to update
        # the game state based on collisions, player actions, etc.
        # For now, we'll just print a message to indicate state update
        print("Game state updated")
        
        # Example of updating game data
        if self._game_data["health"] <= 0:
            self._game_data["game_over"] = True
    
    @property
    def game_data(self) -> Dict[str, Any]:
        """
        Get the current game state data.
        
        Returns:
            A dictionary containing the current game state information.
        """
        return self._game_data
    
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score value.
        """
        return self._game_data["score"]
    
    def get_health(self) -> int:
        """
        Get the current health.
        
        Returns:
            The current health value.
        """
        return self._game_data["health"]
    
    def get_level(self) -> int:
        """
        Get the current level.
        
        Returns:
            The current level value.
        """
        return self._game_data["level"]
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_data["game_over"]
    
    def set_score(self, score: int) -> None:
        """
        Set the current score.
        
        Args:
            score: The new score value to set.
        """
        self._game_data["score"] = score
    
    def set_health(self, health: int) -> None:
        """
        Set the current health.
        
        Args:
            health: The new health value to set.
        """
        self._game_data["health"] = health
    
    def set_level(self, level: int) -> None:
        """
        Set the current level.
        
        Args:
            level: The new level value to set.
        """
        self._game_data["level"] = level
    
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over: The new game over status to set.
        """
        self._game_data["game_over"] = game_over