"""Score management and win/loss conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Manages the score and determines game win/loss conditions."""

    def __init__(self, initial_score: int = 0) -> None:
        """Initialize the score manager.
        
        Args:
            initial_score: The starting score value (default is 0).
        """
        self._score = initial_score
        self._max_bricks = 0
        self._destroyed_bricks = 0

    @property
    def value(self) -> int:
        """Get the current score."""
        return self._score

    def update(self, points: int) -> None:
        """Update the score by adding points.
        
        Args:
            points: The number of points to add to the score.
        """
        self._score += points

    def set_total_bricks(self, count: int) -> None:
        """Set the total number of bricks in the game.
        
        Args:
            count: The total number of bricks.
        """
        self._max_bricks = count
        self._destroyed_bricks = 0

    def increment_destroyed_bricks(self) -> None:
        """Increment the count of destroyed bricks."""
        self._destroyed_bricks += 1

    def is_win(self) -> bool:
        """Check if the player has won the game.
        
        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return self._destroyed_bricks >= self._max_bricks

    def is_loss(self) -> bool:
        """Check if the player has lost the game.
        
        Returns:
            True if the ball has gone below the paddle, False otherwise.
        """
        # This method would need access to ball position to determine loss
        # For now, it's a placeholder - in a full implementation this would
        # check if the ball has fallen past the paddle
        return False

    def reset(self) -> None:
        """Reset the score and brick counts."""
        self._score = 0
        self._max_bricks = 0
        self._destroyed_bricks = 0