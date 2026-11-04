"""
Score tracking and game end conditions for the Brick Breaker game.

This module provides the Score class which manages the player's score
and determines win/loss conditions based on brick destruction.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Manages the player's score and game end conditions.
    
    The Score class tracks points earned by destroying bricks and
    determines when the player has won or lost the game.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize a new Score instance.
        
        Args:
            initial_score (int): The starting score. Defaults to 0.
        """
        self._score = initial_score

    @property
    def value(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: The current score.
        """
        return self._score

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game.
        """
        # Calculate points from destroyed bricks
        destroyed_bricks = [brick for brick in bricks if brick.destroyed]
        points_earned = sum(brick.points for brick in destroyed_bricks)
        
        # Add points to the score
        self._score += points_earned

    def is_win(self, bricks: List[Brick]) -> bool:
        """
        Check if the player has won the game.
        
        A player wins when all bricks have been destroyed.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game.
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return all(brick.destroyed for brick in bricks)

    def is_loss(self, ball_y: float, screen_height: float) -> bool:
        """
        Check if the player has lost the game.
        
        A player loses when the ball falls below the screen.
        
        Args:
            ball_y (float): The current y-coordinate of the ball.
            screen_height (float): The height of the game screen.
            
        Returns:
            bool: True if the ball has fallen below the screen, False otherwise.
        """
        return ball_y > screen_height