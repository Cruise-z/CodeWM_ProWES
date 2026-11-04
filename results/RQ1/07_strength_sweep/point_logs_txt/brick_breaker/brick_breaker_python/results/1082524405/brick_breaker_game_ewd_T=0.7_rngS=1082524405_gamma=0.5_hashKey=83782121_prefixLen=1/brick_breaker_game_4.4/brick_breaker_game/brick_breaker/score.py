"""
Score tracking and game end conditions for the Brick Breaker game.

This module provides the Score class for managing the player's score
and determining win/loss conditions based on brick destruction.
"""

from typing import Union


class Score:
    """Manages the score and game end conditions for the Brick Breaker game."""

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize a new Score instance.

        Args:
            initial_value: The initial score value (default: 0)
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            The current score
        """
        return self._value

    def update(self, points: Union[int, float]) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the score
        """
        self._value += int(points)

    def is_win(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """
        Check if the player has won the game.

        Args:
            total_bricks: Total number of bricks in the game
            destroyed_bricks: Number of bricks that have been destroyed

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return destroyed_bricks >= total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.

        This method would typically check if the ball has fallen below
        the paddle, but since this information isn't tracked in the score
        class, it always returns False.

        Returns:
            False (this logic needs to be handled elsewhere)
        """
        # In a more complete implementation, this would check if the ball
        # has fallen below the paddle, indicating a loss
        return False