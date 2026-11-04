"""
Ball module for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents the ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off surfaces according to
    physics rules. It tracks its own position and velocity.
    """

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, speed_y: float = -5.0) -> None:
        """
        Initialize a new Ball instance.
        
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
            pygame.Rect representing the ball's bounding box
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
        Move the ball by its current speed.
        
        Updates the ball's position based on its velocity.
        """
        self.x += self.speed_x
        self.y += self.speed_y
        self._rect = None  # Invalidate cached rect

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            direction: String indicating which axis to reverse ('x', 'y', or 'both')
        """
        if direction == 'x':
            self.speed_x = -self.speed_x
        elif direction == 'y':
            self.speed_y = -self.speed_y
        elif direction == 'both':
            self.speed_x = -self.speed_x
            self.speed_y = -self.speed_y
        self._rect = None  # Invalidate cached rect

    def reset_position(self, x: float, y: float) -> None:
        """
        Reset the ball's position to specified coordinates.
        
        Args:
            x: New x-coordinate
            y: New y-coordinate
        """
        self.x = x
        self.y = y
        self._rect = None  # Invalidate cached rect