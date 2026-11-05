"""
Game state update module for the tank battle game.

This module implements the State class which handles updating
the game state based on events and conditions.
"""

from typing import Optional


class State:
    """Handles updating and managing the game state."""

    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state variables.
        """
        self._score = 0
        self._game_over = False
        self._round_number = 1

    def update(self) -> Optional[bool]:
        """
        Update the game state based on current conditions.
        
        This method would typically update scores, check win/lose conditions,
        and manage round transitions.
        
        Returns:
            bool: True if state was updated successfully, None otherwise
        """
        # Simple state update logic
        if not self._game_over:
            self._score += 10
            print(f"Game state updated. Score: {self._score}, Round: {self._round_number}")
            return True
        else:
            print("Game over state reached")
            return False

    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: Current game score
        """
        return self._score

    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if game is over, False otherwise
        """
        return self._game_over

    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over state.
        
        Args:
            game_over: Boolean indicating if game should be marked as over
        """
        self._game_over = game_over

    def get_round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: Current round number
        """
        return self._round_number

    def next_round(self) -> None:
        """
        Advance to the next round.
        """
        self._round_number += 1
        print(f"Advancing to round {self._round_number}")