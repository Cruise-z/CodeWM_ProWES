"""Score tracking and win/loss conditions for the Brick Breaker game."""

from typing import List


class Score:
    """Tracks the player's score and determines win/loss conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0

    def update(self, points: int = 10) -> None:
        """Increase the score by the specified amount.
        
        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points
        self._bricks_destroyed += 1

    def get_score(self) -> int:
        """Get the current score.
        
        Returns:
            Current score value
        """
        return self._score

    def get_bricks_destroyed(self) -> int:
        """Get the number of bricks destroyed.
        
        Returns:
            Number of bricks destroyed
        """
        return self._bricks_destroyed

    def is_win(self, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def is_loss(self, ball_y: float, screen_height: int) -> bool:
        """Check if the player has lost the game.
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if the ball has gone below the screen, False otherwise
        """
        return ball_y >= screen_height