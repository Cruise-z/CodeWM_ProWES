"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Dict, Any


class State:
    """
    Manages the overall game state.
    
    This class handles the tracking and updating of game state variables
    such as scores, health, and game status.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial state of the game including scores, health, and status.
        """
        self._game_data: Dict[str, Any] = {
            'score': 0,
            'health': 100,
            'game_over': False,
            'winner': None
        }
    
    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method performs necessary updates to the game state such as
        adjusting scores, health, or determining game end conditions.
        """
        # In a real implementation, this would contain logic to update
        # the game state based on events like collisions, scoring, etc.
        # For now, we'll just ensure the state remains consistent
        
        # Example: Decrease health if needed (placeholder logic)
        if self._game_data['health'] <= 0:
            self._game_data['game_over'] = True
            self._game_data['winner'] = 'Enemy'
        
        # Example: Increase score (placeholder logic)
        self._game_data['score'] += 1
        
        # Example: Check win condition (placeholder logic)
        if self._game_data['score'] >= 100:
            self._game_data['game_over'] = True
            self._game_data['winner'] = 'Player'
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing the current game state data.
        """
        return self._game_data.copy()
    
    def set_state(self, state_data: Dict[str, Any]) -> None:
        """
        Set the game state to the provided data.
        
        Args:
            state_data: A dictionary containing game state information to set.
        """
        self._game_data.update(state_data)
    
    def reset(self) -> None:
        """
        Reset the game state to its initial values.
        
        This method restores the game state to its default configuration.
        """
        self._game_data = {
            'score': 0,
            'health': 100,
            'game_over': False,
            'winner': None
        }