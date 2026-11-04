"""Paddle entity for the brick breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game.
    
    Attributes:
        x (int): The x-coordinate of the paddle's top-left corner.
        y (int): The y-coordinate of the paddle's top-left corner.
        width (int): The width of the paddle.
        height (int): The height of the paddle.
        speed (int): The speed at which the paddle moves.
    """

    def __init__(self, x: int, y: int, width: int = 80, height: int = 10, speed: int = 7):
        """Initialize a new paddle.
        
        Args:
            x (int): The initial x-coordinate of the paddle's top-left corner.
            y (int): The initial y-coordinate of the paddle's top-left corner.
            width (int): The width of the paddle. Defaults to 80.
            height (int): The height of the paddle. Defaults to 10.
            speed (int): The speed at which the paddle moves. Defaults to 7.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move_left(self) -> None:
        """Move the paddle to the left."""
        self.x -= self.speed

    def move_right(self) -> None:
        """Move the paddle to the right."""
        self.x += self.speed

    def get_rect(self) -> pygame.Rect:
        """Get the rectangular area of the paddle.
        
        Returns:
            pygame.Rect: The rectangle representing the paddle's position and size.
        """
        return pygame.Rect(self.x, self.y, self.width, self.height)

    def clamp_to_bounds(self, screen_width: int) -> None:
        """Keep the paddle within the screen boundaries.
        
        Args:
            screen_width (int): The width of the screen.
        """
        if self.x < 0:
            self.x = 0
        elif self.x + self.width > screen_width:
            self.x = screen_width - self.width