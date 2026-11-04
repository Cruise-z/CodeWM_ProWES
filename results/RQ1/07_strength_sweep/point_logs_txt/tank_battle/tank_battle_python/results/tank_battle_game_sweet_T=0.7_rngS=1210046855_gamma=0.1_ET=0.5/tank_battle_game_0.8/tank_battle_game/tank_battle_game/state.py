"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and interactions during the game.
"""

from typing import Dict, Any


class State:
    """Handles updating and managing the overall game state."""
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial state of the game including score, round number,
        and other relevant game information.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "round": 1,
            "game_over": False,
            "winner": None
        }
    
    def update(self) -> None:
        """
        Update the game state based on recent events.
        
        This method would typically process game events and update the internal
        state accordingly, such as incrementing scores, changing rounds, or
        determining game over conditions.
        """
        # In a real implementation, this would contain logic to update
        # the game state based on recent events
        # For now, we'll just print a message to indicate state update
        print("Game state updated")
        
        # Example of updating game data (this would be more complex in reality)
        if self._game_data["score"] >= 100:
            self._game_data["round"] += 1
            self._game_data["score"] = 0
        
        if self._game_data["round"] > 5:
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
            "round": 1,
            "game_over": False,
            "winner": None
        }