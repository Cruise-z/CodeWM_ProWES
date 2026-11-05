"""
Game state management module for the tank battle game.

This module implements the game state update logic, handling the
tracking and updating of game state information such as scores,
rounds, and game status.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state including scores, rounds, and status."""

    def __init__(self, score: int = 0, round_number: int = 1, 
                 game_over: bool = False) -> None:
        """
        Initialize the game state with default values.
        
        Args:
            score: Current game score (default: 0)
            round_number: Current round number (default: 1)
            game_over: Whether the game has ended (default: False)
        """
        self._score = score
        self._round_number = round_number
        self._game_over = game_over

    def update(self, collision_detected: Optional[bool] = False,
               projectile_destroyed: Optional[bool] = False) -> None:
        """
        Update the game state based on game events.
        
        Args:
            collision_detected: Whether a collision was detected (default: False)
            projectile_destroyed: Whether the projectile was destroyed (default: False)
        """
        # Increase score if collision detected
        if collision_detected:
            self._score += 10
            
        # Increment round number if projectile is destroyed
        if projectile_destroyed:
            self._round_number += 1
            
        # Check if game should end (simple condition for demo)
        if self._round_number > 5:
            self._game_over = True

    def get_state(self) -> Dict[str, Any]:
        """
        Get current game state as a dictionary.
        
        Returns:
            Dict containing current game state information
        """
        return {
            "score": self._score,
            "round_number": self._round_number,
            "game_over": self._game_over
        }

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._score = 0
        self._round_number = 1
        self._game_over = False