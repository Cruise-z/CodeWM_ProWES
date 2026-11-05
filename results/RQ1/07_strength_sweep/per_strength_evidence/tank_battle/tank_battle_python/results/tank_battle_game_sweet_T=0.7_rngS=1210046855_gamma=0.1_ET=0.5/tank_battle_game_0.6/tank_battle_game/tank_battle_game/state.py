"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
"""

from typing import Dict, Any


class State:
    """Handles updating and managing the overall game state."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "round_number": 1,
            "game_over": False,
            "winner": None
        }
    
    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method would typically check for win/lose conditions,
        update scores, and manage game progression.
        """
        # In a real implementation, this would contain logic to update game state
        # For now, we'll just print a message to indicate state update
        print("Game state updated")
        
        # Example of updating score (this would be more complex in reality)
        self._game_data["score"] += 10
        
        # Example of checking win condition (simplified)
        if self._game_data["score"] >= 100:
            self._game_data["game_over"] = True
            self._game_data["winner"] = "Player"
    
    @property
    def game_data(self) -> Dict[str, Any]:
        """
        Get the current game state data.
        
        Returns:
            A dictionary containing all current game state information.
        """
        return self._game_data.copy()
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method clears all game progress and resets to the starting state.
        """
        self._game_data = {
            "score": 0,
            "round_number": 1,
            "game_over": False,
            "winner": None
        }