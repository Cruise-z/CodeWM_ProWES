"""
Ball entity for the brick breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents the ball in the brick breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """
    
    def __init__(self, x: float, y: float, radius: int = 10, speed: Tuple[float, float] = (4.0, -4.0)):
        """
        Initialize the ball with position, size, and initial velocity.
        
        Args:
            x: Initial x-coordinate of the ball center
            y: Initial y-coordinate of the ball center
            radius: Radius of the ball (default: 10)
            speed: Initial velocity as (x_speed, y_speed) tuple (default: (4.0, -4.0))
        """
        self.radius = radius
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)
        self.speed_x = speed[0]
        self.speed_y = speed[1]
        
    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method modifies the ball's rect attribute in-place.
        """
        self.rect.x += self.speed_x
        self.rect.y += self.speed_y
        
    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal: If True, reverse the horizontal velocity
            vertical: If True, reverse the vertical velocity
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y
            
    def get_center(self) -> Tuple[float, float]:
        """
        Get the center coordinates of the ball.
        
        Returns:
            Tuple of (x, y) center coordinates
        """
        return (self.rect.centerx, self.rect.centery)
        
    def reset_position(self, x: float, y: float) -> None:
        """
        Reset the ball to a new position.
        
        Args:
            x: New x-coordinate for the ball center
            y: New y-coordinate for the ball center
        """
        self.rect.x = x - self.radius
        self.rect.y = y - self.radius