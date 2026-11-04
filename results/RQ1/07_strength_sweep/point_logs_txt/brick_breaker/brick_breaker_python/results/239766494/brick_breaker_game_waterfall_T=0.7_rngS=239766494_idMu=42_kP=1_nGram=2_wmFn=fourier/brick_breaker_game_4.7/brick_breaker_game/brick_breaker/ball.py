"""Ball entity for the brick breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, start_position: Tuple[int, int] = (400, 300), 
                 speed: Tuple[float, float] = (5.0, -5.0)) -> None:
        """Initialize the ball.
        
        Args:
            start_position: Initial position of the ball (x, y)
            speed: Initial velocity of the ball (dx, dy)
        """
        self.rect = pygame.Rect(start_position[0], start_position[1], 10, 10)
        self.speed = list(speed)
        self.color = (255, 255, 255)  # White color
        
    def move(self) -> None:
        """Move the ball according to its velocity."""
        self.rect.x += self.speed[0]
        self.rect.y += self.speed[1]
        
    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Bounce the ball off surfaces.
        
        Args:
            horizontal: If True, reverse horizontal direction
            vertical: If True, reverse vertical direction
        """
        if horizontal:
            self.speed[0] = -self.speed[0]
        if vertical:
            self.speed[1] = -self.speed[1]