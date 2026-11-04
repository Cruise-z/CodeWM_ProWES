"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
"""

from typing import Optional


class State:
    """Handles updating the game state based on events and conditions."""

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
        
        Performs state updates such as scoring, round progression,
        and game over conditions.
        
        Returns:
            A string describing the state update result, or None if no update occurred
        """
        # In a real implementation, this would contain actual state update logic
        # For now, we'll just increment the round number and print a message
        self._round_number += 1
        print(f"Game state updated. Round: {self._round_number}, Score: {self._score}")
        return "State updated"