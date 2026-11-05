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
            "score": 0,
            "health": 100,
            "level": 1,
            "game_over": False
        }
    
    def update(self) -> None:
        """Update the game state based on current game conditions.
        
        This method would typically check for win/lose conditions,
        update scores, health, and other game statistics.
        """
        # In a real implementation, this would contain logic to update
        # the game state based on events like collisions, scoring, etc.
        # For now, we'll just ensure the state remains consistent
        self._validate_state()
    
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
        self._game_data = state_data.copy()
        self._validate_state()
    
    def _validate_state(self) -> None:
        """Validate that the game state contains valid values.
        
        Ensures that critical state values are within expected ranges.
        """
        # Ensure health is within valid range
        if self._game_data["health"] < 0:
            self._game_data["health"] = 0
        elif self._game_data["health"] > 100:
            self._game_data["health"] = 100
        
        # Ensure score is non-negative
        if self._game_data["score"] < 0:
            self._game_data["score"] = 0
        
        # Ensure level is positive
        if self._game_data["level"] < 1:
            self._game_data["level"] = 1