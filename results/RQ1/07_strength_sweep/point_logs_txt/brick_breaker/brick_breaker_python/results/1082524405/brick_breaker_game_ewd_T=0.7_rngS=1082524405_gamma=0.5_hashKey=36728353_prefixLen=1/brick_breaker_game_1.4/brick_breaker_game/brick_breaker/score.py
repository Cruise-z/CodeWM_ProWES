"""
Score tracking for the brick breaker game.

This module defines the Score class which handles scoring logic
and win/loss conditions for the game.
"""

class Score:
    """Tracks the player's score and game state in the brick breaker game."""

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize the score tracker.

        Args:
            initial_value: Starting score value
        """
        self._value = initial_value

    @property
    def value(self) -> int:
        """
        Get the current score value.

        Returns:
            Current score value
        """
        return self._value

    def update(self, points: int) -> None:
        """
        Update the score by adding points.

        Args:
            points: Points to add to the current score
        """
        self._value += points

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.

        Args:
            total_bricks: Total number of bricks in the game

        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        # This is a simplified win condition - in a real game,
        # you might want to track destroyed bricks separately
        return self._value >= total_bricks * 10  # 10 points per brick

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.

        Returns:
            True if the ball has fallen below the paddle, False otherwise
        """
        # This would be implemented with game state tracking
        # For now, always return False as we don't have ball state here
        return False