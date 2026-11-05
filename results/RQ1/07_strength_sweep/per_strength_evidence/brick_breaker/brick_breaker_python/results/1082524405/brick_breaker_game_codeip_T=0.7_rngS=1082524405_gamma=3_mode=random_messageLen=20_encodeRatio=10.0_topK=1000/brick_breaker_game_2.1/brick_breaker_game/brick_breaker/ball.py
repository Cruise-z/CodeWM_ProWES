"""Ball entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off surfaces.
    """

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, speed_y: float = -5.0):
        """Initialize the ball with position, size, and initial velocity.
        
        Args:
            x: Initial x-coordinate of the ball's center.
            y: Initial y-coordinate of the ball's center.
            radius: Radius of the ball (default: 10).
            speed_x: Initial horizontal speed (default: 5.0).
            speed_y: Initial vertical speed (default: -5.0).
        """
        self.radius = radius
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)
        self.speed_x = speed_x
        self.speed_y = speed_y

    def move(self) -> None:
        """Move the ball by its current speed."""
        self.rect.x += self.speed_x
        self.rect.y += self.speed_y

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Reverse the ball's direction(s) based on collision.
        
        Args:
            horizontal: If True, reverse horizontal speed.
            vertical: If True, reverse vertical speed.
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y

    def get_position(self) -> Tuple[float, float]:
        """Get the current center position of the ball.
        
        Returns:
            A tuple containing (x, y) coordinates of the ball's center.
        """
        return (self.rect.centerx, self.rect.centery)