"""Score tracking and game outcome logic for the brick breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game outcomes."""

    def __init__(self) -> None:
        """Initialize the score tracker with zero points."""
        self._value: int = 0

    @property
    def value(self) -> int:
        """Get the current score value.
        
        Returns:
            The current score.
        """
        return self._value

    def update(self, points: int) -> None:
        """Update the score by adding points.
        
        Args:
            points: Points to add to the current score.
        """
        self._value += points

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks destroyed so far.
            total_bricks: Total number of bricks in the level.
            
        Returns:
            True if all bricks are destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, ball_y: float, screen_height: float) -> bool:
        """Check if the player has lost the game.
        
        Args:
            ball_y: Current y-coordinate of the ball.
            screen_height: Height of the game screen.
            
        Returns:
            True if the ball has fallen below the screen, False otherwise.
        """
        return ball_y > screen_height