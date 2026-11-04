"""
Game state update module for the tank battle game.

This module implements the State class which handles updating
the game state based on events and conditions.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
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
        
        This method would typically check for win/lose conditions,
        update scores, health, and other game parameters, but for
        this simplified implementation we'll just print a message
        indicating state update.
        """
        # In a more complex implementation, this might:
        # - Check for win/lose conditions
        # - Update score based on hits
        # - Modify health based on damage
        # - Progress to next level
        # - Update game over status
        
        print("Updating game state")
    
    @property
    def game_data(self) -> Dict[str, Any]:
        """
        Get the current game state data.
        
        Returns:
            Dictionary containing current game state information
        """
        return self._game_data
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score value
        """
        return self._game_data['score']
    
    def get_health(self) -> int:
        """
        Get the current player health.
        
        Returns:
            The current health value
        """
        return self._game_data['health']
    
    def get_level(self) -> int:
        """
        Get the current game level.
        
        Returns:
            The current level number
        """
        return self._game_data['level']
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_data['game_over']