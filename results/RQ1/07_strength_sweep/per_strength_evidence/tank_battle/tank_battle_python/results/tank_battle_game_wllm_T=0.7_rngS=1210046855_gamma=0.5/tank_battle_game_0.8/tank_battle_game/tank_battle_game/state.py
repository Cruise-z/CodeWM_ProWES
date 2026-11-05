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
                   Possible values: "tank_hit", "projectile_destroyed", "round_end"
        """
        if event == "tank_hit":
            # Increase score when tank is hit
            self._game_state["score"] += 10
            
        elif event == "projectile_destroyed":
            # Increase score when projectile is destroyed
            self._game_state["score"] += 5
            
        elif event == "round_end":
            # Move to next round
            self._game_state["round"] += 1
            
        elif event == "game_over":
            # End the game
            self._game_state["is_game_over"] = True
            
        # Additional state updates can be added here based on events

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