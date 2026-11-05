"""
Game state update module for the tank battle game.

This module implements the game state management logic.
"""

from typing import Dict, Any


class State:
    """Manages the game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_data: Dict[str, Any] = {
            'score': 0,
            'health': 100,
            'level': 1,
            'game_over': False
        }
    
    def update(self) -> None:
        """Update the game state based on current game conditions.
        
        This method would typically check for win/lose conditions,
        update scores, health, and other game statistics.
        """
        # In a real implementation, this would contain logic to update
        # the game state based on events like collisions, scoring, etc.
        # For now, we'll just ensure the state remains consistent
        if self._game_data['health'] <= 0:
            self._game_data['game_over'] = True
    
    @property
    def game_data(self) -> Dict[str, Any]:
        """Get the current game state data.
        
        Returns:
            A dictionary containing all game state information.
        """
        return self._game_data.copy()
    
    def set_score(self, score: int) -> None:
        """Set the current score.
        
        Args:
            score: The new score value.
        """
        self._game_data['score'] = score
    
    def set_health(self, health: int) -> None:
        """Set the current health.
        
        Args:
            health: The new health value.
        """
        self._game_data['health'] = health
    
    def set_level(self, level: int) -> None:
        """Set the current level.
        
        Args:
            level: The new level value.
        """
        self._game_data['level'] = level
    
    def get_score(self) -> int:
        """Get the current score.
        
        Returns:
            The current score.
        """
        return self._game_data['score']
    
    def get_health(self) -> int:
        """Get the current health.
        
        Returns:
            The current health.
        """
        return self._game_data['health']
    
    def get_level(self) -> int:
        """Get the current level.
        
        Returns:
            The current level.
        """
        return self._game_data['level']
    
    def is_game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_data['game_over']