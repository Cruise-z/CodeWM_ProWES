"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state including scores, health, and game status."""

    def __init__(self, initial_score: int = 0, initial_health: int = 100) -> None:
        """
        Initialize the game state with default values.
        
        Args:
            initial_score: Initial score for the game.
            initial_health: Initial health for the player.
        """
        self._score = initial_score
        self._health = initial_health
        self._game_over = False
        self._winner = None

    def update(self, collision_detected: Optional[bool] = None) -> None:
        """
        Update the game state based on game events.
        
        Args:
            collision_detected: Boolean indicating if a collision occurred.
        """
        # Handle collision detection result
        if collision_detected is True:
            self._health -= 10
            self._score += 10
            
        # Check if game should end
        if self._health <= 0:
            self._game_over = True
            self._winner = "Enemy"
        elif self._score >= 100:
            self._game_over = True
            self._winner = "Player"

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing current game state information.
        """
        return {
            "score": self._score,
            "health": self._health,
            "game_over": self._game_over,
            "winner": self._winner
        }

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._score = 0
        self._health = 100
        self._game_over = False
        self._winner = None