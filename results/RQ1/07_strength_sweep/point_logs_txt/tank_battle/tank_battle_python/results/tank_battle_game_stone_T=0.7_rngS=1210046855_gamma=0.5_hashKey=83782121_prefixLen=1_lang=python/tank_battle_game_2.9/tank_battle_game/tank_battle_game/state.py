"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on game events and rules.
"""

from typing import Dict, Any


class State:
    """Handles game state updates and management."""
    
    def __init__(self) -> None:
        """Initialize the game state manager."""
        self._game_data: Dict[str, Any] = {
            'score': 0,
            'health': 100,
            'level': 1,
            'game_over': False
        }
    
    def update(self) -> None:
        """Update the game state based on current conditions."""
        # In a real implementation, this would update the game state
        # based on game events, player actions, and rules
        print("Updating game state...")
        
        # Example state updates
        if self._game_data['health'] <= 0:
            self._game_data['game_over'] = True
            print("Game Over!")
        
        # Increment score (example logic)
        self._game_data['score'] += 10
        print(f"Current score: {self._game_data['score']}")
    
    def get_state(self) -> Dict[str, Any]:
        """Get the current game state.
        
        Returns:
            A dictionary containing the current game state data.
        """
        return self._game_data.copy()
    
    def set_state(self, state_data: Dict[str, Any]) -> None:
        """Set the game state to the provided data.
        
        Args:
            state_data: A dictionary containing game state data to set.
        """
        self._game_data.update(state_data)
    
    def reset(self) -> None:
        """Reset the game state to initial values."""
        self._game_data = {
            'score': 0,
            'health': 100,
            'level': 1,
            'game_over': False
        }
        print("Game state reset to initial values.")