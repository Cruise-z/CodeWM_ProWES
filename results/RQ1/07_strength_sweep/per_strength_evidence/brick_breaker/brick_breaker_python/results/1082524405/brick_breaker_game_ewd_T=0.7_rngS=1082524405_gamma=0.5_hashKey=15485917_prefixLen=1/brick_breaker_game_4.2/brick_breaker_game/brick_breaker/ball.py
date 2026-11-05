"""
Ball entity for the brick breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking within the game world.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents the ball in the brick breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    It tracks its own position and velocity for movement calculations.
    """

    def __init__(self, x: float, y: float, radius: int = 10, speed: int = 5) -> None:
        """
        Initialize a new Ball instance.
        
        Args:
            x: Initial x-coordinate of the ball's center
            y: Initial y-coordinate of the ball's center
            radius: Radius of the ball (default: 10)
            speed: Base speed of the ball (default: 5)
        """
        self.radius = radius
        self.speed = speed
        
        # Initialize position and velocity
        self.x = float(x)
        self.y = float(y)
        self.velocity_x = float(speed)
        self.velocity_y = float(-speed)  # Start moving upwards
        
        # Create rectangle representation for collision detection
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method updates the ball's x and y coordinates and refreshes
        its rectangle representation for collision detection.
        """
        self.x += self.velocity_x
        self.y += self.velocity_y
        
        # Update the rectangle representation
        self.rect.x = int(self.x - self.radius)
        self.rect.y = int(self.y - self.radius)

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal: If True, reverse the horizontal velocity
            vertical: If True, reverse the vertical velocity
        """
        if horizontal:
            self.velocity_x = -self.velocity_x
        if vertical:
            self.velocity_y = -self.velocity_y