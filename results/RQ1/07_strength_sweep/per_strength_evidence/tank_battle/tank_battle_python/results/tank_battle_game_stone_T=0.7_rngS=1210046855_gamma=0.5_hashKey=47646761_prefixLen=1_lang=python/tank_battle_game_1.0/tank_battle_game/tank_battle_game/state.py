"""
Game state update module for the tank battle game.

This module implements the game state management logic,
providing pure rule-based functionality for updating the game state.
"""

from typing import Dict, Any


class State:
    """
    Game state management system for the tank battle game.
    
    This class provides methods to update and manage the overall game state
    including scores, round information, and game progress.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state management system.
        
        Sets up the initial game state with default values for all relevant fields.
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
        based on the current game situation. For this implementation,
        we'll simulate basic state updates.
        """
        # Increment score (in a real game, this would depend on kills, etc.)
        self._game_data["score"] += 10
        
        # Simulate round progression
        if self._game_data["score"] >= 100:
            self._game_data["round"] += 1
            self._game_data["score"] = 0  # Reset score for next round
        
        # Check for game over condition (simplified)
        if self._game_data["round"] > 5:
            self._game_data["game_over"] = True
            self._game_data["winner"] = "Player"
    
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
        
        This method resets all game state variables to their default values,
        effectively restarting the game from the beginning.
        """
        self._game_data = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }