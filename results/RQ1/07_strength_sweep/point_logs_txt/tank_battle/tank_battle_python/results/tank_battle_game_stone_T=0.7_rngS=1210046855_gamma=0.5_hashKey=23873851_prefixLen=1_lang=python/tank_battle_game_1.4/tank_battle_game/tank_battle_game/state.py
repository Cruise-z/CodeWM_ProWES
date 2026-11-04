"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state
during the gameplay cycle.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state including scores, round information, etc."""

    def __init__(self, score: int = 0, round_number: int = 1) -> None:
        """
        Initialize the game state.
        
        Args:
            score: Initial score for the game (default: 0)
            round_number: Current round number (default: 1)
        """
        self._score = score
        self._round_number = round_number
        self._game_over = False

    def update(self, 
               collision_detected: bool = False,
               projectile_fired: bool = False,
               tank_moved: bool = False) -> Dict[str, Any]:
        """
        Update the game state based on recent events.
        
        Args:
            collision_detected: Whether a collision was detected (default: False)
            projectile_fired: Whether a projectile was fired (default: False)
            tank_moved: Whether the tank moved (default: False)
            
        Returns:
            Dictionary containing the updated game state information
        """
        # Update score if a collision occurred
        if collision_detected:
            self._score += 10
            
        # Increment round number if tank moved or projectile fired
        if tank_moved or projectile_fired:
            self._round_number += 1
            
        # Check if game should end (simple condition for demo purposes)
        if self._round_number > 10:
            self._game_over = True
            
        # Return current state as dictionary
        return {
            "score": self._score,
            "round_number": self._round_number,
            "game_over": self._game_over
        }

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing the current game state information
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