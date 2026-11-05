"""
Score tracking and win/loss conditions for the brick breaker game.

This module provides the Score class which manages the player's score,
determines win/loss conditions, and handles scoring logic.
"""

import pygame
from typing import List


class Score:
    """
    Tracks the player's score and game state in the brick breaker game.
    
    The score system keeps track of points earned by destroying bricks
    and determines when the player wins (all bricks destroyed) or loses
    (ball falls below paddle).
    """

    def __init__(self, points_per_brick: int = 10) -> None:
        """
        Initialize a new Score instance.
        
        Args:
            points_per_brick: Points awarded for each brick destroyed (default: 10)
        """
        self.points = 0
        self.points_per_brick = points_per_brick
        self.bricks_destroyed = 0

    def update(self, bricks: List['Brick']) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count destroyed bricks and update score
        destroyed_count = sum(1 for brick in bricks if brick.destroyed)
        
        # Only update if new bricks have been destroyed
        if destroyed_count > self.bricks_destroyed:
            self.points += (destroyed_count - self.bricks_destroyed) * self.points_per_brick
            self.bricks_destroyed = destroyed_count

    def check_win_condition(self, bricks: List['Brick']) -> bool:
        """
        Check if all bricks have been destroyed (win condition).
        
        Args:
            bricks: List of all bricks in the game
            
        Returns:
            True if all bricks are destroyed, False otherwise
        """
        return all(brick.destroyed for brick in bricks)

    def check_loss_condition(self, ball_y: float, screen_height: int) -> bool:
        """
        Check if the ball has fallen below the paddle (loss condition).
        
        Args:
            ball_y: Current y-coordinate of the ball
            screen_height: Height of the game screen
            
        Returns:
            True if ball has fallen below the screen, False otherwise
        """
        return ball_y > screen_height

    def reset(self) -> None:
        """
        Reset the score to initial values.
        """
        self.points = 0
        self.bricks_destroyed = 0