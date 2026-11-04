"""
Game state update module for the tank battle game.

This module implements the game state management logic.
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
            
            # Level up every 100 points
            if self._game_state["score"] % 100 == 0:
                self._game_state["level"] += 1
                self._game_state["events"].append("level_up")
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing the current game state.
        """
        return self._game_state.copy()
    
    def get_health(self) -> int:
        """
        Get the current health of the player.
        
        Returns:
            int: The current health value.
        """
        return self._game_state["health"]
    
    def get_score(self) -> int:
        """
        Get the current score of the player.
        
        Returns:
            int: The current score value.
        """
        return self._game_state["score"]
    
    def get_level(self) -> int:
        """
        Get the current level of the player.
        
        Returns:
            int: The current level value.
        """
        return self._game_state["level"]