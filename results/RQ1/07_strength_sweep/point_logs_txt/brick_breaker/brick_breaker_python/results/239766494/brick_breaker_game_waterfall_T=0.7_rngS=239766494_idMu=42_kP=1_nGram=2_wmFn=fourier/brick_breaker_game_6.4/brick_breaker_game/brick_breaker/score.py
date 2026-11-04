"""Score tracking and win/loss rules for the brick breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_points: int = 0) -> None:
        """Initialize the score tracker.
        
        Args:
            initial_points: Starting points for the game
        """
        self._points = initial_points
        
    @property
    def points(self) -> int:
        """Get the current score.
        
        Returns:
            The current point value
        """
        return self._points
        
    def update(self, points: int) -> None:
        """Update the score by adding points.
        
        Args:
            points: Points to add to the current score
        """
        self._points += points
        
    def is_win(self, bricks_destroyed: int, total_bricks: int) -> bool:
        """Check if the player has won the game.
        
        Args:
            bricks_destroyed: Number of bricks that have been destroyed
            total_bricks: Total number of bricks in the level
            
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return bricks_destroyed >= total_bricks
        
    def is_loss(self, ball_y_position: float, screen_height: float) -> bool:
        """Check if the player has lost the game.
        
        Args:
            ball_y_position: Current Y position of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if the ball has fallen below the screen, False otherwise
        """
        return ball_y_position >= screen_height