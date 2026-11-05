"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class responsible for handling
paddle movement, position, and boundary constraints within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and moves horizontally
    to prevent the ball from falling below the screen.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15,
                 speed: float = 8.0, color: Tuple[int, int, int] = (255, 255, 255)):
        """
        Initialize a new Paddle instance.
        
        Args:
            x (float): Initial x-coordinate of the paddle's center.
            y (float): Initial y-coordinate of the paddle's center.
            width (int): Width of the paddle in pixels.
            height (int): Height of the paddle in pixels.
            speed (float): Movement speed of the paddle.
            color (Tuple[int, int, int]): RGB color tuple for the paddle.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        self.color = color
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally based on the given direction.
        
        Args:
            direction (int): Direction to move (-1 for left, 1 for right, 0 for no movement).
        """
        self.x += self.speed * direction
        self.rect.x = int(self.x - self.width // 2)

    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the horizontal boundaries of the screen.
        
        Args:
            screen_width (int): The width of the game screen.
        """
        if self.rect.left < 0:
            self.rect.left = 0
            self.x = self.rect.right // 2
        elif self.rect.right > screen_width:
            self.rect.right = screen_width
            self.x = self.rect.left + self.width // 2