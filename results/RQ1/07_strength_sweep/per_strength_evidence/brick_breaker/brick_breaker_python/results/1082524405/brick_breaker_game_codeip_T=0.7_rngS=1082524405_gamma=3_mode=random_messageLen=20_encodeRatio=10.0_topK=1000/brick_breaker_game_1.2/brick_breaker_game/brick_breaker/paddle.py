"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 8.0):
        """
        Initialize the Paddle with starting position and movement properties.
        
        Args:
            x (float): Initial x-coordinate of the paddle's top-left corner.
            y (float): Initial y-coordinate of the paddle's top-left corner.
            width (int): Width of the paddle in pixels.
            height (int): Height of the paddle in pixels.
            speed (float): Horizontal movement speed of the paddle.
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.speed = speed
        self.rect = pygame.Rect(x, y, width, height)

    def move(self, direction: str, screen_width: int) -> None:
        """
        Move the paddle horizontally within screen boundaries.
        
        Args:
            direction (str): Movement direction ('left' or 'right').
            screen_width (int): Width of the game screen.
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Ensure paddle stays within screen boundaries
        self.x = max(0, min(self.x, screen_width - self.width))
        self.rect.x = int(self.x)

    def get_center_x(self) -> float:
        """
        Get the x-coordinate of the paddle's center.
        
        Returns:
            float: X-coordinate of the paddle's center.
        """
        return self.x + self.width / 2