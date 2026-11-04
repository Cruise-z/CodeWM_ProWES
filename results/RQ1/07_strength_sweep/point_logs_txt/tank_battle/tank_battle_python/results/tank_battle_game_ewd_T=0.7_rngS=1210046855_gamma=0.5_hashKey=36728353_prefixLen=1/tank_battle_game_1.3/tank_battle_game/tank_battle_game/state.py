"""
Game state update module for the tank battle game.

This module implements the game state management logic, handling updates
to the overall game state based on events and interactions.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state and updates it based on events."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._game_state = {
            'score': 0,
            'round': 1,
            'is_game_over': False,
            'winner': None
        }
    
    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method would typically handle state transitions, score updates,
        round management, and game end conditions.
        """
        # In a real implementation, this would contain logic to update
        # the game state based on events like collisions, player actions, etc.
        # For now, we'll just increment the round number
        self._game_state['round'] += 1
        
        # Print current state for debugging purposes
        print(f"Game state updated. Current round: {self._game_state['round']}")
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing the current game state.
        """
        return self._game_state.copy()
    
    def set_state(self, state: Dict[str, Any]) -> None:
        """
        Set the game state to a new value.
        
        Args:
            state: A dictionary containing the new game state values.
        """
        self._game_state.update(state)
    
    def reset(self) -> None:
        """
        Reset the game state to its initial values.
        
        This method resets the score, round number, and game over status.
        """
        self._game_state = {
            'score': 0,
            'round': 1,
            'is_game_over': False,
            'winner': None
        }
        print("Game state reset to initial values")