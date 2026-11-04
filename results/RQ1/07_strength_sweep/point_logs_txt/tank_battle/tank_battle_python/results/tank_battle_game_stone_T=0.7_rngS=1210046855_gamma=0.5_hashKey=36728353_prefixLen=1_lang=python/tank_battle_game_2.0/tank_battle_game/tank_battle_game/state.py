"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
"""

from typing import Optional


class State:
    """Manages the overall game state and updates it based on game events."""

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._score = 0
        self._game_over = False
        self._round_number = 1

    def update(self) -> Optional[str]:
        """
        Update the game state based on current conditions.
        
        This method handles state transitions and updates based on game events
        such as collisions, scoring, and round progression.
        
        Returns:
            A string describing the state update result, or None if no update occurred
        """
        # In a real implementation, this would check for game over conditions
        # and update scores, rounds, etc.
        # For now, we'll just increment the round number and print a message
        
        if not self._game_over:
            self._round_number += 1
            print(f"Round {self._round_number} started")
            return f"State updated to round {self._round_number}"
        else:
            print("Game over - no further state updates")
            return "Game over - no further updates"