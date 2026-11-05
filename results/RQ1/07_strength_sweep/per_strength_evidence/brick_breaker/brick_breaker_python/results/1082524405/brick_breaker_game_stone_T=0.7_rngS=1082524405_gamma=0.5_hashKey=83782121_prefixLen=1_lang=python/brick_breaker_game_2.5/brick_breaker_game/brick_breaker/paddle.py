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
    
    The paddle is controlled by the player and can be moved horizontally
    to bounce the ball back to the bricks.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle center
            y: Initial y-coordinate of the paddle center
            width: Width of the paddle (default: 100)
            height: Height of the paddle (default: 15)
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.speed = speed
        
        # Create rectangle representation for collision detection
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)

    def move(self, direction: str) -> None:
        """
        Move the paddle left or right.
        
        Args:
            direction: The direction to move ('left' or 'right')
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
        else:
            raise ValueError("Direction must be 'left' or 'right'")
        
        # Update the rectangle position
        self.rect.x = int(self.x - self.width // 2)
        self.rect.y = int(self.y - self.height // 2)

    def set_position(self, x: float, y: float) -> None:
        """
        Set the paddle's position directly.
        
        Args:
            x: New x-coordinate of the paddle center
            y: New y-coordinate of the paddle center
        """
        self.x = x
        self.y = y
        
        # Update the rectangle position
        self.rect.x = int(self.x - self.width // 2)
        self.rect.y = int(self.y - self.height // 2)