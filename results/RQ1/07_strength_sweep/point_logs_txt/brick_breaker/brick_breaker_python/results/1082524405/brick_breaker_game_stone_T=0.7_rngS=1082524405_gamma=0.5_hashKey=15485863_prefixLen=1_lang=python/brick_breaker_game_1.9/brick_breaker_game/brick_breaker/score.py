"""
Score tracking and win/loss conditions for the brick breaker game.

This module manages the scoring system and determines game end conditions
based on brick destruction and ball loss.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the score and game end conditions for the brick breaker game.
    
    Tracks points earned from destroying bricks and determines when the
    player wins or loses the game.
    """
    
    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracker.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        
    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current score value
        """
        return self._score
        
    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed
        """
        return self._bricks_destroyed
        
    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Award points for newly destroyed bricks
            new_destroyed = destroyed_count - self._bricks_destroyed
            self._score += new_destroyed * 10
            self._bricks_destroyed = destroyed_count
            
    def check_win(self, bricks: List[Brick]) -> bool:
        """
        Check if all bricks have been destroyed (win condition).
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)
        
    def check_loss(self, ball_y_position: float, screen_height: float) -> bool:
        """
        Check if the ball has fallen below the screen (loss condition).
        
        Args:
            ball_y_position: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            bool: True if ball is below screen, False otherwise
        """
        return ball_y_position > screen_height