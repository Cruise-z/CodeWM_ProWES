"""
Game state management module for the tank battle game.

This module implements the game state update logic for the tank battle game.
"""

from typing import Dict, Any


class State:
    """
    Manages the game state and updates it based on game events.
    
    This class encapsulates the game state and provides methods to update
    the state based on various game events like collisions, movements, etc.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial game state with default values for all game properties.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "health": 100,
            "round": 1,
            "is_game_over": False
        }
    
    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method would typically be called at the end of each game loop
        to update the game state based on recent events like collisions,
        player actions, or time-based changes.
        """
        # In a real implementation, this would update the game state
        # based on recent events and game logic
        # For now, we'll just print a message to indicate the update
        pass
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing the current game state data.
        """
        return self._game_data.copy()
    
    def set_state(self, state_data: Dict[str, Any]) -> None:
        """
        Set the game state to the provided data.
        
        Args:
            state_data: A dictionary containing game state data to set.
        """
        self._game_data = state_data.copy()
    
    def increment_score(self, points: int) -> None:
        """
        Increment the game score by the specified amount.
        
        Args:
            points: The number of points to add to the score.
        """
        self._game_data["score"] += points
    
    def update_health(self, change: int) -> None:
        """
        Update the player's health.
        
        Args:
            change: The amount to change health by (positive or negative).
        """
        self._game_data["health"] += change
        # Ensure health doesn't go below 0
        if self._game_data["health"] < 0:
            self._game_data["health"] = 0
    
    def next_round(self) -> None:
        """
        Advance to the next round.
        """
        self._game_data["round"] += 1
    
    def game_over(self) -> None:
        """
        Mark the game as over.
        """
        self._game_data["is_game_over"] = True