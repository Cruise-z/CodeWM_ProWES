"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on the current conditions and events in the game.
"""

from typing import Dict, Any


class State:
    """
    Game state management system for the tank battle game.
    
    This class encapsulates the logic for updating and maintaining the game state
    including scores, health, and other game-related information.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial game state including score, health, and other relevant parameters.
        """
        self._score: int = 0
        self._health: int = 100
        self._game_over: bool = False
        self._level: int = 1
    
    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method performs all necessary state updates for the current game cycle,
        such as modifying score, health, or game status based on events.
        """
        # In a more complex implementation, this would check for game over conditions
        # and update scores based on hits or other events
        # For now, we'll just ensure the game isn't over and increment level
        if not self._game_over:
            self._level += 1
        
        # Simulate score increase (in a real game, this would depend on hits, etc.)
        self._score += 10
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: A dictionary containing the current game state values.
        """
        return {
            "score": self._score,
            "health": self._health,
            "game_over": self._game_over,
            "level": self._level
        }
    
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over state.
        
        Args:
            game_over (bool): True if the game should be marked as over, False otherwise.
        """
        self._game_over = game_over
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current game score.
        """
        return self._score
    
    def get_health(self) -> int:
        """
        Get the current health value.
        
        Returns:
            int: The current health value.
        """
        return self._health
    
    def get_level(self) -> int:
        """
        Get the current level.
        
        Returns:
            int: The current level number.
        """
        return self._level