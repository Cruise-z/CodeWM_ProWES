"""
Ball entity for the brick breaker game.

This module defines the Ball class responsible for handling
ball movement, position, and bouncing behavior within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents the ball in the brick breaker game.
    
    The ball moves around the screen and bounces off surfaces
    including the paddle, bricks, and walls.
    """

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, speed_y: float = -5.0):
        """
        Initialize the ball with starting position and movement properties.
        
        Args:
            x: Initial x-coordinate of the ball center
            y: Initial y-coordinate of the ball center
            radius: Radius of the ball (default: 10)
            speed_x: Initial horizontal speed (default: 5.0)
            speed_y: Initial vertical speed (default: -5.0)
        """
        self.radius = radius
        self.x = x
        self.y = y
        self.speed_x = speed_x
        self.speed_y = speed_y
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    def move(self) -> None:
        """
        Update the ball's position based on its current speed.
        
        This method updates the ball's x and y coordinates and
        recalculates its rectangle for collision detection.
        """
        self.x += self.speed_x
        self.y += self.speed_y
        self.rect.x = int(self.x - self.radius)
        self.rect.y = int(self.y - self.radius)

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal: If True, reverse the horizontal speed
            vertical: If True, reverse the vertical speed
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y