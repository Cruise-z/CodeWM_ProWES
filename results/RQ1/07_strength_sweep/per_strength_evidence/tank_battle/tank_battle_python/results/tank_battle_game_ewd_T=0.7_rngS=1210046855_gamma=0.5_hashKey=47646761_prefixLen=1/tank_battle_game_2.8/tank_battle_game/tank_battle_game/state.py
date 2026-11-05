"""
Game state update module for the tank battle game.

This module implements the logic for updating the game state during each frame.
"""

from typing import Dict, Any


class State:
    """
    Game state management class for the tank battle game.
    
    This class handles updating and maintaining the overall game state.
    """
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_running: bool = True
        self._score: int = 0
        self._round_number: int = 1
        self._game_data: Dict[str, Any] = {}
        
    def update(self) -> None:
        """
        Update the game state for the current frame.
        
        This method performs all necessary state updates including:
        - Score tracking
        - Round progression
        - Game data maintenance
        """
        # Increment score (in a real game, this would depend on player actions)
        self._score += 1
        
        # Update game data (placeholder for actual game state information)
        self._game_data['running'] = self._game_running
        self._game_data['score'] = self._score
        self._game_data['round'] = self._round_number
        
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: Current game score
        """
        return self._score
        
    def get_round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: Current round number
        """
        return self._round_number
        
    def is_game_running(self) -> bool:
        """
        Check if the game is currently running.
        
        Returns:
            bool: True if game is running, False otherwise
        """
        return self._game_running
        
    def set_game_running(self, running: bool) -> None:
        """
        Set the game running status.
        
        Args:
            running: New game running status
        """
        self._game_running = running
        
    def get_game_data(self) -> Dict[str, Any]:
        """
        Get all current game data.
        
        Returns:
            Dict[str, Any]: Dictionary containing current game state data
        """
        return self._game_data.copy()