"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents the ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """

    def __init__(self, x: float, y: float, radius: int = 10, speed: Tuple[float, float] = (4.0, -4.0)) -> None:
        """
        Initialize a new Ball instance.
        
        Args:
            x: Initial x-coordinate of the ball's center
            y: Initial y-coordinate of the ball's center
            radius: Radius of the ball (default: 10)
            speed: Initial velocity as (dx, dy) tuple (default: (4.0, -4.0))
        """
        self.radius = radius
        self.position = pygame.math.Vector2(x, y)
        self.velocity = pygame.math.Vector2(speed)
        self._rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the bounding rectangle of the ball.
        
        Returns:
            pygame.Rect representing the ball's position and size
        """
        return self._rect

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method updates the ball's position and its bounding rectangle
        according to the current velocity.
        """
        self.position += self.velocity
        self._rect.x = int(self.position.x - self.radius)
        self._rect.y = int(self.position.y - self.radius)

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal: If True, reverse the horizontal velocity
            vertical: If True, reverse the vertical velocity
        """
        if horizontal:
            self.velocity.x *= -1
        if vertical:
            self.velocity.y *= -1