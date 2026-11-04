"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import List
from brick_breaker.brick import Brick


class Score:
    """Tracks the player's score and determines game win/loss conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.

        Args:
            initial_score: The starting score value.
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    @property
    def value(self) -> int:
        """Get the current score.

        Returns:
            int: The current score.
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """Get the number of bricks destroyed.

        Returns:
            int: Number of bricks destroyed.
        """
        return self._bricks_destroyed

    def update(self, bricks: List[Brick]) -> None:
        """Update the score based on destroyed bricks.

        Args:
            bricks: List of all bricks in the game.
        """
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Award points for each new brick destroyed
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count

    def is_win(self, bricks: List[Brick]) -> bool:
        """Check if all bricks have been destroyed.

        Args:
            bricks: List of all bricks in the game.

        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return all(brick.destroyed for brick in bricks)

    def is_loss(self, bricks: List[Brick]) -> bool:
        """Check if the game is lost (no bricks left but not won).

        Args:
            bricks: List of all bricks in the game.

        Returns:
            bool: True if game is lost, False otherwise.
        """
        # Game is considered lost only if all bricks are destroyed and score is zero
        # This assumes that the game ends when all bricks are destroyed
        # In practice, this might be determined by other factors like lives
        return len(bricks) > 0 and not self.is_win(bricks) and all(not brick.destroyed for brick in bricks)