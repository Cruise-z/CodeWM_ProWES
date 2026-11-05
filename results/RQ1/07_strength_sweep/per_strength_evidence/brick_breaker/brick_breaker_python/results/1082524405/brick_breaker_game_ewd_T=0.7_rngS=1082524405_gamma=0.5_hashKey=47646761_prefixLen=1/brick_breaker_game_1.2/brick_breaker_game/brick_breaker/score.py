"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
win/loss conditions, and score updates during gameplay.
"""

from typing import List


class Score:
    """
    Tracks the player's score and game state in the Brick Breaker game.
    
    This class manages the current score, determines win/loss conditions,
    and provides methods to update the score based on game events.
    """

    def __init__(self, initial_score: int = 0) -> None:
        """
        Initialize the score tracker with an optional initial score.
        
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
        Get the number of bricks destroyed so far.
        
        Returns:
            Number of destroyed bricks as an integer
        """
        return self._bricks_destroyed

    def update(self, bricks: List[object]) -> None:
        """
        Update the score based on the current state of bricks.
        
        This method calculates the score based on destroyed bricks
        and checks for win/loss conditions.
        
        Args:
            bricks: List of brick objects to evaluate
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if hasattr(brick, 'destroyed') and brick.destroyed)
        
        # Update score based on destroyed bricks (10 points per brick)
        self._score = destroyed_count * 10
        
        # Update bricks destroyed counter
        self._bricks_destroyed = destroyed_count
        
        # Update max bricks count if needed
        if destroyed_count > self._max_bricks:
            self._max_bricks = destroyed_count

    def is_win(self, bricks: List[object]) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Args:
            bricks: List of brick objects to check
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        if not bricks:
            return False
            
        # Check if all bricks are destroyed
        return all(hasattr(brick, 'destroyed') and brick.destroyed for brick in bricks)

    def is_loss(self, ball: object, screen_height: int) -> bool:
        """
        Check if the player has lost the game.
        
        A loss occurs when the ball falls below the screen.
        
        Args:
            ball: The ball object to check
            screen_height: Height of the game screen
            
        Returns:
            True if the ball has fallen below the screen, False otherwise
        """
        if not hasattr(ball, 'rect'):
            return False
            
        # Check if ball has fallen below the screen
        return ball.rect.bottom >= screen_height