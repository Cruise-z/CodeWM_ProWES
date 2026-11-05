"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score in the brick breaker game."""

    def __init__(self, initial_value: int = 0) -> None:
        """Initialize the score with an optional initial value.
        
        Args:
            initial_value: The starting score value (default: 0).
        """
        self._value = initial_value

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

    def reset(self) -> None:
        """Reset the score to zero."""
        self._value = 0

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks that have been destroyed.
            total_bricks: Total number of bricks in the level.
            
        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, ball_y_position: float, screen_height: float) -> bool:
        """Check if the player has lost the game.
        
        Args:
            ball_y_position: Current Y position of the ball.
            screen_height: Height of the game screen.
            
        Returns:
            True if the ball has passed the bottom of the screen, False otherwise.
        """
        return ball_y_position >= screen_height