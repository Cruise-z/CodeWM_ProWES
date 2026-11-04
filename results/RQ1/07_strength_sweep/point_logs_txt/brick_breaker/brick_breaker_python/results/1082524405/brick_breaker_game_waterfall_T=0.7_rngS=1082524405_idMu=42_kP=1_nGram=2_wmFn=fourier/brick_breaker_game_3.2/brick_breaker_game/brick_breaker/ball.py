"""
Ball entity for the brick breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents the ball in the brick breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """
    
    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, 
                 speed_y: float = -5.0, color: Tuple[int, int, int] = (255, 255, 255)):
        """
        Initialize the ball with position, size, and movement properties.
        
        Args:
            x (float): Initial x-coordinate of the ball
            y (float): Initial y-coordinate of the ball
            radius (int): Radius of the ball (default: 10)
            speed_x (float): Initial horizontal speed (default: 5.0)
            speed_y (float): Initial vertical speed (default: -5.0)
            color (Tuple[int, int, int]): RGB color tuple (default: white)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y
        self.color = color
        
        # Create rectangle representation for collision detection
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)
    
    def move(self) -> None:
        """
        Update the ball's position based on its current speed.
        
        This method updates both the position coordinates and the underlying
        rectangle representation.
        """
        self.x += self.speed_x
        self.y += self.speed_y
        
        # Update the rectangle position
        self.rect.x = int(self.x - self.radius)
        self.rect.y = int(self.y - self.radius)
    
    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal (bool): If True, reverse horizontal direction
            vertical (bool): If True, reverse vertical direction
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y