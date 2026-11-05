"""
Ball entity for the brick breaker game.

This module defines the Ball class responsible for managing the ball's
position, movement, and bouncing behavior within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents the ball in the brick breaker game.
    
    The ball moves around the screen and bounces off surfaces including
    the paddle, bricks, and walls.
    """

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, speed_y: float = -5.0):
        """
        Initialize the ball with position, size, and initial velocity.
        
        Args:
            x (float): Initial x-coordinate of the ball's center
            y (float): Initial y-coordinate of the ball's center
            radius (int): Radius of the ball (default: 10)
            speed_x (float): Initial horizontal speed (default: 5.0)
            speed_y (float): Initial vertical speed (default: -5.0)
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
        Get the rectangular bounding box of the ball.
        
        Returns:
            pygame.Rect: The rectangle representing the ball's position and size
        """
        return self._rect

    def move(self) -> None:
        """
        Update the ball's position based on its current velocity.
        
        This method updates the ball's x and y coordinates and refreshes
        its bounding rectangle.
        """
        self.x += self.speed_x
        self.y += self.speed_y
        self._rect.x = int(self.x - self.radius)
        self._rect.y = int(self.y - self.radius)

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal (bool): If True, reverse the horizontal velocity
            vertical (bool): If True, reverse the vertical velocity
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y