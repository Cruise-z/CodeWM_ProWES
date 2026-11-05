"""Score tracking and win/loss conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.
        
        Args:
            initial_score: The starting score value.
        """
        self._current_score = initial_score
        self._max_score = 0

    @property
    def current_score(self) -> int:
        """Get the current score.
        
        Returns:
            The current score value.
        """
        return self._current_score

    @property
    def max_score(self) -> int:
        """Get the maximum possible score.
        
        Returns:
            The maximum possible score value.
        """
        return self._max_score

    def update(self, points: int) -> None:
        """Update the score by adding points.
        
        Args:
            points: The number of points to add to the score.
        """
        self._current_score += points
        if self._current_score > self._max_score:
            self._max_score = self._current_score

    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks that have been destroyed.
            total_bricks: Total number of bricks in the game.
            
        Returns:
            True if all bricks have been destroyed, False otherwise.
        """
        return bricks_destroyed >= total_bricks

    def is_loss(self, bricks_destroyed: int, total_bricks: int, 
                lives: int, balls_lost: int) -> bool:
        """Check if the player has lost the game.
        
        Args:
            bricks_destroyed: Number of bricks that have been destroyed.
            total_bricks: Total number of bricks in the game.
            lives: Number of remaining lives.
            balls_lost: Number of balls that have been lost.
            
        Returns:
            True if the player has no lives left or all balls are lost, False otherwise.
        """
        return lives <= 0 or balls_lost >= 3  # Assuming 3 lives as a common rule

    def reset(self) -> None:
        """Reset the score to zero."""
        self._current_score = 0
        self._max_score = 0