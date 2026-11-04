"""Paddle entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    to bounce the ball back towards the bricks.
    """

    def __init__(self, x: float, y: float, width: float = 80.0, 
                 height: float = 10.0, color: Tuple[int, int, int] = (255, 255, 255)) -> None:
        """Initialize the paddle with position, size, and color.
        
        Args:
            x: Initial x-coordinate of the paddle's center
            y: Initial y-coordinate of the paddle's center
            width: Width of the paddle (default: 80.0)
            height: Height of the paddle (default: 10.0)
            color: RGB color tuple for the paddle (default: white)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = color
        
        # Bounding rectangle for collision detection
        self.rect = pygame.Rect(x - width / 2, y - height / 2, width, height)

    def move(self, dx: float) -> None:
        """Move the paddle horizontally.
        
        Args:
            dx: Horizontal displacement (positive = right, negative = left)
        """
        self.x += dx
        
        # Update the bounding rectangle
        self.rect.x = int(self.x - self.width / 2)
        self.rect.y = int(self.y - self.height / 2)

    def get_rect(self) -> pygame.Rect:
        """Get the paddle's bounding rectangle.
        
        Returns:
            A pygame.Rect representing the paddle's boundaries
        """
        return self.rect

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the paddle.
        
        Returns:
            A tuple containing (x, y) coordinates of the paddle's center
        """
        return (self.x, self.y)

    def set_position(self, x: float, y: float) -> None:
        """Set the paddle's position.
        
        Args:
            x: New x-coordinate of the paddle's center
            y: New y-coordinate of the paddle's center
        """
        self.x = x
        self.y = y
        self.rect.x = int(self.x - self.width / 2)
        self.rect.y = int(self.y - self.height / 2)