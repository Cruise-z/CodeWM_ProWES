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
        Update the game state.
        
        This method would contain the logic for updating various game state
        variables such as score, health, level, etc. based on game events.
        """
        # Placeholder implementation - in a real game this would update state based on events
        # For example, increase score when projectile hits tank
        # Decrease health when tank is hit
        # Advance level when certain conditions are met
        pass
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: Current game state data.
        """
        return self._game_data.copy()
    
    def set_state(self, new_state: Dict[str, Any]) -> None:
        """
        Set the game state.
        
        Args:
            new_state: New game state data to replace current state.
        """
        self._game_data = new_state.copy()
    
    def increment_score(self, points: int) -> None:
        """
        Increment the game score.
        
        Args:
            points: Number of points to add to the score.
        """
        self._game_data["score"] += points
    
    def decrement_health(self, damage: int) -> None:
        """
        Decrement the tank health.
        
        Args:
            damage: Amount of damage to apply to health.
        """
        self._game_data["health"] -= damage
        if self._game_data["health"] < 0:
            self._game_data["health"] = 0
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self._game_data["game_over"]
    
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over: Boolean indicating if game is over.
        """
        self._game_data["game_over"] = game_over