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

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, speed_y: float = -5.0):
        """
        Initialize the ball with position, size, and initial velocity.
        
        Args:
            x (float): Initial x-coordinate of the ball.
            y (float): Initial y-coordinate of the ball.
            radius (int): Radius of the ball (default: 10).
            speed_x (float): Initial horizontal speed (default: 5.0).
            speed_y (float): Initial vertical speed (default: -5.0).
        """
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y
        
        # Create a rectangle representing the ball's position and size
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    def move(self) -> None:
        """
        Move the ball according to its current velocity.
        
        Updates the ball's position based on its speed.
        """
        self.rect.x += self.speed_x
        self.rect.y += self.speed_y

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction based on the surface it hit.
        
        Args:
            direction (str): Direction of the bounce ('horizontal' or 'vertical').
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y