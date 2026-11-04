"""Paddle entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    to bounce the ball back at the bricks.
    """

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10,
                 speed: float = 8.0, color: Tuple[int, int, int] = (255, 255, 255)):
        """Initialize the paddle with position, size, and movement properties.
        
        Args:
            x: Initial x-coordinate of the paddle's top-left corner
            y: Initial y-coordinate of the paddle's top-left corner
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
            speed: Movement speed of the paddle (default: 8.0)
            color: RGB color tuple for the paddle (default: white)
        """
        self.width = width
        self.height = height
        self.color = color
        self.speed = speed
        
        # Position
        self.x = x
        self.y = y
        
        # Create a rect for collision detection
        self.rect = pygame.Rect(x, y, width, height)

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.
        
        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += direction * self.speed
        
        # Update the rectangle position
        self.rect.x = int(self.x)

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the paddle.
        
        Returns:
            A tuple containing (x, y) coordinates of the paddle's top-left corner
        """
        return (self.x, self.y)

    def set_position(self, x: float, y: float) -> None:
        """Set the position of the paddle.
        
        Args:
            x: New x-coordinate of the paddle's top-left corner
            y: New y-coordinate of the paddle's top-left corner
        """
        self.x = x
        self.y = y
        self.rect.x = int(x)
        self.rect.y = int(y)