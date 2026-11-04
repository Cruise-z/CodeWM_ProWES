"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state
during gameplay.
"""

from typing import Dict, Any, Optional


class State:
    """
    Game state management class for the tank battle game.
    
    This class handles the tracking and updating of game state variables
    such as scores, health, and game status.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._game_data: Dict[str, Any] = {
            'score': 0,
            'health': 100,
            'game_over': False,
            'round_number': 1
        }
    
    def update(self, action: Optional[str] = None) -> None:
        """
        Update the game state based on the provided action.
        
        Args:
            action (Optional[str]): The action that triggered the state update.
                                   Common actions include "hit", "destroy", "level_up".
        """
        # Update score based on action
        if action == "hit":
            self._game_data['score'] += 10
        elif action == "destroy":
            self._game_data['score'] += 50
        elif action == "level_up":
            self._game_data['round_number'] += 1
        
        # Decrease health when hit
        if action == "hit":
            self._game_data['health'] = max(0, self._game_data['health'] - 10)
        
        # Check if game is over
        if self._game_data['health'] <= 0:
            self._game_data['game_over'] = True
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing all current game state variables.
        """
        return self._game_data.copy()
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._game_data = {
            'score': 0,
            'health': 100,
            'game_over': False,
            'round_number': 1
        }
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score.
        """
        return self._game_data['score']
    
    def get_health(self) -> int:
        """
        Get the current health value.
        
        Returns:
            int: The current health.
        """
        return self._game_data['health']
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_data['game_over']
    
    def get_round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: The current round number.
        """
        return self._game_data['round_number']