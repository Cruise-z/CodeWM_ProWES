"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state including scores, health, and game status."""
    
    def __init__(self, score: int = 0, health: int = 100, game_over: bool = False) -> None:
        """
        Initialize the game state.
        
        Args:
            score: Initial game score
            health: Initial player health
            game_over: Initial game over status
        """
        self.score = score
        self.health = health
        self.game_over = game_over
    
    def update(self, event: Optional[Dict[str, Any]] = None) -> None:
        """
        Update the game state based on events or conditions.
        
        Args:
            event: Optional dictionary containing event data that may affect state
        """
        # Handle different types of events that could modify game state
        if event is None:
            return
            
        # Example event handling - in a real implementation this would be more sophisticated
        if event.get('type') == 'hit':
            self.health -= event.get('damage', 10)
            self.score += event.get('points', 100)
            
        elif event.get('type') == 'collect':
            self.score += event.get('points', 50)
            
        elif event.get('type') == 'game_over':
            self.game_over = True
            
        # Check if game should end due to low health
        if self.health <= 0:
            self.game_over = True
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get current game state as a dictionary.
        
        Returns:
            Dictionary containing current game state values
        """
        return {
            'score': self.score,
            'health': self.health,
            'game_over': self.game_over
        }
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self.score = 0
        self.health = 100
        self.game_over = False