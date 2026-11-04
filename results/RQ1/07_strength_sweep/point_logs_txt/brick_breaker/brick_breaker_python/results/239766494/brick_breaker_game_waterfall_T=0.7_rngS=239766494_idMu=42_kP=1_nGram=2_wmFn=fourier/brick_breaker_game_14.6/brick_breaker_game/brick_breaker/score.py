"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_points: int = 0):
        """Initialize the score tracker.
        
        Args:
            initial_points: The starting score value.
        """
        self._points = initial_points

    @property
    def points(self) -> int:
        """Get the current score.
        
        Returns:
            The current score value.
        """
        return self._points

    def update(self, points: int) -> None:
        """Update the score by adding points.
        
        Args:
            points: Points to add to the current score.
        """
        self._points += points

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks that have been destroyed.
            total_bricks: Total number of bricks in the level.
            
        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, balls_left: int) -> bool:
        """Check if the player has lost the game.
        
        Args:
            balls_left: Number of balls remaining.
            
        Returns:
            True if no balls are left, False otherwise.
        """
        return balls_left <= 0