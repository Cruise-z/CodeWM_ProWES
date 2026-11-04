"""
Game state update module for the tank battle game.

This module implements the logic for updating the game state
based on events and changes in the game world.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state and updates it based on game events."""
    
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
        
        This method is responsible for updating various aspects of the game state
        such as score, health, level, and game over conditions.
        """
        # Example state updates - in a real game these would be more complex
        # and depend on game events like collisions, scoring, etc.
        
        # Increment score (this would typically be based on game events)
        self._game_data['score'] += 1
        
        # Decrease health if needed (example logic)
        if self._game_data['health'] > 0:
            self._game_data['health'] -= 0.1
        
        # Check for game over condition
        if self._game_data['health'] <= 0:
            self._game_data['game_over'] = True
        
        # Level up logic (example)
        if self._game_data['score'] >= 100:
            self._game_data['level'] += 1
            self._game_data['score'] = 0  # Reset score for next level
    
    def get_state(self) -> Dict[str, Any]:
        """Get the current game state.
        
        Returns:
            A dictionary containing all current game state data.
        """
        return self._game_data.copy()
    
    def set_state(self, state: Dict[str, Any]) -> None:
        """Set the game state to the provided values.
        
        Args:
            state: A dictionary containing game state data to set.
        """
        self._game_data.update(state)
    
    def get_score(self) -> int:
        """Get the current game score.
        
        Returns:
            The current game score.
        """
        return self._game_data.get('score', 0)
    
    def get_health(self) -> float:
        """Get the current health value.
        
        Returns:
            The current health value.
        """
        return self._game_data.get('health', 100.0)
    
    def get_level(self) -> int:
        """Get the current level.
        
        Returns:
            The current level number.
        """
        return self._game_data.get('level', 1)
    
    def is_game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_data.get('game_over', False)