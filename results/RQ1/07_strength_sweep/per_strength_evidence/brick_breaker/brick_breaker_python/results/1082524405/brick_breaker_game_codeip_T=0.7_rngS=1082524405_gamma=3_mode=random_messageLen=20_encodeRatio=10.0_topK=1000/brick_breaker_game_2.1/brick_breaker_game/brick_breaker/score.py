"""Score tracking and win/loss conditions for the Brick Breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game win/loss conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.
        
        Args:
            initial_score: The starting score (default: 0).
        """
        self._score = initial_score
        self._max_score = 0

    def update(self, points: int) -> None:
        """Update the score by adding points.
        
        Args:
            points: The number of points to add to the score.
        """
        self._score += points
        if self._score > self._max_score:
            self._max_score = self._score

    def get_score(self) -> int:
        """Get the current score.
        
        Returns:
            The current score.
        """
        return self._score

    def get_max_score(self) -> int:
        """Get the highest score achieved.
        
        Returns:
            The maximum score achieved so far.
        """
        return self._max_score

    def is_win(self, destroyed_bricks: int, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Args:
            destroyed_bricks: Number of bricks that have been destroyed.
            total_bricks: Total number of bricks in the level.
            
        Returns:
            True if all bricks are destroyed, False otherwise.
        """
        return destroyed_bricks >= total_bricks

    def is_loss(self, ball_lost: bool) -> bool:
        """Check if the player has lost the game.
        
        A loss occurs when the ball falls below the paddle.
        
        Args:
            ball_lost: True if the ball has been lost, False otherwise.
            
        Returns:
            True if the ball has been lost, False otherwise.
        """
        return ball_lost