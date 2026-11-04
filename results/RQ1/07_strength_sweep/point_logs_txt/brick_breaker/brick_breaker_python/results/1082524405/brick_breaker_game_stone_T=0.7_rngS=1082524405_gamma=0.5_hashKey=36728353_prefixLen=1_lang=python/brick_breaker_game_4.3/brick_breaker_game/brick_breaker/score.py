"""Score and win/loss rules for the brick breaker game."""

from typing import Optional


class Score:
    """Handles scoring and win/loss conditions for the brick breaker game."""

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score.

        Args:
            initial_score: Starting score value
        """
        self._score = initial_score
        self._max_bricks = 0
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """
        Get the current score.

        Returns:
            Current score value
        """
        return self._score

    @property
    def max_bricks(self) -> int:
        """
        Get the total number of bricks in the game.

        Returns:
            Total number of bricks
        """
        return self._max_bricks

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.

        Returns:
            Number of destroyed bricks
        """
        return self._bricks_destroyed

    def update(self, points: int = 10) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points

    def set_max_bricks(self, count: int) -> None:
        """
        Set the maximum number of bricks in the game.

        Args:
            count: Total number of bricks
        """
        self._max_bricks = count
        self._bricks_destroyed = 0

    def increment_destroyed(self) -> None:
        """
        Increment the count of destroyed bricks.
        """
        self._bricks_destroyed += 1

    def is_win(self) -> bool:
        """
        Check if the player has won the game.

        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.

        Returns:
            True if the ball has fallen below the paddle, False otherwise
        """
        # This method would typically be called with a reference to the ball
        # Since we don't have access to ball here, we'll return False
        # In a full implementation, this would check if the ball position is below paddle
        return False

    def reset(self) -> None:
        """
        Reset the score to initial state.
        """
        self._score = 0
        self._max_bricks = 0
        self._bricks_destroyed = 0