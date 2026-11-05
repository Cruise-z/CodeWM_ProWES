"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state
during the tank battle game lifecycle.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state including scores, health, and game status."""

    def __init__(self, initial_state: Optional[Dict[str, Any]] = None) -> None:
        """
        Initialize the game state with optional initial values.
        
        Args:
            initial_state: Dictionary containing initial state values.
        """
        self._state: Dict[str, Any] = initial_state if initial_state is not None else {
            "score": 0,
            "health": 100,
            "game_over": False,
            "round_number": 1
        }

    def update(self) -> None:
        """
        Update the game state based on recent events.
        
        This method would typically process game events and update
        the internal state accordingly. For this implementation,
        we'll just print a message indicating state update.
        """
        # In a real implementation, this would update the game state
        # based on collisions, scoring, health changes, etc.
        print("Game state updated")
        self._state["round_number"] += 1

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing the current game state values.
        """
        return self._state.copy()

    def set_state(self, new_state: Dict[str, Any]) -> None:
        """
        Set the game state to new values.
        
        Args:
            new_state: Dictionary containing new state values to set.
        """
        self._state.update(new_state)