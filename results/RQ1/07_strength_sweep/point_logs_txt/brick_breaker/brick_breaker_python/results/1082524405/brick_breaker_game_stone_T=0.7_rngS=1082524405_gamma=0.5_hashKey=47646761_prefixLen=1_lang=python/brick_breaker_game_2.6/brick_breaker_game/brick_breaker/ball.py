"""
Ball implementation for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents the ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off surfaces
    including the paddle, bricks, and walls.
    """

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, speed_y: float = -5.0):
        """
        Initialize the Ball with starting position and movement properties.
        
        Args:
            x: Initial x-coordinate of the ball center
            y: Initial y-coordinate of the ball center
            radius: Radius of the ball (default: 10)
            speed_x: Initial horizontal speed (default: 5.0)
            speed_y: Initial vertical speed (default: -5.0)
        """
        self.radius = radius
        self.x = x
        self.y = y
        self.speed_x = speed_x
        self.speed_y = speed_y
        self._rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangle representation of the ball.
        
        Returns:
            pygame.Rect: Rectangle representing the ball's bounds
        """
        return self._rect

    def move(self) -> None:
        """
        Move the ball according to its current speed.
        
        Updates the ball's position based on its horizontal and vertical speeds.
        """
        self.x += self.speed_x
        self.y += self.speed_y
        self._rect.x = int(self.x - self.radius)
        self._rect.y = int(self.y - self.radius)

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction based on the surface it hit.
        
        Args:
            direction: String indicating which axis to reverse ('x', 'y', or 'both')
        """
        if direction == 'x':
            self.speed_x *= -1
        elif direction == 'y':
            self.speed_y *= -1
        elif direction == 'both':
            self.speed_x *= -1
            self.speed_y *= -1