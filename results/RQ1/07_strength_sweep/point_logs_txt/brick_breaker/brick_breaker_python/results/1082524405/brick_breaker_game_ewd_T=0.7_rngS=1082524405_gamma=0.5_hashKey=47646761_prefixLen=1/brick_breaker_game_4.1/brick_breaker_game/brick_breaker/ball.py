"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents a ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, speed_y: float = -5.0) -> None:
        """
        Initialize a new ball.
        
        Args:
            x: Initial x-coordinate of the ball center
            y: Initial y-coordinate of the ball center
            radius: Radius of the ball (default: 10)
            speed_x: Initial horizontal speed (default: 5.0)
            speed_y: Initial vertical speed (default: -5.0)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y
        self._rect = None

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the bounding rectangle of the ball.
        
        Returns:
            pygame.Rect representing the ball's boundaries
        """
        if self._rect is None:
            self._rect = pygame.Rect(
                self.x - self.radius,
                self.y - self.radius,
                self.radius * 2,
                self.radius * 2
            )
        return self._rect

    def move(self) -> None:
        """
        Move the ball according to its current speed.
        
        Updates the ball's position based on its horizontal and vertical speeds.
        """
        self.x += self.speed_x
        self.y += self.speed_y
        self._rect = None  # Invalidate cached rect

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction based on the collision surface.
        
        Args:
            direction: String indicating which surface was hit ('horizontal' or 'vertical')
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y
        else:
            raise ValueError("Direction must be 'horizontal' or 'vertical'")