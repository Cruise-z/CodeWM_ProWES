"""
Game state management module for the tank battle game.

This module implements the game state update logic.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state and updates it accordingly."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up default game state values.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "round": 1,
            "is_game_over": False
        }
        
    def update(self) -> None:
        """
        Update the game state.
        
        This method performs necessary state updates such as scoring,
        round progression, and game over conditions.
        """
        # Increment score (placeholder logic)
        self._game_data["score"] += 1
        
        # Check for game over condition (placeholder logic)
        if self._game_data["score"] >= 100:
            self._game_data["is_game_over"] = True
            
        # Progress to next round (placeholder logic)
        if self._game_data["score"] % 20 == 0:
            self._game_data["round"] += 1
            
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing current game state information.
        """
        return self._game_data.copy()
        
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        Clears all game progress and resets to starting conditions.
        """
        self._game_data = {
            "score": 0,
            "round": 1,
            "is_game_over": False
        }