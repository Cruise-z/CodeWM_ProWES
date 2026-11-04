"""
Game state management module for the tank battle game.

This module implements the game state update logic, handling the overall
state transitions and updates during the game lifecycle.
"""

from typing import Dict, Any


class State:
    """Manages the game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False
        }
    
    def update(self) -> None:
        """Update the game state based on current conditions.
        
        This method would typically check for win/lose conditions,
        update scores, health, or other game statistics.
        """
        # For simplicity, we're just printing a message here
        # In a real implementation, this would contain state update logic
        print("Game state updated")
    
    @property
    def game_data(self) -> Dict[str, Any]:
        """Get the current game data.
        
        Returns:
            A dictionary containing current game state information.
        """
        return self._game_data
    
    def get_score(self) -> int:
        """Get the current game score.
        
        Returns:
            The current score as an integer.
        """
        return self._game_data["score"]
    
    def get_health(self) -> int:
        """Get the current health value.
        
        Returns:
            The current health as an integer.
        """
        return self._game_data["health"]
    
    def get_level(self) -> int:
        """Get the current level.
        
        Returns:
            The current level as an integer.
        """
        return self._game_data["level"]
    
    def is_game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_data["game_over"]
    
    def set_score(self, score: int) -> None:
        """Set the game score.
        
        Args:
            score: The new score value.
        """
        self._game_data["score"] = score
    
    def set_health(self, health: int) -> None:
        """Set the player's health.
        
        Args:
            health: The new health value.
        """
        self._game_data["health"] = health
    
    def set_level(self, level: int) -> None:
        """Set the current level.
        
        Args:
            level: The new level value.
        """
        self._game_data["level"] = level
    
    def set_game_over(self, game_over: bool) -> None:
        """Set the game over status.
        
        Args:
            game_over: True if the game should end, False otherwise.
        """
        self._game_data["game_over"] = game_over