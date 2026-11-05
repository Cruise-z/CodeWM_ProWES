"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module provides the Score class which manages the player's score
and determines game win/loss conditions.
"""

from typing import List


class Score:
    """
    Manages the score and game state for the Brick Breaker game.

    Tracks points earned from destroying bricks and determines
    when the player wins or loses the game.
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
        """
        Get the current score.

        Returns:
            int: The current score.
        """
        return self._current_score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.

        Returns:
            int: Number of bricks destroyed.
        """
        return self._bricks_destroyed

    @property
    def total_bricks(self) -> int:
        """
        Get the total number of bricks in the game.

        Returns:
            int: Total number of bricks.
        """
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

        The player wins when all bricks have been destroyed.

        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return self._bricks_destroyed >= self._total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.

        The player loses when the ball falls below the paddle.

        Returns:
            bool: True if the game is lost, False otherwise.
        """
        # This is a placeholder implementation
        # In a full implementation, this would check if the ball has fallen
        # below the paddle area, but that logic is handled elsewhere
        return False