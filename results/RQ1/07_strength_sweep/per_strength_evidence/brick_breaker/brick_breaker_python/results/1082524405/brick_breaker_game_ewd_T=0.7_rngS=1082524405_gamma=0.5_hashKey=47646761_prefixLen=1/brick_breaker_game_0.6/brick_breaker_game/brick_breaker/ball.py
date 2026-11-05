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

    def __init__(self, x: float, y: float, radius: int, speed: int = 5) -> None:
        """
        Initialize a new Ball instance.
        
        Args:
            x: Initial x-coordinate of the ball's center
            y: Initial y-coordinate of the ball's center
            radius: Radius of the ball
            speed: Base speed of the ball movement
        """
        self.radius = radius
        self.speed = speed
        
        # Create rectangle representation for collision detection
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)
        
        # Initialize velocity components
        self.dx = speed
        self.dy = -speed
        
    def move(self) -> None:
        """
        Move the ball by its velocity components.
        
        Updates the ball's position based on its current velocity.
        """
        self.rect.x += self.dx
        self.rect.y += self.dy
        
    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction upon collision.
        
        Args:
            direction: Either "horizontal" or "vertical" to specify bounce axis
        """
        if direction == "horizontal":
            self.dx = -self.dx
        elif direction == "vertical":
            self.dy = -self.dy