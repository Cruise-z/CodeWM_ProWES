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
            'round': 1,
            'game_over': False,
            'winner': None
        }
    
    def update(self, event: Optional[str] = None, **kwargs) -> None:
        """Update the game state based on events or changes.
        
        Args:
            event: The type of event that occurred (e.g., 'collision', 'shot_fired').
            **kwargs: Additional data related to the event.
        """
        # Handle different types of events
        if event == 'collision':
            # Decrease health when a collision occurs
            if 'health' in self._game_data:
                self._game_data['health'] -= 10
                if self._game_data['health'] <= 0:
                    self._game_data['game_over'] = True
                    self._game_data['winner'] = 'enemy'
                    
        elif event == 'shot_fired':
            # Increase score when a shot is fired
            if 'score' in self._game_data:
                self._game_data['score'] += 5
                
        elif event == 'round_complete':
            # Advance to next round
            if 'round' in self._game_data:
                self._game_data['round'] += 1
                
        elif event == 'game_won':
            # Mark game as won
            self._game_data['game_over'] = True
            self._game_data['winner'] = 'player'
            
        # Update with any additional kwargs
        for key, value in kwargs.items():
            if key in self._game_data:
                self._game_data[key] = value
    
    def get_state(self) -> Dict[str, Any]:
        """Get the current game state.
        
        Returns:
            A dictionary containing all current game state data.
        """
        return self._game_data.copy()
    
    def reset(self) -> None:
        """Reset the game state to initial values."""
        self._game_data = {
            'score': 0,
            'health': 100,
            'round': 1,
            'game_over': False,
            'winner': None
        }