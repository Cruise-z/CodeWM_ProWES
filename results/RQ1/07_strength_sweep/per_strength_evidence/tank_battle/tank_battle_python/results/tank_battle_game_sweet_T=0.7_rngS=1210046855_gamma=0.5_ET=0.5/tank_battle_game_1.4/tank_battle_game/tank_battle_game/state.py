"""
Game state update module for the tank battle game.

This module implements the game state management logic,
handling updates to the game's overall state based on events.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state and updates it based on events."""

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up default game state values.
        """
        self._game_state: Dict[str, Any] = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False,
            "winner": None
        }

    def update(self, event: str = "default") -> None:
        """
        Update the game state based on the given event.
        
        Args:
            event: The event that occurred in the game.
        """
        # Handle different game events
        if event == "projectile_hit":
            self._game_state["score"] += 10
        elif event == "tank_destroyed":
            self._game_state["health"] -= 25
            if self._game_state["health"] <= 0:
                self._game_state["game_over"] = True
                self._game_state["winner"] = "Enemy"
        elif event == "level_complete":
            self._game_state["level"] += 1
            self._game_state["score"] += 100
        elif event == "player_win":
            self._game_state["game_over"] = True
            self._game_state["winner"] = "Player"
        elif event == "default":
            # Default update - no change to state
            pass

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            A dictionary containing the current game state values.
        """
        return self._game_state.copy()

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._game_state = {
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False,
            "winner": None
        }