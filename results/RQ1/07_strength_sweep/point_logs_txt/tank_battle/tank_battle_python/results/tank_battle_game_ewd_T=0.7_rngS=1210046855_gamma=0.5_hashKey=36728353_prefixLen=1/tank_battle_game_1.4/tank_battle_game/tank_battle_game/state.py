"""
Game state update module for the tank battle game.

This module implements the logic for updating the game state based on
game events and conditions.
"""

from typing import Dict, Any


class State:
    """Manages the game state updates."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._game_state = {
            'score': 0,
            'health': 100,
            'round': 1,
            'is_game_over': False,
            'winner': None
        }
    
    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method would typically handle state transitions, score updates,
        health changes, and other game logic that affects the overall state.
        """
        # In a real implementation, this would contain complex state update logic
        # For now, we'll just print a message indicating state update
        print("Game state updated")
        
        # Example of state modification (in a real game, this would be more complex)
        if self._game_state['health'] <= 0:
            self._game_state['is_game_over'] = True
            self._game_state['winner'] = 'Enemy'
        elif self._game_state['score'] >= 1000:
            self._game_state['is_game_over'] = True
            self._game_state['winner'] = 'Player'
    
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
        
        This method restores the game to its default state, useful for restarting
        the game or initializing a new round.
        """
        self._game_state = {
            'score': 0,
            'health': 100,
            'round': 1,
            'is_game_over': False,
            'winner': None
        }