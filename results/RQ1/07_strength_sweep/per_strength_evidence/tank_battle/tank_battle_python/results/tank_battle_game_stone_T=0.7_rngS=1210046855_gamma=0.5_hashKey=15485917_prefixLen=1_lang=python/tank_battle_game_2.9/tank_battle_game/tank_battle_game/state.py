"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Dict, Any


class State:
    """
    Manages the overall game state.
    
    This class handles updating and maintaining the state of the game,
    including scores, round information, and game status.
    """

    def __init__(self) -> None:
        """
        Initialize the game state with default values.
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
        
        This method performs necessary state transitions and updates
        based on game events and logic.
        """
        # Increment score (placeholder logic)
        self._game_data["score"] += 10
        
        # Check win condition (placeholder logic)
        if self._game_data["score"] >= 100:
            self._game_data["game_over"] = True
            self._game_data["winner"] = "Player"
        
        # Move to next round (placeholder logic)
        if self._game_data["game_over"]:
            self._game_data["round"] += 1
            self._game_data["score"] = 0
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing the current game state data.
        """
        return self._game_data.copy()
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._game_data = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }