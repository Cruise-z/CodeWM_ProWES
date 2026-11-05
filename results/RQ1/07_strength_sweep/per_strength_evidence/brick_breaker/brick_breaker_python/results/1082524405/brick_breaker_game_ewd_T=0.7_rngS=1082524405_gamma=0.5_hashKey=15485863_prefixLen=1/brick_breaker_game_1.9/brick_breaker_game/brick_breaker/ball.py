"""
Ball entity for the brick breaker game.

This module defines the Ball class which handles the ball's movement
and bouncing behavior within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents the ball in the brick breaker game.
    
    The ball moves around the screen and bounces off surfaces
    including the paddle, bricks, and walls.
    """

    def __init__(self, x: float, y: float, radius: int = 10, speed: Tuple[float, float] = (4.0, -4.0)):
        """
        Initialize the ball with position, size, and initial velocity.
        
        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            radius: Radius of the ball (default: 10)
            speed: Initial velocity as (dx, dy) tuple (default: (4.0, -4.0))
        """
        self.radius = radius
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)
        self.speed = list(speed)
        self.color = (255, 255, 255)  # White color

    def move(self) -> None:
        """
        Move the ball according to its current speed.
        
        Updates the ball's rectangle position based on its velocity.
        """
        self.rect.x += self.speed[0]
        self.rect.y += self.speed[1]

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal: If True, reverse the horizontal velocity
            vertical: If True, reverse the vertical velocity
        """
        if horizontal:
            self.speed[0] = -self.speed[0]
        if vertical:
            self.speed[1] = -self.speed[1]