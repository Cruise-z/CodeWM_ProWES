"""
Game state update module for the tank battle game.

This module implements the game state management logic,
handling updates to the game's current state based on events.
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
            "round": 1,
            "is_game_over": False,
            "winner": None
        }

    def update(self, event: str = "") -> None:
        """
        Update the game state based on the given event.
        
        Args:
            event: String describing the event that occurred.
                   Possible values: "projectile_hit", "tank_destroyed", "round_end"
        """
        if event == "projectile_hit":
            # Increase score when projectile hits something
            self._game_state["score"] += 10
            
        elif event == "tank_destroyed":
            # Mark game as over when tank is destroyed
            self._game_state["is_game_over"] = True
            self._game_state["winner"] = "enemy"
            
        elif event == "round_end":
            # Move to next round
            self._game_state["round"] += 1
            self._game_state["score"] = 0  # Reset score for new round
            
        # Additional state updates can be added here based on more events

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing current game state values.
        """
        return self._game_state.copy()

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._game_state = {
            "score": 0,
            "round": 1,
            "is_game_over": False,
            "winner": None
        }