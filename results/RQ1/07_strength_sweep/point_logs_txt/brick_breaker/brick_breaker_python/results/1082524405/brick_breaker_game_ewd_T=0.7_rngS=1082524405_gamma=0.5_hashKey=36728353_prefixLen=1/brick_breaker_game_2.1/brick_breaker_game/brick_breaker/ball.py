"""Ball entity for the brick breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""
    
    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, speed_y: float = -5.0):
        """Initialize the ball.
        
        Args:
            x: Initial x position of the ball
            y: Initial y position of the ball
            radius: Radius of the ball
            speed_x: Initial horizontal speed
            speed_y: Initial vertical speed
        """
        self.radius = radius
        self.x = x
        self.y = y
        self.speed_x = speed_x
        self.speed_y = speed_y
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)
    
    def move(self) -> None:
        """Move the ball based on its current speed."""
        self.x += self.speed_x
        self.y += self.speed_y
        self.rect.x = int(self.x - self.radius)
        self.rect.y = int(self.y - self.radius)
    
    def bounce(self, direction: str) -> None:
        """Bounce the ball off surfaces.
        
        Args:
            direction: Direction of bounce ('horizontal' or 'vertical')
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y