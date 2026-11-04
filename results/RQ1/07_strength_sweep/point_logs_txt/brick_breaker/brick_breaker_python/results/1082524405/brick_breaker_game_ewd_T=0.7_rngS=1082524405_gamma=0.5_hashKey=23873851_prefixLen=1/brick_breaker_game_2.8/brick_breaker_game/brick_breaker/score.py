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
            The current score.
        """
        return self._score

    @property
    def max_score(self) -> int:
        """Get the maximum possible score.

        Returns:
            The maximum possible score.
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
            True if all bricks have been destroyed, False otherwise.
        """
        # In a typical brick breaker game, you win when all bricks are destroyed
        # This would require tracking destroyed bricks, which is outside this class's scope
        # For now, we'll assume win condition is met when score reaches max possible
        # In a real implementation, this would check if all bricks are destroyed
        return self._score >= total_bricks * 10  # Simplified win condition

    def is_loss(self) -> bool:
        """Check if the player has lost the game.

        Returns:
            Always returns False for this simplified implementation.
            A full implementation might check if lives are exhausted.
        """
        # In a full implementation, this could check remaining lives
        # For now, we don't have lives, so always return False
        return False

    def reset(self) -> None:
        """Reset the score to zero."""
        self._score = 0
        self._max_score = 0