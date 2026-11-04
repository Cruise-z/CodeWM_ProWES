"""
Game state update module for the tank battle game.

This module implements the logic for updating the game state based on events.
"""

from typing import Literal, Dict, Any


class State:
    """Manages the game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_state: Dict[str, Any] = {
            "score": 0,
            "health": 100,
            "level": 1,
            "events": []
        }
    
    def update(self, event: Literal["hit", "tick"]) -> None:
        """
        Update the game state based on the given event.
        
        Args:
            event (Literal["hit", "tick"]): The game event that occurred.
        """
        if event == "hit":
            # Decrease health when hit
            self._game_state["health"] -= 10
            self._game_state["events"].append("hit")
        elif event == "tick":
            # Increment score on each tick
            self._game_state["score"] += 1
            self._game_state["events"].append("tick")
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing the current game state.
        """
        return self._game_state.copy()
    
    def reset(self) -> None:
        """Reset the game state to its initial values."""
        self._game_state = {
            "score": 0,
            "health": 100,
            "level": 1,
            "events": []
        }