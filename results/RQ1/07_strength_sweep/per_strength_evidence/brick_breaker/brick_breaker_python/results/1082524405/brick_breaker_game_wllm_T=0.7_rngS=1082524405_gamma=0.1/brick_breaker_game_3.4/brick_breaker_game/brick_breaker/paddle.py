"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and moves horizontally
    to bounce the ball back toward the bricks.
    """

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 8.0) -> None:
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle's center
            y: Initial y-coordinate of the paddle's center
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.width = width
        self.height = height
        self.speed = speed
        
        # Create a rectangle representing the paddle's position and size
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: -1 to move left, 1 to move right, 0 to stay still
        """
        self.rect.x += direction * self.speed

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current center position of the paddle.
        
        Returns:
            A tuple containing (x, y) coordinates of the paddle's center
        """
        return (self.rect.centerx, self.rect.centery)

    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the screen boundaries.
        
        Args:
            screen_width: The width of the game screen
        """
        if self.rect.left < 0:
            self.rect.left = 0
        elif self.rect.right > screen_width:
            self.rect.right = screen_width