"""
Ball entity for the brick breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking within the game.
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
            x (float): Initial x-coordinate of the ball center
            y (float): Initial y-coordinate of the ball center
            radius (int): Radius of the ball (default: 10)
            speed (Tuple[float, float]): Initial velocity (dx, dy) (default: (4.0, -4.0))
        """
        self.radius = radius
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)
        self.speed = list(speed)
        
    def move(self) -> None:
        """
        Move the ball according to its current speed.
        
        Updates the ball's position based on its velocity.
        """
        self.rect.x += self.speed[0]
        self.rect.y += self.speed[1]
        
    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal (bool): If True, reverse horizontal velocity
            vertical (bool): If True, reverse vertical velocity
        """
        if horizontal:
            self.speed[0] = -self.speed[0]
        if vertical:
            self.speed[1] = -self.speed[1]
            
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current center position of the ball.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the ball center
        """
        return (self.rect.centerx, self.rect.centery)