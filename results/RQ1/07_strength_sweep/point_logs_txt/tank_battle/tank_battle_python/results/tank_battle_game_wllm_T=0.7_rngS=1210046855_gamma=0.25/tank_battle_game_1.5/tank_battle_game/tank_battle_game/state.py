"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
"""

from typing import Dict, Any


class State:
    """Manages the game state updates and tracking."""

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._game_data: Dict[str, Any] = {
            'score': 0,
            'health': 100,
            'round_number': 1,
            'game_over': False
        }

    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method processes any changes to the game state such as
        score updates, health changes, or round progression.
        """
        # In a more complex implementation, this might:
        # - Update scores based on hits
        # - Decrease health when hit
        # - Advance rounds when conditions met
        # - Check win/lose conditions
        
        # For now, we'll just ensure the state is consistent
        if self._game_data['health'] <= 0:
            self._game_data['game_over'] = True
            
        # Example of updating round number (could be based on events)
        # This is a placeholder for more complex logic
        pass

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            A dictionary containing the current game state data.
        """
        return self._game_data.copy()

    def set_state(self, new_state: Dict[str, Any]) -> None:
        """
        Set the game state to a new value.
        
        Args:
            new_state: A dictionary containing the new game state data.
        """
        self._game_data.update(new_state)