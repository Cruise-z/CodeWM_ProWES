"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on the current game conditions.
"""

from typing import Dict, Any


class State:
    """Handles game state updates and management."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Creates a game state with default values.
        """
        self._game_data: Dict[str, Any] = {
            'score': 0,
            'health': 100,
            'level': 1,
            'game_over': False
        }
    
    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method would typically update scores, health, level progression,
        and other game state variables. For this implementation, it just prints
        a message to indicate state update.
        """
        # In a real implementation, this would contain logic to update
        # game state variables like score, health, level, etc.
        print("Updating game state")
        
        # Example of updating game data
        self._game_data['score'] += 10
        self._game_data['level'] = max(1, self._game_data['score'] // 100 + 1)
        
        # Check if game should end
        if self._game_data['health'] <= 0:
            self._game_data['game_over'] = True
    
    @property
    def game_data(self) -> Dict[str, Any]:
        """
        Get the current game state data.
        
        Returns:
            Dictionary containing current game state information
        """
        return self._game_data.copy()
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method resets all game state variables to their default values.
        """
        self._game_data = {
            'score': 0,
            'health': 100,
            'level': 1,
            'game_over': False
        }