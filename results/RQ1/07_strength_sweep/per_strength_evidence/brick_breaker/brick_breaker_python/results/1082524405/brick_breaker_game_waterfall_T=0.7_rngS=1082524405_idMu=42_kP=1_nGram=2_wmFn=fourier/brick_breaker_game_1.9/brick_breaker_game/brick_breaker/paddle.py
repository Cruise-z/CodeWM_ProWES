"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints within the game.
"""

import pygame
from typing import Optional


class Paddle:
    """
    Represents the paddle in the brick breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float = 350.0, y: float = 550.0, width: int = 100,
                 height: int = 10, speed: int = 8) -> None:
        """
        Initialize the paddle with default or specified properties.
        
        Args:
            x: Initial x-coordinate of the paddle's top-left corner
            y: Initial y-coordinate of the paddle's top-left corner
            width: Width of the paddle
            height: Height of the paddle
            speed: Horizontal movement speed of the paddle
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        
        # Create a rectangle for collision detection
        self.rect = pygame.Rect(x, y, width, height)

    def move_left(self) -> None:
        """
        Move the paddle to the left within game boundaries.
        
        The paddle will not move beyond the left edge of the screen.
        """
        self.x -= self.speed
        # Ensure paddle doesn't go past the left edge
        self.x = max(0, self.x)
        # Update the rectangle position
        self.rect.x = int(self.x)

    def move_right(self) -> None:
        """
        Move the paddle to the right within game boundaries.
        
        The paddle will not move beyond the right edge of the screen.
        """
        self.x += self.speed
        # Ensure paddle doesn't go past the right edge
        self.x = min(800 - self.width, self.x)
        # Update the rectangle position
        self.rect.x = int(self.x)