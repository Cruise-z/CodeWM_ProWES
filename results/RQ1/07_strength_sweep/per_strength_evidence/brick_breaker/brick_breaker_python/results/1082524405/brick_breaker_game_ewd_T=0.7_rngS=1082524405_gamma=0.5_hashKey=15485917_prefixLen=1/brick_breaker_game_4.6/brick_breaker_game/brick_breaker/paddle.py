"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking within the game world.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the brick breaker game.
    
    The paddle is controlled by the player and moves horizontally
    to bounce the ball back toward the bricks.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: int = 8) -> None:
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle's center
            y: Initial y-coordinate of the paddle's center
            width: Width of the paddle (default: 100)
            height: Height of the paddle (default: 15)
            speed: Movement speed of the paddle (default: 8)
        """
        self.width = width
        self.height = height
        self.speed = speed
        
        # Initialize position
        self.x = float(x)
        self.y = float(y)
        
        # Create rectangle representation for collision detection
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally based on the given direction.
        
        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for none)
        """
        self.x += direction * self.speed
        
        # Update the rectangle representation
        self.rect.x = int(self.x - self.width // 2)
        self.rect.y = int(self.y - self.height // 2)

    def set_position(self, x: float, y: float) -> None:
        """
        Set the paddle's position directly.
        
        Args:
            x: New x-coordinate of the paddle's center
            y: New y-coordinate of the paddle's center
        """
        self.x = float(x)
        self.y = float(y)
        
        # Update the rectangle representation
        self.rect.x = int(self.x - self.width // 2)
        self.rect.y = int(self.y - self.height // 2)
        
    def get_bounds(self) -> Tuple[int, int, int, int]:
        """
        Get the paddle's bounding box coordinates.
        
        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        return (
            self.rect.left,
            self.rect.top,
            self.rect.right,
            self.rect.bottom
        )