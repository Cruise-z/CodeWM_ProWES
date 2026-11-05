"""
Ball implementation for the Brick Breaker game.

This module contains the Ball class which handles the ball's movement,
bounce behavior, and position tracking.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents the ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off surfaces
    including the paddle, walls, and bricks.
    """

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, speed_y: float = -5.0):
        """
        Initialize the Ball with starting position and movement properties.
        
        Args:
            x: Initial x-coordinate of the ball's center
            y: Initial y-coordinate of the ball's center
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

    def move(self) -> None:
        """
        Move the ball according to its current speed.
        
        Updates the ball's position and corresponding rectangle.
        """
        self.x += self.speed_x
        self.y += self.speed_y
        self._rect.x = int(self.x - self.radius)
        self._rect.y = int(self.y - self.radius)

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction based on the surface it hit.
        
        Args:
            direction: String indicating the bounce direction ('horizontal' or 'vertical')
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the ball's rectangle representation.
        
        Returns:
            pygame.Rect: Rectangle representing the ball's position and size
        """
        return self._rect

    def reset_position(self, x: float, y: float) -> None:
        """
        Reset the ball's position to specified coordinates.
        
        Args:
            x: New x-coordinate for the ball
            y: New y-coordinate for the ball
        """
        self.x = x
        self.y = y
        self._rect.x = int(x - self.radius)
        self._rect.y = int(y - self.radius)