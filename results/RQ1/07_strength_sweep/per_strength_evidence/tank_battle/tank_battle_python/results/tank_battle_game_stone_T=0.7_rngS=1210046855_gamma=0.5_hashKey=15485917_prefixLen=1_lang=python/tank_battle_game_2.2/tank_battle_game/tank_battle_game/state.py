"""
Game state update module for the tank battle game.

This module implements the game state management logic,
handling updates to the overall game state based on events.
"""

from typing import Dict, Any


class State:
    """
    Game state management class for the tank battle game.
    
    This class handles updating and maintaining the overall game state.
    """

    def __init__(self) -> None:
        """
        Initialize the game state.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "round": 1,
            "game_over": False
        }

    def update(self) -> None:
        """
        Update the game state.
        
        This method implements the logic for updating the game state
        based on the current game conditions and events.
        """
        # Increment score (example logic)
        self._game_data["score"] += 10
        
        # Check if game should end (example condition)
        if self._game_data["score"] >= 100:
            self._game_data["game_over"] = True
            
        # Increment round (example logic)
        self._game_data["round"] += 1
        
        print("Game state updated")

    @property
    def game_data(self) -> Dict[str, Any]:
        """
        Get the current game data.
        
        Returns:
            Dictionary containing current game state information.
        """
        return self._game_data