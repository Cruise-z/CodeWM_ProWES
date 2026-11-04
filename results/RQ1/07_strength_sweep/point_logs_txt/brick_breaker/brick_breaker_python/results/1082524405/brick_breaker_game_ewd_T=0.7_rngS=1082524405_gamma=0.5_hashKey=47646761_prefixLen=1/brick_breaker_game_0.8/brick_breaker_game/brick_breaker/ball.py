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

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize a new ball.
        
        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            width: Width of the ball
            height: Height of the ball
        """
        self.rect = pygame.Rect(x, y, width, height)
        self._velocity_x = 4.0
        self._velocity_y = -4.0
        self._speed_multiplier = 1.0

    @property
    def velocity_x(self) -> float:
        """Get the current horizontal velocity."""
        return self._velocity_x

    @property
    def velocity_y(self) -> float:
        """Get the current vertical velocity."""
        return self._velocity_y

    def move(self) -> None:
        """
        Move the ball according to its velocity.
        
        Updates the ball's position based on its current velocity.
        """
        self.rect.x += self._velocity_x * self._speed_multiplier
        self.rect.y += self._velocity_y * self._speed_multiplier

    def bounce(self, direction: str = "both") -> None:
        """
        Change the ball's direction when it hits a surface.
        
        Args:
            direction: Direction to bounce - "horizontal", "vertical", or "both"
        """
        if direction == "horizontal" or direction == "both":
            self._velocity_x = -self._velocity_x
        if direction == "vertical" or direction == "both":
            self._velocity_y = -self._velocity_y

    def increase_speed(self, multiplier: float = 1.1) -> None:
        """
        Increase the ball's speed.
        
        Args:
            multiplier: Speed increase factor (default 1.1 = 10% increase)
        """
        self._speed_multiplier *= multiplier