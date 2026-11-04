"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic
and determines win/loss conditions based on brick destruction.
"""

from typing import List


class Score:
    """
    Represents the score tracking system in the Brick Breaker game.
    
    The score keeps track of points earned by destroying bricks
    and determines when the game is won or lost.
    """

    def __init__(self, initial_points: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_points (int): Starting score value (default: 0).
        """
        self._points = initial_points
        self._bricks_destroyed = 0
        
    @property
    def points(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._points
        
    @property
    def bricks_destroyed(self) -> int:
        """
        Get the number of bricks destroyed.
        
        Returns:
            int: Number of bricks destroyed.
        """
        return self._bricks_destroyed
        
    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game.
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Update score only if new bricks were destroyed
        if destroyed_count > self._bricks_destroyed:
            # Award points for each destroyed brick (10 points per brick)
            self._points += (destroyed_count - self._bricks_destroyed) * 10
            self._bricks_destroyed = destroyed_count
            
    def is_win(self, total_bricks: int) -> bool:
        """
        Check if the player has won the game.
        
        A win occurs when all bricks have been destroyed.
        
        Args:
            total_bricks (int): Total number of bricks in the game.
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return self._bricks_destroyed >= total_bricks
        
    def is_loss(self, ball_y: float, screen_height: int) -> bool:
        """
        Check if the player has lost the game.
        
        A loss occurs when the ball falls below the screen.
        
        Args:
            ball_y (float): Current y-coordinate of the ball.
            screen_height (int): Height of the game screen.
            
        Returns:
            bool: True if the ball has fallen below the screen, False otherwise.
        """
        return ball_y > screen_height