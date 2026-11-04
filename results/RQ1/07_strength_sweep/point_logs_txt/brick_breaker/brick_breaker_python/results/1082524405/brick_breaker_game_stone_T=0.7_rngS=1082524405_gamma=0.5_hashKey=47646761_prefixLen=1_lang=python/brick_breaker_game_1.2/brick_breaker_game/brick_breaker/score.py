"""
Score tracking and game end conditions for the Brick Breaker game.

This module defines the Score class which handles scoring logic,
win/loss conditions, and game state management.
"""

from typing import List
from .brick import Brick


class Score:
    """
    Represents the score tracking system in the Brick Breaker game.
    
    This class manages the player's score, tracks destroyed bricks,
    and determines game win/lose conditions.
    """

    def __init__(self, initial_score: int = 0):
        """
        Initialize the score tracking system.
        
        Args:
            initial_score (int): Starting score value (default: 0).
        """
        self.points = initial_score
        self.bricks_destroyed = 0

    def update(self, bricks: List[Brick]) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks (List[Brick]): List of all bricks in the game.
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        if destroyed_count > self.bricks_destroyed:
            # Award points for each new destroyed brick
            new_destroyed = destroyed_count - self.bricks_destroyed
            self.points += new_destroyed * 10
            self.bricks_destroyed = destroyed_count

    def check_win_condition(self, bricks: List[Brick]) -> bool:
        """
        Check if all bricks have been destroyed (win condition).
        
        Args:
            bricks (List[Brick]): List of all bricks in the game.
            
        Returns:
            bool: True if all bricks are destroyed, False otherwise.
        """
        return all(brick.destroyed for brick in bricks)

    def check_loss_condition(self, ball_y: float, screen_height: int) -> bool:
        """
        Check if the ball has fallen below the screen (loss condition).
        
        Args:
            ball_y (float): Current y-coordinate of the ball.
            screen_height (int): Height of the game screen.
            
        Returns:
            bool: True if ball has fallen below screen, False otherwise.
        """
        return ball_y > screen_height