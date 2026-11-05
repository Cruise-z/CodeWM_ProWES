"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game win/loss conditions."""

    def __init__(self, initial_score: int = 0) -> None:
        """Initialize the score tracker.
        
        Args:
            initial_score: The starting score for the game (default is 0).
        """
        self._current_score = initial_score
        self._max_bricks = 0
        self._destroyed_bricks = 0

    @property
    def current_score(self) -> int:
        """Get the current score."""
        return self._current_score

    @property
    def destroyed_bricks(self) -> int:
        """Get the count of destroyed bricks."""
        return self._destroyed_bricks

    def update(self, points: int) -> None:
        """Update the score by adding points.
        
        Args:
            points: The number of points to add to the score.
        """
        self._current_score += points

    def increment_destroyed_bricks(self) -> None:
        """Increment the count of destroyed bricks."""
        self._destroyed_bricks += 1

    def set_total_bricks(self, total: int) -> None:
        """Set the total number of bricks in the level.
        
        Args:
            total: The total number of bricks in the level.
        """
        self._max_bricks = total

    def is_win(self) -> bool:
        """Check if the player has won the game.
        
        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return self._destroyed_bricks >= self._max_bricks

    def is_loss(self) -> bool:
        """Check if the player has lost the game.
        
        Returns:
            True if the ball has gone below the paddle (game over condition),
            False otherwise. This implementation assumes the game over condition
            is handled elsewhere in the game loop.
        """
        # For now, we only check for win condition. Loss is typically detected
        # when the ball goes past the paddle, which is handled in the game loop.
        return False