"""
Game state update module for the tank battle game.

This module implements the game state management logic as part of the
pure rules layer.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_data: Dict[str, Any] = {
            'score': 0,
            'health': 100,
            'level': 1,
            'game_over': False
        }
    
    def update(self) -> None:
        """Update the game state based on current conditions.
        
        This method would typically handle scoring, health updates,
        level progression, and game over conditions, but for this minimal
        implementation we'll just log that the state was updated.
        """
        # Implementation would typically involve:
        # - Updating score based on hits
        # - Reducing health when damaged
        # - Checking win/lose conditions
        # - Managing game progression
        pass
    
    def get_state(self) -> Dict[str, Any]:
        """Get the current game state.
        
        Returns:
            Dict[str, Any]: A dictionary containing current game state data.
        """
        return self._game_data.copy()
    
    def set_state(self, state_data: Dict[str, Any]) -> None:
        """Set the game state to the provided data.
        
        Args:
            state_data: Dictionary containing game state information to set.
        """
        self._game_data.update(state_data)
    
    def increment_score(self, points: int) -> None:
        """Increment the player's score.
        
        Args:
            points: Number of points to add to the score.
        """
        self._game_data['score'] += points
    
    def update_health(self, change: int) -> None:
        """Update the player's health.
        
        Args:
            change: Amount to change health by (can be positive or negative).
        """
        self._game_data['health'] += change
        # Ensure health doesn't go below 0
        if self._game_data['health'] < 0:
            self._game_data['health'] = 0
    
    def is_game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_data['game_over']
    
    def set_game_over(self, game_over: bool) -> None:
        """Set the game over status.
        
        Args:
            game_over: True to mark game as over, False otherwise.
        """
        self._game_data['game_over'] = game_over