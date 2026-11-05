"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state including scores, rounds, and game status."""

    def __init__(self, score: int = 0, round_number: int = 1, game_over: bool = False) -> None:
        """
        Initialize the game state.
        
        Args:
            score: Initial score of the game (default: 0).
            round_number: Current round number (default: 1).
            game_over: Boolean indicating if the game has ended (default: False).
        """
        self._score = score
        self._round_number = round_number
        self._game_over = game_over

    def update(self, collision_detected: bool = False, 
               projectile_destroyed: bool = False) -> None:
        """
        Update the game state based on game events.
        
        Args:
            collision_detected: Boolean indicating if a collision occurred (default: False).
            projectile_destroyed: Boolean indicating if a projectile was destroyed (default: False).
        """
        # Increase score when a projectile is destroyed
        if projectile_destroyed:
            self._score += 10
            
        # Check for game over conditions
        if collision_detected:
            self._game_over = True
            
        # Advance to next round if conditions are met
        if self._score >= 100:  # Example condition for advancing rounds
            self._round_number += 1
            self._score = 0  # Reset score for new round

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dictionary containing the current game state values.
        """
        return {
            "score": self._score,
            "round_number": self._round_number,
            "game_over": self._game_over
        }

    def reset(self) -> None:
        """Reset the game state to initial values."""
        self._score = 0
        self._round_number = 1
        self._game_over = False

    @property
    def score(self) -> int:
        """Get the current score."""
        return self._score

    @property
    def round_number(self) -> int:
        """Get the current round number."""
        return self._round_number

    @property
    def game_over(self) -> bool:
        """Check if the game is over."""
        return self._game_over