"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0,
                 speed_y: float = -5.0) -> None:
        """
        Initialize the ball with position, size, and velocity.

        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            radius: Radius of the ball (default: 10)
            speed_x: Initial horizontal speed (default: 5.0)
            speed_y: Initial vertical speed (default: -5.0)
        """
        self.radius = radius
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)
        self.speed_x = speed_x
        self.speed_y = speed_y

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method updates the ball's rectangle position according to 
        its current speed values.
        """
        self.rect.x += self.speed_x
        self.rect.y += self.speed_y

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Reverse the ball's direction based on collision type.

        Args:
            horizontal: If True, reverse horizontal velocity
            vertical: If True, reverse vertical velocity
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current center position of the ball.

        Returns:
            A tuple containing (x, y) coordinates of the ball's center
        """
        return (self.rect.centerx, self.rect.centery)