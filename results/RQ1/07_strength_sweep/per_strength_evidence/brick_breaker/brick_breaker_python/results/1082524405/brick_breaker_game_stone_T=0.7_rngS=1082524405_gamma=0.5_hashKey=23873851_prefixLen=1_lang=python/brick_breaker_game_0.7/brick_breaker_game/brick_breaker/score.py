"""
Score tracking and win/loss conditions for the Brick Breaker game.

This module manages the player's score and determines game end conditions
based on brick destruction and ball loss.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class handles score updates, win/loss conditions, and game state management.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            Current score as an integer
        """
        return self._score

    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            Number of destroyed bricks as an integer
        """
        return self._bricks_destroyed

    @property
    def max_bricks(self) -> int:
        """
        Get the total number of bricks in the game.
        
        Returns:
            Total number of bricks as an integer
        """
        return self._max_bricks

    def set_total_bricks(self, count: int) -> None:
        """
        Set the total number of bricks in the game.
        
        Args:
            count: Total number of bricks
        """
        self._max_bricks = count

    def update(self, bricks: List) -> None:
        """
        Update the score based on destroyed bricks and check win condition.
        
        Args:
            bricks: List of brick objects to check for destruction
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score if new bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            # Simple scoring: 10 points per brick
            self._score += (destroyed_count - self._bricks_destroyed) * 10
            self._bricks_destroyed = destroyed_count

    def is_win(self) -> bool:
        """
        Check if the player has won the game.
        
        Returns:
            True if all bricks have been destroyed, False otherwise
        """
        return self._bricks_destroyed >= self._max_bricks

    def is_loss(self, ball_y: float, screen_height: float) -> bool:
        """
        Check if the player has lost the game.
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if the ball has fallen below the screen, False otherwise
        """
        return ball_y > screen_height