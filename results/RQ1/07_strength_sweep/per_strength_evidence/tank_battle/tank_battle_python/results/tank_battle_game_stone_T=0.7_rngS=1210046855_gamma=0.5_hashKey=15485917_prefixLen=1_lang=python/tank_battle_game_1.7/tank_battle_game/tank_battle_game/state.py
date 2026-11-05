"""
Game state update module for the tank battle game.

This module implements the logic for updating the game state based on
game events and conditions.
"""

from typing import Dict, Any


class State:
    """
    Manages the overall game state and updates it based on game events.
    
    This class handles tracking and updating various aspects of the game
    such as scores, health, round status, etc.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial game state including scores, health, and round information.
        """
        self._game_data: Dict[str, Any] = {
            'score': 0,
            'health': 100,
            'round': 1,
            'game_over': False,
            'winner': None
        }
    
    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method processes game events and updates the state accordingly.
        In a real implementation, this would handle score updates, health changes,
        round progression, and game end conditions.
        """
        # In a real implementation, this would contain logic to update
        # the game state based on collisions, player actions, etc.
        # For now, we'll just ensure the state remains consistent
        
        # Example: Decrease health if needed (placeholder logic)
        if self._game_data['health'] < 0:
            self._game_data['health'] = 0
            
        # Example: Check for game over condition
        if self._game_data['health'] <= 0:
            self._game_data['game_over'] = True
            self._game_data['winner'] = 'Enemy'
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing the current game state data.
        """
        return self._game_data.copy()
    
    def set_state(self, new_state: Dict[str, Any]) -> None:
        """
        Set the game state to a new value.
        
        Args:
            new_state: A dictionary containing new game state data.
        """
        self._game_data.update(new_state)
    
    def increment_score(self, points: int) -> None:
        """
        Increment the game score by the specified amount.
        
        Args:
            points: The number of points to add to the score.
        """
        self._game_data['score'] += points
    
    def update_health(self, change: int) -> None:
        """
        Update the player's health.
        
        Args:
            change: The amount to change health by (positive or negative).
        """
        self._game_data['health'] += change
        # Ensure health doesn't go below 0
        if self._game_data['health'] < 0:
            self._game_data['health'] = 0