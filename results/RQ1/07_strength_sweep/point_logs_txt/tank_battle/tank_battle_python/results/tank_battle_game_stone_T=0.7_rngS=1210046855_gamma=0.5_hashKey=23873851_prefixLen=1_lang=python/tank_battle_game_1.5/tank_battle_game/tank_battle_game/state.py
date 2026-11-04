"""
Game state management module for the tank battle game.

This module implements the game state update logic which handles
the progression and management of the game's current state.
"""

from typing import Dict, Any


class State:
    """Manages the overall state of the tank battle game."""

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._game_state: Dict[str, Any] = {
            "score": 0,
            "round": 1,
            "is_game_over": False,
            "winner": None
        }

    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method modifies the internal game state based on the current
        game situation, such as updating scores, checking win conditions,
        or advancing rounds.
        """
        # Increment score (in a real implementation this would depend on events)
        self._game_state["score"] += 10
        
        # Check win condition (simple example: reach score of 100)
        if self._game_state["score"] >= 100:
            self._game_state["is_game_over"] = True
            self._game_state["winner"] = "Player"
        
        # Advance round (in a real implementation this might be based on time/conditions)
        self._game_state["round"] += 1

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            A dictionary containing the current game state information.
        """
        return self._game_state.copy()

    def reset(self) -> None:
        """
        Reset the game state to its initial values.
        
        This method resets all game state variables to their default values,
        effectively starting a new game from the beginning.
        """
        self._game_state = {
            "score": 0,
            "round": 1,
            "is_game_over": False,
            "winner": None
        }