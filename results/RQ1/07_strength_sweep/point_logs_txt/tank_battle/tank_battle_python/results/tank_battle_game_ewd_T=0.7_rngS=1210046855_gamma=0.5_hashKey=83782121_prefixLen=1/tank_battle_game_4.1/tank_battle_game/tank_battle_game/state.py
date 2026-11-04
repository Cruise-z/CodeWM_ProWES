"""
Game state update module for the tank battle game.

This module implements the logic for updating the game state during each frame.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state and updates it accordingly."""
    
    def __init__(self) -> None:
        """Initialize the game state manager."""
        self._game_data: Dict[str, Any] = {
            'score': 0,
            'health': 100,
            'level': 1,
            'game_over': False
        }
    
    def update(self) -> None:
        """Update the game state based on current conditions.
        
        This method would typically handle scoring, health changes,
        level progression, and other game state modifications.
        """
        # In a more complex implementation, this could check for win/lose conditions,
        # update scores, modify health, etc.
        
        # For now, we'll just ensure the state remains consistent
        if self._game_data['health'] <= 0:
            self._game_data['game_over'] = True
        elif self._game_data['score'] >= 1000:
            self._game_data['level'] += 1
            self._game_data['score'] = 0  # Reset score for next level
    
    def get_state(self) -> Dict[str, Any]:
        """Get the current game state.
        
        Returns:
            A dictionary containing all game state information
        """
        return self._game_data.copy()
    
    def set_score(self, score: int) -> None:
        """Set the current game score.
        
        Args:
            score: The new score value
        """
        self._game_data['score'] = score
    
    def add_score(self, points: int) -> None:
        """Add points to the current game score.
        
        Args:
            points: The number of points to add
        """
        self._game_data['score'] += points
    
    def get_score(self) -> int:
        """Get the current game score.
        
        Returns:
            The current score
        """
        return self._game_data['score']
    
    def set_health(self, health: int) -> None:
        """Set the current health value.
        
        Args:
            health: The new health value
        """
        self._game_data['health'] = health
    
    def reduce_health(self, amount: int) -> None:
        """Reduce the current health by a specified amount.
        
        Args:
            amount: The amount of health to reduce
        """
        self._game_data['health'] = max(0, self._game_data['health'] - amount)
    
    def get_health(self) -> int:
        """Get the current health value.
        
        Returns:
            The current health value
        """
        return self._game_data['health']
    
    def is_game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_data['game_over']
    
    def reset(self) -> None:
        """Reset the game state to initial values."""
        self._game_data = {
            'score': 0,
            'health': 100,
            'level': 1,
            'game_over': False
        }