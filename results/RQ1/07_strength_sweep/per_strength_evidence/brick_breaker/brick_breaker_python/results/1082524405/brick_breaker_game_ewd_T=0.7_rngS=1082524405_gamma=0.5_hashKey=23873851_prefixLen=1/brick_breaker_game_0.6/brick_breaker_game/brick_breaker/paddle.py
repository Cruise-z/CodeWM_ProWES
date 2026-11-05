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

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 8.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle's center
            y: Initial y-coordinate of the paddle's center
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: -1 for left, 1 for right, 0 for no movement
        """
        self.x += self.speed * direction
        self.rect.x = int(self.x - self.width // 2)

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the paddle.
        
        Returns:
            A tuple containing (x, y) coordinates of the paddle's center
        """
        return (self.x, self.y)

    def set_position(self, x: float, y: float) -> None:
        """
        Set the position of the paddle.
        
        Args:
            x: New x-coordinate for the paddle's center
            y: New y-coordinate for the paddle's center
        """
        self.x = x
        self.y = y
        self.rect.x = int(x - self.width // 2)
        self.rect.y = int(y - self.height // 2)

    def get_bounds(self) -> Tuple[int, int]:
        """
        Get the horizontal bounds of the paddle.
        
        Returns:
            A tuple containing (left_bound, right_bound) of the paddle
        """
        left_bound = self.rect.left
        right_bound = self.rect.right
        return (left_bound, right_bound)