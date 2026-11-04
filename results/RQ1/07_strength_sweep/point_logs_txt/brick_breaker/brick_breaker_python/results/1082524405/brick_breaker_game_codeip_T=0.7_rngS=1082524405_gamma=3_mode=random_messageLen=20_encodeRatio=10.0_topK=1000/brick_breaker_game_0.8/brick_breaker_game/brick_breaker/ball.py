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
    
    The ball moves around the screen, bounces off surfaces,
    and interacts with other game elements.
    """

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, speed_y: float = -5.0):
        """
        Initialize the ball with position, size, and initial velocity.
        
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
        
        # Create a rectangle for collision detection
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    def move(self) -> None:
        """
        Update the ball's position based on its current velocity.
        
        This method updates both the ball's position and its collision rectangle.
        """
        self.x += self.speed_x
        self.y += self.speed_y
        
        # Update the rectangle position to match the ball's center
        self.rect.x = int(self.x - self.radius)
        self.rect.y = int(self.y - self.radius)

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction based on the collision surface.
        
        Args:
            direction: String indicating the bounce direction ('horizontal' or 'vertical')
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the ball.
        
        Returns:
            A tuple containing (x, y) coordinates of the ball's center
        """
        return (self.x, self.y)