"""Score tracking and win/loss conditions for the Brick Breaker game."""

from typing import Optional


class Score:
    """Tracks the player's score and determines game end conditions."""

    def __init__(self, initial_score: int = 0) -> None:
        """Initialize the score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._max_bricks = 0
        self._bricks_destroyed = 0

    def update(self, bricks_destroyed: int = 1) -> None:
        """Update the score based on destroyed bricks.
        
        Args:
            bricks_destroyed: Number of bricks destroyed in the last event (default: 1)
        """
        self._score += bricks_destroyed * 10
        self._bricks_destroyed += bricks_destroyed

    def get_score(self) -> int:
        """Retrieve the current score.
        
        Returns:
            int: Current score
        """
        return self._score

    def set_max_bricks(self, count: int) -> None:
        """Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._max_bricks = count

    def is_win(self) -> bool:
        """Check if all bricks have been destroyed.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks

    def is_loss(self, ball_y: float, screen_height: float) -> bool:
        """Check if the ball has fallen below the screen.
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            bool: True if the ball has fallen off-screen, False otherwise
        """
        return ball_y > screen_height