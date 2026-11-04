"""Score tracking and win/loss rules for the brick breaker game."""

from typing import List


class Score:
    """Tracks the player's score and manages win/loss conditions."""

    def __init__(self, initial_value: int = 0):
        """Initialize the score tracker.
        
        Args:
            initial_value: The starting score value.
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

    def is_winner(self, bricks: List[object]) -> bool:
        """Check if all bricks have been destroyed.
        
        Args:
            bricks: List of brick objects to check.
            
        Returns:
            True if all bricks are destroyed, False otherwise.
        """
        return all(brick.is_destroyed() for brick in bricks)

    def is_loser(self, ball: object, screen_height: int) -> bool:
        """Check if the player has lost (ball fell below the screen).
        
        Args:
            ball: The ball object with a rect attribute.
            screen_height: Height of the game screen.
            
        Returns:
            True if the ball has fallen below the screen, False otherwise.
        """
        return ball.get_rect().bottom >= screen_height