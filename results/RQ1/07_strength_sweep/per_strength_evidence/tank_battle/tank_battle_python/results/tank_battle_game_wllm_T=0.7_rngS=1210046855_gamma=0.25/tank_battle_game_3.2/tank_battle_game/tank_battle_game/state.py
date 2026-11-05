"""
Game state update module for the tank battle game.

This module implements the game state update logic, handling the management
of game state changes and updates based on game events.
"""

from typing import Dict, Any


class State:
    """Manages the game state and handles state updates."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_state: Dict[str, Any] = {
            'score': 0,
            'round': 1,
            'is_game_over': False,
            'winner': None
        }
    
    def update(self) -> None:
        """Update the game state based on recent events.
        
        This method would typically process game events and update the internal
        state accordingly. For this implementation, it simply prints a message
        indicating that the state was updated.
        """
        # In a more complex implementation, this would process events
        # and update the game state accordingly
        print("Game state updated")
    
    def get_state(self) -> Dict[str, Any]:
        """Get the current game state.
        
        Returns:
            A dictionary containing the current game state values.
        """
        return self._game_state.copy()
    
    def set_state(self, state: Dict[str, Any]) -> None:
        """Set the game state to the provided values.
        
        Args:
            state: A dictionary containing game state values to set.
        """
        self._game_state.update(state)
    
    def increment_score(self, points: int) -> None:
        """Increment the game score by the specified amount.
        
        Args:
            points: The number of points to add to the score.
        """
        self._game_state['score'] += points
    
    def next_round(self) -> None:
        """Advance to the next round."""
        self._game_state['round'] += 1
    
    def end_game(self, winner: str = None) -> None:
        """End the game and optionally declare a winner.
        
        Args:
            winner: Optional name of the winning player/team.
        """
        self._game_state['is_game_over'] = True
        self._game_state['winner'] = winner