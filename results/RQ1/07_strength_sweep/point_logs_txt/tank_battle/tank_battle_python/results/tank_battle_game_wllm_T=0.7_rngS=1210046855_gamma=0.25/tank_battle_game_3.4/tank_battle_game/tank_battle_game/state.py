"""
Game state update module for the tank battle game.

This module implements the game state management logic,
handling updates to the game's current state based on events.
"""

from typing import Dict, Any


class State:
    """Manages the game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_data: Dict[str, Any] = {
            'score': 0,
            'health': 100,
            'round': 1,
            'game_over': False
        }
    
    def update(self) -> None:
        """Update the game state based on recent events.
        
        This method would typically process game events and update
        the internal state accordingly. For now, it just prints a message
        indicating that the state was updated.
        """
        # In a real implementation, this would contain logic to update
        # the game state based on events like collisions, scoring, etc.
        print("Game state updated")
    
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
    
    def increment_score(self, points: int) -> None:
        """Increment the game score by the specified amount.
        
        Args:
            points: The number of points to add to the score.
        """
        self._game_data['score'] += points
    
    def decrement_health(self, damage: int) -> None:
        """Decrement the player's health by the specified amount.
        
        Args:
            damage: The amount of damage to inflict.
        """
        self._game_data['health'] -= damage
        if self._game_data['health'] < 0:
            self._game_data['health'] = 0
    
    def next_round(self) -> None:
        """Advance to the next round."""
        self._game_data['round'] += 1
    
    def end_game(self) -> None:
        """Mark the game as over."""
        self._game_data['game_over'] = True