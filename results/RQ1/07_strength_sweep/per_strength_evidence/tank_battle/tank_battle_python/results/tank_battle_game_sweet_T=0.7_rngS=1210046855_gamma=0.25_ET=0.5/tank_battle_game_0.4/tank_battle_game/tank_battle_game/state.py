"""
Game state management module for the tank battle game.

This module implements the State class which handles updating and managing
the overall game state during gameplay.
"""

from typing import Dict, Any


class State:
    """
    Game state manager for the tank battle game.
    
    This class encapsulates the management of game state variables and
    provides methods to update and query the current game state.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial game state with default values for all state variables.
        """
        self._game_data: Dict[str, Any] = {
            'score': 0,
            'health': 100,
            'level': 1,
            'is_game_over': False,
            'is_paused': False
        }
    
    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method performs necessary updates to the game state such as
        score adjustments, health changes, level progression, and game over conditions.
        """
        # Example state updates - in a real implementation this would be more complex
        # For now, we'll just simulate some basic state changes
        
        # Increment score (simulated)
        self._game_data['score'] += 10
        
        # Decrease health (simulated)
        self._game_data['health'] -= 1
        
        # Check for game over condition
        if self._game_data['health'] <= 0:
            self._game_data['is_game_over'] = True
        
        # Check for level progression (simulated)
        if self._game_data['score'] >= 100:
            self._game_data['level'] += 1
            self._game_data['score'] = 0  # Reset score for next level
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing all current game state variables.
        """
        return self._game_data.copy()
    
    def set_state(self, new_state: Dict[str, Any]) -> None:
        """
        Set the game state to new values.
        
        Args:
            new_state (Dict[str, Any]): A dictionary containing new game state values.
        """
        self._game_data.update(new_state)
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_data.get('is_game_over', False)
    
    def is_paused(self) -> bool:
        """
        Check if the game is paused.
        
        Returns:
            bool: True if the game is paused, False otherwise.
        """
        return self._game_data.get('is_paused', False)
    
    def pause(self) -> None:
        """
        Pause the game.
        """
        self._game_data['is_paused'] = True
    
    def resume(self) -> None:
        """
        Resume the game.
        """
        self._game_data['is_paused'] = False