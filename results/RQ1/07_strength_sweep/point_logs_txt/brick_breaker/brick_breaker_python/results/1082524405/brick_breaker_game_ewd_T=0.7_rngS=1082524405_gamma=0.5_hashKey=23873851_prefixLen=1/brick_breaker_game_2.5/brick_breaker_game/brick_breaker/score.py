"""Score tracking and win/loss conditions for the Brick Breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_score: int = 0) -> None:
        """Initialize the score tracker.

        Args:
            initial_score: Starting score value.
        """
        self._score = initial_score
        self._max_score = 0

    @property
    def value(self) -> int:
        """Get the current score.

        Returns:
            int: Current score value.
        """
        return self._score

    @property
    def max_score(self) -> int:
        """Get the maximum possible score.

        Returns:
            int: Maximum possible score.
        """
        return self._max_score

    def update(self, points: int) -> None:
        """Update the score by adding points.

        Args:
            points: Points to add to the current score.
        """
        self._score += points
        self._max_score = max(self._max_score, self._score)

    def is_win(self, total_bricks: int) -> bool:
        """Check if the player has won the game.

        Args:
            total_bricks: Total number of bricks in the game.

        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        # In this simple implementation, we assume winning condition
        # is achieved when all bricks are destroyed
        # This would typically be checked elsewhere in the game logic
        # based on how many bricks remain
        return False  # Placeholder, actual logic depends on game state

    def is_loss(self) -> bool:
        """Check if the player has lost the game.

        Returns:
            bool: True if the ball has fallen below the paddle, False otherwise.
        """
        # In this simple implementation, loss condition is not directly tracked
        # This would typically be checked elsewhere in the game logic
        # based on ball position relative to paddle
        return False  # Placeholder, actual logic depends on game state

    def reset(self) -> None:
        """Reset the score to zero."""
        self._score = 0
        self._max_score = 0