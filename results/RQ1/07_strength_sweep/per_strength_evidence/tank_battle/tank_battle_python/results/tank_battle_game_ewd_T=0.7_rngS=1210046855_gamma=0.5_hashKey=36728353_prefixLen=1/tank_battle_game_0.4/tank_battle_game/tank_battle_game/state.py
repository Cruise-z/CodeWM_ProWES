"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
"""

from typing import Dict, Any, Optional


class State:
    """Manages and updates the overall game state."""

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state values including score, round information,
        and game status flags.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }

    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method processes changes to the game state such as scoring,
        round progression, win/lose conditions, and other game logic
        that needs to be evaluated each frame.
        """
        # Example state updates - in a real implementation this would
        # check for win/lose conditions, update scores, etc.
        if self._game_data["score"] >= 100:
            self._game_data["winner"] = "Player"
            self._game_data["game_over"] = True
            
        # Increment round if needed (example logic)
        if self._game_data["round"] < 5:
            self._game_data["round"] += 1

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing all current game state data.
        """
        return self._game_data.copy()

    def set_state(self, new_state: Dict[str, Any]) -> None:
        """
        Set the game state to a new value.
        
        Args:
            new_state: Dictionary containing new game state values to apply.
        """
        self._game_data.update(new_state)

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method clears all game progress and resets to the starting state.
        """
        self._game_data = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }