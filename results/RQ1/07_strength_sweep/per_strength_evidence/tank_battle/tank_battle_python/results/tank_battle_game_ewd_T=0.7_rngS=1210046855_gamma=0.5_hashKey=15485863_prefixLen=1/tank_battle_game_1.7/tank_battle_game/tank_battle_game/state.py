"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state including scores, rounds, and game status."""
    
    def __init__(self, score: int = 0, round_number: int = 1, game_over: bool = False) -> None:
        """
        Initialize the game state.
        
        Args:
            score: Current game score
            round_number: Current round number
            game_over: Flag indicating if the game has ended
        """
        self.score = score
        self.round_number = round_number
        self.game_over = game_over
    
    def update(self, event: Optional[Dict[str, Any]] = None) -> None:
        """
        Update the game state based on the given event.
        
        Args:
            event: Dictionary containing event information that may affect game state
        """
        if event is None:
            event = {}
        
        # Handle different types of events that can affect game state
        if event.get('type') == 'projectile_hit':
            # Increase score when projectile hits something
            self.score += 10
            
        elif event.get('type') == 'round_complete':
            # Move to next round
            self.round_number += 1
            
        elif event.get('type') == 'game_over':
            # End the game
            self.game_over = True
            
        elif event.get('type') == 'tank_destroyed':
            # Decrease lives or end game
            self.score -= 5
            
        # Default behavior: increment round number if needed
        # This could be adjusted based on more complex game rules
        if not self.game_over and event.get('type') == 'round_start':
            self.round_number += 1
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get current game state as a dictionary.
        
        Returns:
            Dictionary containing current game state values
        """
        return {
            'score': self.score,
            'round_number': self.round_number,
            'game_over': self.game_over
        }
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self.score = 0
        self.round_number = 1
        self.game_over = False