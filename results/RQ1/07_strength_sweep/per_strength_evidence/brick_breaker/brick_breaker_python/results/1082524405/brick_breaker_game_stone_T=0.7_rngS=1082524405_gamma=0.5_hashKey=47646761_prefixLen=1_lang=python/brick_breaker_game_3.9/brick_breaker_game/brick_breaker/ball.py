"""
Ball entity for the Brick Breaker game.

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
        Initialize a new Ball instance.
        
        Args:
            x: Initial x-coordinate of the ball's center
            y: Initial y-coordinate of the ball's center
            radius: Radius of the ball (default: 10)
            speed_x: Initial horizontal speed (default: 5.0)
            speed_y: Initial vertical speed (default: -5.0)
        """
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y
        self._rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the ball's rectangle representation.
        
        Returns:
            pygame.Rect: Rectangle representing the ball's position and size
        """
        return self._rect

    def move(self) -> None:
        """
        Move the ball according to its current speed.
        
        Updates the ball's position based on its horizontal and vertical speeds.
        """
        self._rect.x += self.speed_x
        self._rect.y += self.speed_y

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction upon collision.
        
        Args:
            direction: String indicating which axis to reverse ('horizontal' or 'vertical')
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y

    def reset_position(self, x: float, y: float) -> None:
        """
        Reset the ball's position to specified coordinates.
        
        Args:
            x: New x-coordinate for the ball's center
            y: New y-coordinate for the ball's center
        """
        self._rect.x = x - self.radius
        self._rect.y = y - self.radius