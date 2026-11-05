"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state including scores, rounds, and game status."""

    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial state of the game including score, round count,
        and game status flags.
        """
        self._score = 0
        self._round = 1
        self._game_over = False
        self._winner = None

    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method processes any changes to the game state such as scoring,
        round progression, or game end conditions.
        """
        # In a more complex implementation, this might:
        # - Check for win/lose conditions
        # - Update scores based on recent events
        # - Manage round transitions
        # - Update game status flags
        
        # Example: Increment round counter
        self._round += 1
        
        # Example: Simple scoring logic (could be more complex)
        # For now, we'll just increment score by a fixed amount
        self._score += 10
        
        # Example: Check for game over condition (simplified)
        if self._round > 10:  # Game ends after 10 rounds
            self._game_over = True
            self._winner = "Player" if self._score > 50 else "Enemy"

    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            A dictionary containing current game state information.
        """
        return {
            "score": self._score,
            "round": self._round,
            "game_over": self._game_over,
            "winner": self._winner
        }

    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        Clears all game progress and resets to the starting state.
        """
        self._score = 0
        self._round = 1
        self._game_over = False
        self._winner = None