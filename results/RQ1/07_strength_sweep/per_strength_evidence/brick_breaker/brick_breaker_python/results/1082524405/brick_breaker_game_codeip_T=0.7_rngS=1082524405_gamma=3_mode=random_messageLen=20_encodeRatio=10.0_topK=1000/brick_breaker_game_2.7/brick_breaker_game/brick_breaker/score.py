"""Score tracking and game end conditions for the Brick Breaker game."""

from typing import List


class Score:
    """Tracks the player's score and determines game win/loss conditions."""
    
    def __init__(self, initial_score: int = 0):
        """Initialize the score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        
    def update(self, bricks: List['Brick']) -> None:
        """Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count active bricks to determine how many have been destroyed
        destroyed_count = sum(1 for brick in bricks if not brick.is_active())
        
        # Only update if new bricks have been destroyed
        if destroyed_count > self._bricks_destroyed:
            # Add points for each newly destroyed brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count
            
    def get_score(self) -> int:
        """Get the current score.
        
        Returns:
            The current score value
        """
        return self._score
        
    def is_game_won(self, bricks: List['Brick']) -> bool:
        """Check if all bricks have been destroyed (win condition).
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(not brick.is_active() for brick in bricks)
        
    def is_game_lost(self, ball_y: float, screen_height: float) -> bool:
        """Check if the ball has fallen below the screen (lose condition).
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if the ball has fallen below the screen, False otherwise
        """
        return ball_y > screen_height