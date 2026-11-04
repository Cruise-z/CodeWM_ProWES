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
    player has won or lost the game.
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
            The current score value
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
            bricks: List of brick objects to check for destruction
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self._bricks_destroyed:
            # Award points for each newly destroyed brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count

    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Args:
            total_bricks: Total number of bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return self._bricks_destroyed >= total_bricks

    def is_loss(self) -> bool:
        """
        Check if the player has lost the game.
        
        A loss occurs when the ball falls below the paddle.
        This method would typically be called when the ball's position
        indicates it has gone past the paddle.
        
        Returns:
            Always returns False in this basic implementation
        """
        # In a more complete implementation, this might check
        # if the ball has fallen below the paddle
        return False