"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    to bounce the ball back toward the bricks.
    """

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize a new paddle.
        
        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle
            height: Height of the paddle
        """
        self.rect = pygame.Rect(x, y, width, height)
        self._speed = 6.0

    def move(self, delta_x: float) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            delta_x: Horizontal displacement (positive = right, negative = left)
        """
        self.rect.x += delta_x
        
        # Keep paddle within screen bounds
        # Assuming screen width is 800 (common default)
        if self.rect.left < 0:
            self.rect.left = 0
        elif self.rect.right > 800:
            self.rect.right = 800

    def get_center_x(self) -> float:
        """
        Get the x-coordinate of the paddle's center.
        
        Returns:
            The x-coordinate of the paddle's center
        """
        return self.rect.centerx

    def get_width(self) -> float:
        """
        Get the width of the paddle.
        
        Returns:
            The width of the paddle
        """
        return self.rect.width

    def get_height(self) -> float:
        """
        Get the height of the paddle.
        
        Returns:
            The height of the paddle
        """
        return self.rect.height