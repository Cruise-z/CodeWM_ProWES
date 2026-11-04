"""Ball entity for the brick breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game.
    
    Attributes:
        x (int): The x-coordinate of the ball's center.
        y (int): The y-coordinate of the ball's center.
        radius (int): The radius of the ball.
        dx (int): The horizontal velocity of the ball.
        dy (int): The vertical velocity of the ball.
        speed (int): The speed of the ball.
    """

    def __init__(self, x: int, y: int, radius: int = 10, speed: int = 5):
        """Initialize a new ball.
        
        Args:
            x (int): The initial x-coordinate of the ball's center.
            y (int): The initial y-coordinate of the ball's center.
            radius (int): The radius of the ball. Defaults to 10.
            speed (int): The speed of the ball. Defaults to 5.
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.dx = speed
        self.dy = -speed  # Start moving upward
        self.speed = speed

    def move(self) -> None:
        """Move the ball based on its velocity."""
        self.x += self.dx
        self.y += self.dy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Bounce the ball off surfaces.
        
        Args:
            horizontal (bool): If True, reverse the horizontal velocity.
            vertical (bool): If True, reverse the vertical velocity.
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy

    def get_rect(self) -> pygame.Rect:
        """Get the rectangular area of the ball.
        
        Returns:
            pygame.Rect: The rectangle representing the ball's position and size.
        """
        return pygame.Rect(
            self.x - self.radius,
            self.y - self.radius,
            self.radius * 2,
            self.radius * 2
        )