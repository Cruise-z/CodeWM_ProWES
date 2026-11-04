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
    
    The ball moves around the screen, bounces off walls and objects,
    and is controlled by the game's physics and collision system.
    """

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, speed_y: float = -5.0):
        """
        Initialize a new Ball instance.
        
        Args:
            x (float): Initial x-coordinate of the ball's center.
            y (float): Initial y-coordinate of the ball's center.
            radius (int): Radius of the ball (default: 10).
            speed_x (float): Initial horizontal speed (default: 5.0).
            speed_y (float): Initial vertical speed (default: -5.0).
        """
        self.radius = radius
        self.x = x
        self.y = y
        self.speed_x = speed_x
        self.speed_y = speed_y
        self._rect = None

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangular representation of the ball.
        
        Returns:
            pygame.Rect: Rectangle representing the ball's position and size.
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
        Update the ball's position based on its current speed.
        
        This method updates the ball's x and y coordinates by adding
        the respective speed values to them.
        """
        self.x += self.speed_x
        self.y += self.speed_y
        self._rect = None  # Invalidate cached rect

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal (bool): If True, reverse the horizontal speed.
            vertical (bool): If True, reverse the vertical speed.
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y
        self._rect = None  # Invalidate cached rect

    def reset_position(self, x: float, y: float) -> None:
        """
        Reset the ball's position to the specified coordinates.
        
        Args:
            x (float): New x-coordinate for the ball.
            y (float): New y-coordinate for the ball.
        """
        self.x = x
        self.y = y
        self._rect = None  # Invalidate cached rect