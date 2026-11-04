"""Score tracking and game end conditions for the Brick Breaker game."""

from typing import List


class Score:
    """Tracks the player's score and manages game end conditions."""
    
    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0

    def update(self, bricks: List['Brick']) -> None:
        """Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.is_destroyed())
        
        # Update score if new bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            # Calculate points earned since last update
            new_points = (destroyed_count - self._bricks_destroyed) * 10
            self._score += new_points
            self._bricks_destroyed = destroyed_count

    def get_score(self) -> int:
        """Get the current score.
        
        Returns:
            Current score value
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
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks

    def is_loss(self, ball_y: float, screen_height: int) -> bool:
        """Check if the game is lost (ball fell below the screen).
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if ball is below the screen, False otherwise
        """
        return ball_y >= screen_height