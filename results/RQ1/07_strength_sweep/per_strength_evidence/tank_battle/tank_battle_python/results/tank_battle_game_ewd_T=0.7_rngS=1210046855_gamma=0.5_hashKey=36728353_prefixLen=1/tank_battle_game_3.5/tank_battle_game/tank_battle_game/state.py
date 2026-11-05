"""
Game state update module for the tank battle game.

This module implements the logic for updating the game state
based on events and changes in the game world.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state and updates it based on events."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_data: Dict[str, Any] = {
            'score': 0,
            'health': 100,
            'level': 1,
            'game_over': False,
            'winner': None
        }
    
    def update(self, event: Optional[str] = None, **kwargs) -> None:
        """Update the game state based on events or changes.
        
        Args:
            event: An optional event name that triggered the state change.
            **kwargs: Additional data that might be needed for state updates.
        """
        # Handle different types of events that could affect game state
        if event == 'projectile_hit':
            # Increase score when projectile hits something
            self._game_data['score'] += 10
            
        elif event == 'tank_destroyed':
            # Decrease health when tank is destroyed
            self._game_data['health'] -= 25
            if self._game_data['health'] <= 0:
                self._game_data['game_over'] = True
                self._game_data['winner'] = 'enemy'
                
        elif event == 'level_complete':
            # Advance to next level
            self._game_data['level'] += 1
            self._game_data['score'] += 50
            
        elif event == 'game_won':
            # Mark game as won
            self._game_data['game_over'] = True
            self._game_data['winner'] = 'player'
            
        # Update any additional state data passed in kwargs
        for key, value in kwargs.items():
            if key in self._game_data:
                self._game_data[key] = value
    
    def get_data(self) -> Dict[str, Any]:
        """Get a copy of the current game state data.
        
        Returns:
            A dictionary containing all current game state data.
        """
        return self._game_data.copy()
    
    def reset(self) -> None:
        """Reset the game state to initial values."""
        self._game_data = {
            'score': 0,
            'health': 100,
            'level': 1,
            'game_over': False,
            'winner': None
        }