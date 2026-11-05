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
            speed: Speed of the paddle movement (default: 8)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        
        # Create rectangle representation for collision detection and drawing
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally based on the given direction.
        
        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for none)
        """
        self.x += direction * self.speed
        
        # Update the rectangle position
        self.rect.x = self.x - self.width // 2
        self.rect.y = self.y - self.height // 2

    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the horizontal boundaries of the screen.
        
        Args:
            screen_width: The width of the game screen
        """
        # Ensure paddle doesn't go past the left edge
        if self.rect.left < 0:
            self.rect.left = 0
            self.x = self.rect.centerx
            
        # Ensure paddle doesn't go past the right edge
        if self.rect.right > screen_width:
            self.rect.right = screen_width
            self.x = self.rect.centerx