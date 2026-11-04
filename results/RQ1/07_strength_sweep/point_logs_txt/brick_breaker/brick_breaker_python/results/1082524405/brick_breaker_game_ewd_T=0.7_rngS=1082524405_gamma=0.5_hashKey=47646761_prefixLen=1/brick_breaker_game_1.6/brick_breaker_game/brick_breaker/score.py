"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
win/loss conditions, and score updates during gameplay.
"""

from typing import List


class Score:
    """
    Represents the score tracking system in the Brick Breaker game.
    
    This class manages the player's score, tracks game progress,
    and determines win/lose conditions.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracking system.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score
        self._bricks_destroyed = 0
        self._max_bricks = 0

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

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks and game state.
        
        Args:
            bricks: List of brick objects to check for destruction
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update bricks destroyed count if changed
        if destroyed_count > self._bricks_destroyed:
            # Award points for each destroyed brick
            points_earned = (destroyed_count - self._bricks_destroyed) * 10
            self._score += points_earned
            self._bricks_destroyed = destroyed_count
            
            # Update max bricks if needed
            if self._bricks_destroyed > self._max_bricks:
                self._max_bricks = self._bricks_destroyed

    def is_win(self, bricks: List['Brick']) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Args:
            bricks: List of brick objects to check
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return len(bricks) > 0 and all(brick.destroyed for brick in bricks)

    def is_loss(self, ball: 'Ball', screen_height: int) -> bool:
        """
        Check if the player has lost the game.
        
        A loss occurs when the ball falls below the screen.
        
        Args:
            ball: The ball object to check
            screen_height: Height of the game screen
            
        Returns:
            True if ball has fallen below screen, False otherwise
        """
        return ball.rect.bottom >= screen_height

    def reset(self) -> None:
        """
        Reset the score to initial values.
        """
        self._score = 0
        self._bricks_destroyed = 0
        self._max_bricks = 0