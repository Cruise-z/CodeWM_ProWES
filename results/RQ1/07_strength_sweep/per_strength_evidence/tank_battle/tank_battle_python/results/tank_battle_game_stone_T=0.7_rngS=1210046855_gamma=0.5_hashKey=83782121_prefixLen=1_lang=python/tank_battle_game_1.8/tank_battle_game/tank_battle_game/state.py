"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state."""
    
    def __init__(self) -> None:
        """
        Initialize the game state.
        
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
        
        This method handles the logic for updating various aspects of the game state
        such as score, round number, and game over conditions.
        """
        # Increment score (simplified logic)
        self._game_data["score"] += 10
        
        # Check if game should end (simplified condition)
        if self._game_data["score"] >= 1000:
            self._game_data["is_game_over"] = True
            
        # Increment round (simplified logic)
        self._game_data["round"] += 1
        
    def get_data(self) -> Dict[str, Any]:
        """
        Get the current game state data.
        
        Returns:
            Dict[str, Any]: A dictionary containing the current game state information.
        """
        return self._game_data.copy()
        
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        Clears all game state data and resets it to default values.
        """
        self._game_data = {
            "score": 0,
            "round": 1,
            "is_game_over": False
        }