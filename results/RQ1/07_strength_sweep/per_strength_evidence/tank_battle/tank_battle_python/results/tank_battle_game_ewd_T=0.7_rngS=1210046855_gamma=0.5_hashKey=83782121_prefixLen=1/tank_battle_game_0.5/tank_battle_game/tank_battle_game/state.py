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
        Update the game state based on current game conditions.
        
        This method would typically update scores, check win/lose conditions,
        increment round numbers, and manage other game state transitions.
        """
        # In a real implementation, this would contain logic to update
        # the game state based on recent events like collisions, scoring, etc.
        # For now, we'll just print a message to indicate state update
        print("Game state updated")
        
        # Example of updating game data (this would be more complex in reality)
        self._game_data["score"] += 10
        self._game_data["round"] += 1
        
        # Check win condition (simplified example)
        if self._game_data["round"] > 10:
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