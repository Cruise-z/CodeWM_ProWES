"""
Ball entity for the Brick Breaker game.

This module defines the Ball class responsible for handling
ball movement, position, and bouncing behavior within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents the ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off surfaces
    including the paddle, walls, and bricks.
    """

    def __init__(self, x: float, y: float, radius: int = 10, speed: Tuple[float, float] = (4.0, -4.0)):
        """
        Initialize a new Ball instance.
        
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
        Update the ball's position based on its current speed.
        """
        self.rect.x += self.speed[0]
        self.rect.y += self.speed[1]
        
    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal (bool): If True, reverse horizontal direction
            vertical (bool): If True, reverse vertical direction
        """
        if horizontal:
            self.speed[0] = -self.speed[0]
        if vertical:
            self.speed[1] = -self.speed[1]
            
    def get_center(self) -> Tuple[float, float]:
        """
        Get the center coordinates of the ball.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the ball's center
        """
        return (self.rect.centerx, self.rect.centery)