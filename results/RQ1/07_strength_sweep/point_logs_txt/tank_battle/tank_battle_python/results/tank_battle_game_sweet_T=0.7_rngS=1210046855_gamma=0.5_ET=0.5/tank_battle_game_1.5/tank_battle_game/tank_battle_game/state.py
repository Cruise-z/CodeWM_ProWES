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
            "round": 1,
            "game_over": False,
            "winner": None
        }

    def update(self, event_data: Dict[str, Any] = None) -> None:
        """
        Update the game state based on events.
        
        Args:
            event_data: Optional dictionary containing event information
                       that may affect the game state.
        """
        # Process the event data if provided
        if event_data:
            # Example of processing different types of events
            if "collision" in event_data:
                # Increase score when collision occurs
                self._game_state["score"] += 10
                
            if "round_complete" in event_data:
                # Advance to next round
                self._game_state["round"] += 1
                
            if "game_over" in event_data:
                # Mark game as over
                self._game_state["game_over"] = True
                self._game_state["winner"] = event_data.get("winner", None)
        
        # In a more complex implementation, this could handle
        # other game state transitions like player deaths, level changes, etc.
        # For now, we'll just ensure the state remains consistent
        if self._game_state["score"] >= 100:
            self._game_state["game_over"] = True
            self._game_state["winner"] = "Player"

    @property
    def game_state(self) -> Dict[str, Any]:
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
            "game_over": False,
            "winner": None
        }