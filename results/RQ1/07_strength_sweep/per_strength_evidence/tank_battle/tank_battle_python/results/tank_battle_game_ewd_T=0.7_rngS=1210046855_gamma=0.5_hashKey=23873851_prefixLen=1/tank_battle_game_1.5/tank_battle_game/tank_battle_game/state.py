"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state including scores, round information, etc."""

    def __init__(self, score: int = 0, round_number: int = 1) -> None:
        """
        Initialize the game state with default values.
        
        Args:
            score: Initial score of the game (default: 0)
            round_number: Current round number (default: 1)
        """
        self._score = score
        self._round_number = round_number
        self._game_over = False

    def update(self, collision_detected: bool = False, 
               projectile_fired: bool = False) -> Dict[str, Any]:
        """
        Update the game state based on recent events.
        
        Args:
            collision_detected: Whether a collision occurred in the last frame (default: False)
            projectile_fired: Whether a projectile was fired in the last frame (default: False)
            
        Returns:
            Dict[str, Any]: Dictionary containing the updated state information
        """
        # Increment score if collision detected
        if collision_detected:
            self._score += 10
            
        # Update round number (in a real game, this might be based on time or events)
        # For simplicity, we'll just increment after each update cycle
        self._round_number += 1
        
        # In a more complex implementation, this might check win/lose conditions
        # For now, we'll keep game_over as False unless explicitly set
        state_info = {
            "score": self._score,
            "round_number": self._round_number,
            "game_over": self._game_over
        }
        
        return state_info

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state.
        
        Returns:
            Dict[str, Any]: Dictionary containing current state information
        """
        return {
            "score": self._score,
            "round_number": self._round_number,
            "game_over": self._game_over
        }

    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over: Boolean indicating if the game should end
        """
        self._game_over = game_over

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._score = 0
        self._round_number = 1
        self._game_over = False