"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the brick breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
        """
        Initialize a new paddle.
        
        Args:
            x: Initial x coordinate of the paddle's center
            y: Initial y coordinate of the paddle's center
            width: Width of the paddle (default: 100)
            height: Height of the paddle (default: 15)
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.speed = speed
        
        # Create a rectangle representing the paddle for collision detection
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: -1 for left, 1 for right, 0 for no movement
        """
        self.x += self.speed * direction
        
        # Update the rectangle position
        self.rect.x = int(self.x - self.width // 2)

    def set_position(self, x: float) -> None:
        """
        Set the paddle's x-coordinate directly.
        
        Args:
            x: New x coordinate for the paddle
        """
        self.x = x
        self.rect.x = int(x - self.width // 2)