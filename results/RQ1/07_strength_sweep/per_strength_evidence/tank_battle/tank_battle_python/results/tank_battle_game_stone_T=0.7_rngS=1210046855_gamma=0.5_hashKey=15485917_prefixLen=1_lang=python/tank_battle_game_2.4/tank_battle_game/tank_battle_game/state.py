"""
Game state update module for the tank battle game.

This module implements the game state management logic.
"""

from typing import Dict, Any


class State:
    """
    Game state management class for the tank battle game.
    
    This class handles updating and maintaining the overall game state.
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
        Update the game state.
        
        This method performs necessary state updates such as incrementing score,
        checking game conditions, etc.
        """
        # Increment the round counter
        self._game_data["round"] += 1
        
        # In a more complex implementation, this would:
        # - Update scores
        # - Check win/lose conditions
        # - Manage game progression
        print("Game state updated")
        
    @property
    def game_data(self) -> Dict[str, Any]:
        """
        Get the current game data.
        
        Returns:
            Dictionary containing current game state information.
        """
        return self._game_data
        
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
        print("Game state reset")