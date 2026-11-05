"""
Game state update module for the tank battle game.

This module implements the game state management logic,
handling updates to the overall game state based on events.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._game_state: Dict[str, Any] = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False,
            "winner": None
        }
    
    def update(self) -> None:
        """
        Update the game state based on recent events.
        
        This method processes any changes to the game state that occurred
        during the current frame, such as scoring, health changes, or game end conditions.
        """
        # In a real implementation, this would contain logic to update
        # the game state based on events like collisions, scoring, etc.
        # For now, we'll just ensure the state remains consistent
        if self._game_state["health"] <= 0:
            self._game_state["game_over"] = True
            self._game_state["winner"] = "Enemy"
        elif self._game_state["score"] >= 1000:
            self._game_state["game_over"] = True
            self._game_state["winner"] = "Player"
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing the current game state.
        """
        return self._game_state.copy()
    
    def set_state(self, state: Dict[str, Any]) -> None:
        """
        Set the game state to a new value.
        
        Args:
            state: A dictionary containing the new game state values.
        """
        self._game_state.update(state)
    
    def increment_score(self, points: int) -> None:
        """
        Increment the player's score.
        
        Args:
            points: The number of points to add to the score.
        """
        self._game_state["score"] += points
    
    def update_health(self, amount: int) -> None:
        """
        Update the player's health.
        
        Args:
            amount: The amount to change health by (positive or negative).
        """
        self._game_state["health"] = max(0, min(100, self._game_state["health"] + amount))
    
    def next_level(self) -> None:
        """
        Advance to the next level.
        """
        self._game_state["level"] += 1