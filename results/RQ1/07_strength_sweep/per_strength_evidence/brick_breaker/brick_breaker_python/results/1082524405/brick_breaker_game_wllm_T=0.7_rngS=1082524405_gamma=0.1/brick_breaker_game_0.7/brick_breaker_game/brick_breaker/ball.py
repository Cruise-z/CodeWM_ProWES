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
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    It tracks its own position and velocity.
    """

    def __init__(self, x: float, y: float, radius: int = 10, speed: Tuple[float, float] = (4.0, -4.0)) -> None:
        """
        Initialize the Ball with position, size, and initial velocity.
        
        Args:
            x (float): Initial x-coordinate of the ball's center
            y (float): Initial y-coordinate of the ball's center
            radius (int): Radius of the ball (default: 10)
            speed (Tuple[float, float]): Initial velocity (dx, dy) (default: (4.0, -4.0))
        """
        self.radius = radius
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)
        self.velocity = list(speed)
        self._original_speed = speed

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method modifies the ball's rect attribute to reflect its new position.
        """
        self.rect.x += self.velocity[0]
        self.rect.y += self.velocity[1]

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal (bool): If True, reverse the horizontal velocity
            vertical (bool): If True, reverse the vertical velocity
        """
        if horizontal:
            self.velocity[0] = -self.velocity[0]
        if vertical:
            self.velocity[1] = -self.velocity[1]

    def reset_position(self, x: float, y: float) -> None:
        """
        Reset the ball's position and velocity to initial values.
        
        Args:
            x (float): New x-coordinate for the ball's center
            y (float): New y-coordinate for the ball's center
        """
        self.rect.x = x - self.radius
        self.rect.y = y - self.radius
        self.velocity[0] = self._original_speed[0]
        self.velocity[1] = self._original_speed[1]