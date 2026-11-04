"""
Score tracking for the brick breaker game.

This module defines the Score class which manages the player's score
and determines win/loss conditions.
"""

class Score:
    """Tracks the player's score in the brick breaker game."""

    def __init__(self) -> None:
        """Initialize a new Score instance."""
        self._value: int = 0

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            The current score.
        """
        return self._value

    def update(self, points: int) -> None:
        """
        Update the score by adding the specified points.

        Args:
            points: The number of points to add to the score.
        """
        self._value += points

    def reset(self) -> None:
        """Reset the score to zero."""
        self._value = 0

    def is_winner(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """
        Determine if the player has won the game.

        Args:
            bricks_destroyed: The number of bricks that have been destroyed.
            total_bricks: The total number of bricks in the game.

        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_game_over(self, ball_y: float, screen_height: int) -> bool:
        """
        Determine if the game is over due to the ball falling below the screen.

        Args:
            ball_y: The y-coordinate of the ball.
            screen_height: The height of the game screen.

        Returns:
            True if the ball has fallen below the screen, False otherwise.
        """
        return ball_y > screen_height