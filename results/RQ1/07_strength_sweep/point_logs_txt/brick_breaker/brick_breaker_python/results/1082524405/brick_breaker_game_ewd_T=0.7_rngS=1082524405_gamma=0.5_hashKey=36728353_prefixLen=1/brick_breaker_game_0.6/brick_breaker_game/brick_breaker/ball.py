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

    def __init__(self, x: float, y: float, radius: int = 10, speed: Tuple[float, float] = (4.0, -4.0)):
        """
        Initialize the ball with position, size, and initial velocity.
        
        Args:
            x: Initial x-coordinate of the ball center
            y: Initial y-coordinate of the ball center
            radius: Radius of the ball (default: 10)
            speed: Initial velocity as (dx, dy) tuple (default: (4.0, -4.0))
        """
        self.radius = radius
        self.x = x
        self.y = y
        self.dx = speed[0]
        self.dy = speed[1]
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method modifies the ball's x and y coordinates and updates its rect.
        """
        self.x += self.dx
        self.y += self.dy
        self.rect.x = int(self.x - self.radius)
        self.rect.y = int(self.y - self.radius)

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Reverse the ball's direction based on collision type.
        
        Args:
            horizontal: If True, reverse the horizontal (x) velocity
            vertical: If True, reverse the vertical (y) velocity
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy