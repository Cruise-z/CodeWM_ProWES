"""Score tracking and win/loss conditions for the Brick Breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.

        Args:
            initial_score: Starting score value.
        """
        self._current_score = initial_score
        self._max_score = 0

    @property
    def current_score(self) -> int:
        """Get the current score."""
        return self._current_score

    @property
    def max_score(self) -> int:
        """Get the maximum possible score."""
        return self._max_score

    def update(self, points: int) -> None:
        """Update the score by adding points.

        Args:
            points: Points to add to the current score.
        """
        self._current_score += points
        self._max_score = max(self._max_score, self._current_score)

    def is_win(self, total_bricks: int, destroyed_bricks: int) -> bool:
        """Check if the player has won the game.

        Args:
            total_bricks: Total number of bricks in the game.
            destroyed_bricks: Number of bricks that have been destroyed.

        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return destroyed_bricks >= total_bricks

    def is_loss(self) -> bool:
        """Check if the player has lost the game.

        Returns:
            Always returns False for this implementation.
            A more complex implementation might check if the ball is lost,
            but that's handled elsewhere in the game logic.
        """
        # For now, loss condition is not determined here
        # This could be extended to check if the ball is lost
        return False

    def get_game_result(self, total_bricks: int, destroyed_bricks: int) -> Optional[str]:
        """Determine the final game result.

        Args:
            total_bricks: Total number of bricks in the game.
            destroyed_bricks: Number of bricks that have been destroyed.

        Returns:
            "win" if all bricks are destroyed, "lose" if player loses,
            or None if game is still ongoing.
        """
        if self.is_win(total_bricks, destroyed_bricks):
            return "win"
        elif self.is_loss():
            return "lose"
        return None