"""Paddle entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game.
    
    Attributes:
        rect (pygame.Rect): The rectangle representing the paddle's position and size.
        speed (int): The speed at which the paddle moves.
    """

    def __init__(self, x: int, y: int, width: int = 80, height: int = 10, speed: int = 8) -> None:
        """Initialize a new paddle.
        
        Args:
            x (int): The initial x-coordinate of the paddle.
            y (int): The initial y-coordinate of the paddle.
            width (int): The width of the paddle.
            height (int): The height of the paddle.
            speed (int): The speed at which the paddle moves.
        """
        self.rect = pygame.Rect(x, y, width, height)
        self.speed = speed

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.
        
        Args:
            direction (int): The direction to move the paddle.
                           Negative values move left, positive values move right.
        """
        self.rect.x += self.speed * direction
        
    def keep_in_bounds(self, screen_width: int) -> None:
        """Ensure the paddle stays within the screen boundaries.
        
        Args:
            screen_width (int): The width of the screen.
        """
        if self.rect.left < 0:
            self.rect.left = 0
        if self.rect.right > screen_width:
            self.rect.right = screen_width