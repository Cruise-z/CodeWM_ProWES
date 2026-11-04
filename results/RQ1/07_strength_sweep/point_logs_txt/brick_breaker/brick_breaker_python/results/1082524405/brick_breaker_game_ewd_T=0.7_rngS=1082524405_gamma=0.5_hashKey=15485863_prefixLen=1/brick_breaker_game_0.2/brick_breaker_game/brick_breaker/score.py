"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module manages the player's score and determines game win/loss states.
"""

from typing import List


class Score:
    """
    Manages the player's score and game state conditions.

    Tracks points earned from destroying bricks and determines
    when the player has won or lost the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.

        Args:
            initial_score (int): The starting score. Defaults to 0.
        """
        self._current_score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    @property
    def current_score(self) -> int:
        """Get the current score."""
        return self._current_score

    @property
    def bricks_destroyed(self) -> int:
        """Get the number of bricks destroyed."""
        return self._bricks_destroyed

    @property
    def total_bricks(self) -> int:
        """Get the total number of bricks in the game."""
        return self._total_bricks

    def update(self, points: int) -> None:
        """
        Update the score with points earned from destroying a brick.

        Args:
            points (int): Points to add to the current score.
        """
        self._current_score += points
        self._bricks_destroyed += 1

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.

        Args:
            count (int): Total number of bricks.
        """
        self._total_bricks = count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.

        Returns:
            bool: True if all bricks have been destroyed, False otherwise.
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.

        This is a placeholder method that can be extended
        to implement loss conditions (e.g., ball falling below paddle).

        Returns:
            bool: Always returns False for now.
        """
        # Placeholder for loss condition logic
        # Could check if ball falls below paddle
        return False