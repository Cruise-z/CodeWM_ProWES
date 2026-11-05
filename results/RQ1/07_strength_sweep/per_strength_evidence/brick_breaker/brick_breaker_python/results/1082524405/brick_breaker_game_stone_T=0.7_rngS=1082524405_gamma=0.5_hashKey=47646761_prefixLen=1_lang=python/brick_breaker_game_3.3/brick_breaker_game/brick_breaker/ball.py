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
            x (float): Initial x-coordinate of the ball.
            y (float): Initial y-coordinate of the ball.
            radius (int): Radius of the ball (default: 10).
            speed_x (float): Horizontal speed of the ball (default: 5.0).
            speed_y (float): Vertical speed of the ball (default: -5.0).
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
            pygame.Rect: Rectangle representing the ball's position and size.
        """
        self._rect.x = int(self.x - self.radius)
        self._rect.y = int(self.y - self.radius)
        return self._rect

    def move(self) -> None:
        """
        Move the ball according to its current speed.
        
        Updates the ball's position based on its horizontal and vertical speeds.
        """
        self.x += self.speed_x
        self.y += self.speed_y

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction when it collides with a surface.
        
        Args:
            direction (str): Direction of the bounce ('horizontal', 'vertical', or 'both').
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y
        elif direction == 'both':
            self.speed_x = -self.speed_x
            self.speed_y = -self.speed_y