"""
Score tracking and win/loss conditions for the brick breaker game.

This module defines the Score class which handles scoring logic,
checking win/loss conditions, and managing the score state.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Represents the score tracking system in the brick breaker game.
    
    This class manages the player's score, checks for win/loss conditions,
    and determines when the game should end based on brick destruction.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracking system.
        
        Args:
            initial_score: Starting score value (default: 0)
        """
        self._score = initial_score

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            int: The current score
        """
        return self._score

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        self._score = destroyed_count * 10

    def check_win_condition(self, bricks: List[Brick]) -> bool:
        """
        Check if all bricks have been destroyed (win condition).
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def check_loss_condition(self, ball_y: float, screen_height: int) -> bool:
        """
        Check if the ball has passed the bottom of the screen (loss condition).
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            bool: True if ball has passed the bottom, False otherwise
        """
        return ball_y > screen_height