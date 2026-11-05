"""
Game state management module for the tank battle game.

This module implements the game state update logic.
"""

from typing import Dict, Any


class State:
    """Manages the game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """
        Initialize the game state.
        
        Sets up the initial game state with default values.
        """
        self._game_data: Dict[str, Any] = {
            "score": 0,
            "health": 100,
            "round": 1,
            "game_over": False
        }
    
    def update(self) -> None:
        """
        Update the game state based on current game events.
        
        This method would typically update scores, health, round numbers,
        and check for game over conditions.
        """
        # In a real implementation, this would contain actual state update logic
        # For now, we'll just print a message to indicate the action
        print("Game state updated")
        
        # Example of updating game data (this would be more complex in reality)
        if not self._game_data["game_over"]:
            self._game_data["score"] += 10
            self._game_data["round"] += 1
    
    @property
    def game_data(self) -> Dict[str, Any]:
        """
        Get the current game state data.
        
        Returns:
            A dictionary containing the current game state information.
        """
        return self._game_data
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method resets all game state variables to their default values.
        """
        self._game_data = {
            "score": 0,
            "health": 100,
            "round": 1,
            "game_over": False
        }