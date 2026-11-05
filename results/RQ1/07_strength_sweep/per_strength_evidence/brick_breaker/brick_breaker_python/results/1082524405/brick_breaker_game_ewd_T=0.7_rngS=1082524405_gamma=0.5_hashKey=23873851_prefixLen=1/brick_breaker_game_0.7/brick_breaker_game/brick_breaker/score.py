"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module contains the Score class which manages the player's score
and determines game end conditions.
"""

from typing import List


class Score:
    """
    Manages the score and game end conditions for the Brick Breaker game.
    
    Tracks points earned by destroying bricks and determines when the
    player wins or loses the game.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize a new Score instance.
        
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
            Current score value
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            Number of bricks destroyed
        """
        return self._bricks_destroyed

    def update(self, bricks: List) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of brick objects that may have been destroyed
        """
        # Count how many bricks were destroyed since last update
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score (10 points per brick)
        self._score += destroyed_count * 10
        self._bricks_destroyed += destroyed_count

    def has_won(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def has_lost(self, ball_y: float, screen_height: float) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if the ball has fallen below the screen, False otherwise
        """
        return ball_y > screen_height