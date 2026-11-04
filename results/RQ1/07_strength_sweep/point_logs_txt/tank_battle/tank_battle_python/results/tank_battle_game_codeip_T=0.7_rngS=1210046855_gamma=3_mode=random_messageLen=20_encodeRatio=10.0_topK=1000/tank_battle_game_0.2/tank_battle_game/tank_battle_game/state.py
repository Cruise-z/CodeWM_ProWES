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
        Update the game state based on current conditions.
        
        This method would typically update scores, check win/lose conditions,
        and manage game progression based on interactions and events.
        """
        # In a real implementation, this would contain logic to update
        # the game state based on collisions, player actions, etc.
        # For now, we'll just print a message to indicate state update
        print("Game state updated")
    
    @property
    def game_data(self) -> Dict[str, Any]:
        """
        Get the current game data.
        
        Returns:
            A dictionary containing current game state information.
        """
        return self._game_data
    
    @game_data.setter
    def game_data(self, data: Dict[str, Any]) -> None:
        """
        Set the game data.
        
        Args:
            data: A dictionary containing game state information to update.
        """
        self._game_data.update(data)