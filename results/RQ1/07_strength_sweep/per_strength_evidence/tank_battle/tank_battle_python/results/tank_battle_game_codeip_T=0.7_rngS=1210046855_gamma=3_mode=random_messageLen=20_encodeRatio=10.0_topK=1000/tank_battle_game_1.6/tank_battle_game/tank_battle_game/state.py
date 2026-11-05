"""
Game state update module for the tank battle game.

This module implements the game state management logic
as part of the game's pure rules.
"""

from typing import Dict, Any


class State:
    """Manages the game state updates."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._game_state: Dict[str, Any] = {
            'score': 0,
            'health': 100,
            'level': 1,
            'is_game_over': False
        }
    
    def update(self) -> None:
        """
        Update the game state.
        
        Performs necessary state transitions and updates based on game events.
        In a real implementation, this would include score updates, health changes,
        level progression, and game over conditions.
        """
        # Placeholder for game state update logic
        # This could include:
        # - Updating score based on hits
        # - Reducing health when hit
        # - Checking win/lose conditions
        # - Level progression logic
        pass
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing the current game state.
        """
        return self._game_state.copy()
    
    def set_state(self, new_state: Dict[str, Any]) -> None:
        """
        Set the game state to a new value.
        
        Args:
            new_state: A dictionary containing the new game state values.
        """
        self._game_state.update(new_state)
    
    def increment_score(self, points: int) -> None:
        """
        Increment the game score.
        
        Args:
            points: The number of points to add to the score.
        """
        self._game_state['score'] += points
    
    def decrement_health(self, damage: int) -> None:
        """
        Decrement the player's health.
        
        Args:
            damage: The amount of damage to apply.
        """
        self._game_state['health'] -= damage
        if self._game_state['health'] <= 0:
            self._game_state['health'] = 0
            self._game_state['is_game_over'] = True
    
    def increase_level(self) -> None:
        """
        Increase the game level.
        """
        self._game_state['level'] += 1
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_state['is_game_over']