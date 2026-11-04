"""
Paddle module for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary checking.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10,
                 speed: float = 8.0, color: Tuple[int, int, int] = (255, 255, 255)):
        """
        Initialize a new Paddle instance.
        
        Args:
            x (float): Initial x-coordinate of the paddle's center.
            y (float): Initial y-coordinate of the paddle's center.
            width (int): Width of the paddle in pixels.
            height (int): Height of the paddle in pixels.
            speed (float): Horizontal movement speed of the paddle.
            color (Tuple[int, int, int]): RGB color tuple for the paddle.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        self.color = color
        
        # Create a rectangle for collision detection
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction (int): Direction to move (-1 for left, 1 for right, 0 for no move).
        """
        self.x += self.speed * direction
        
        # Update the rectangle position
        self.rect.x = int(self.x - self.width // 2)

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the paddle.
        
        Returns:
            Tuple[float, float]: A tuple containing (x, y) coordinates.
        """
        return (self.x, self.y)