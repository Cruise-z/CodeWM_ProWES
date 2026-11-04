"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary checking within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents a paddle in the brick breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, 
                 speed: float = 8.0, color: Tuple[int, int, int] = (255, 255, 255)):
        """
        Initialize a new paddle.
        
        Args:
            x: Initial x coordinate of the paddle's center
            y: Initial y coordinate of the paddle's center
            width: Width of the paddle
            height: Height of the paddle
            speed: Horizontal movement speed (pixels per frame)
            color: RGB color tuple for the paddle
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        self.color = color
        
        # Create a rectangle representation for collision detection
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

    def draw(self, screen: pygame.Surface) -> None:
        """
        Draw the paddle on the given screen.
        
        Args:
            screen: Pygame surface to draw the paddle on
        """
        pygame.draw.rect(screen, self.color, self.rect)