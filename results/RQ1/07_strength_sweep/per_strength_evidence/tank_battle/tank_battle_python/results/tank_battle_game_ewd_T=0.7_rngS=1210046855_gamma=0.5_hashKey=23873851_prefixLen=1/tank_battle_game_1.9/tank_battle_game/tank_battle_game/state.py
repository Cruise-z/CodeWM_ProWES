"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state
during the tank battle game lifecycle.
"""

from typing import Optional


class State:
    """Manages the overall game state including scores, round information, etc."""

    def __init__(self, score: int = 0, round_number: int = 1) -> None:
        """
        Initialize the game state with default values.
        
        Args:
            score: Initial score for the game.
            round_number: Current round number of the game.
        """
        self._score = score
        self._round_number = round_number

    def update(self) -> Optional[bool]:
        """
        Update the game state based on recent events.
        
        This method processes any changes to the game state such as
        scoring points, advancing rounds, or updating game statistics.
        
        Returns:
            bool: True if the state was updated successfully, None otherwise.
        """
        # In a more complex implementation, this would process
        # game events and update the state accordingly
        print(f"Game state updated. Score: {self._score}, Round: {self._round_number}")
        return True