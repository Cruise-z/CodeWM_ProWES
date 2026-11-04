"""Score management and win/loss conditions for the brick breaker game."""

from typing import Optional


class Score:
    """Manages the score and win/loss conditions in the brick breaker game."""
    
    def __init__(self, initial_score: int = 0):
        """Initialize the score manager.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._max_bricks = 0
        self._destroyed_bricks = 0
        
    def update(self, points: int = 10) -> None:
        """Update the score by adding points.
        
        Args:
            points: Points to add to the score (default: 10)
        """
        self._score += points
        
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
        self._destroyed_bricks = 0
        
    def increment_destroyed_bricks(self) -> None:
        """Increment the count of destroyed bricks."""
        self._destroyed_bricks += 1
        
    def is_win(self) -> bool:
        """Check if all bricks have been destroyed (win condition).
        
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._max_bricks > 0 and self._destroyed_bricks >= self._max_bricks
        
    def is_loss(self, ball_y: float, screen_height: float) -> bool:
        """Check if the ball has fallen below the screen (loss condition).
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if ball has fallen below screen, False otherwise
        """
        return ball_y > screen_height
        
    def reset(self) -> None:
        """Reset the score and brick counts."""
        self._score = 0
        self._max_bricks = 0
        self._destroyed_bricks = 0