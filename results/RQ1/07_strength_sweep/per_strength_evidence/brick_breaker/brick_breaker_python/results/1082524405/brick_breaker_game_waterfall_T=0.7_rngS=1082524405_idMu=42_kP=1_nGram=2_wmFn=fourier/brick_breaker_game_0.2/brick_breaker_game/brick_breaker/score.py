"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module provides the Score class which manages the player's score
and determines game end conditions.
"""

from typing import List


class Score:
    """
    Manages the score and game end conditions for the Brick Breaker game.

    Tracks points earned from destroying bricks and determines when the game
    should end based on win/loss criteria.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.

        Args:
            initial_score (int): The starting score. Defaults to 0.
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._total_bricks = 0

    def update(self, points: int, bricks_destroyed: int = 1) -> None:
        """
        Update the score with points earned from destroying bricks.

        Args:
            points (int): Points to add to the current score.
            bricks_destroyed (int): Number of bricks destroyed. Defaults to 1.
        """
        self._score += points
        self._bricks_destroyed += bricks_destroyed

    def get_score(self) -> int:
        """
        Get the current score.

        Returns:
            int: The current score.
        """
        return self._score

    def set_total_bricks(self, total: int) -> None:
        """
        Set the total number of bricks in the game.

        Args:
            total (int): Total number of bricks.
        """
        self._total_bricks = total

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

        Note: This implementation assumes loss condition is when ball falls
        below the paddle, which would typically be handled in the game loop.

        Returns:
            bool: Always returns False in this basic implementation.
        """
        # In a more complex implementation, this might check if the ball
        # has fallen below the paddle or other loss conditions
        return False