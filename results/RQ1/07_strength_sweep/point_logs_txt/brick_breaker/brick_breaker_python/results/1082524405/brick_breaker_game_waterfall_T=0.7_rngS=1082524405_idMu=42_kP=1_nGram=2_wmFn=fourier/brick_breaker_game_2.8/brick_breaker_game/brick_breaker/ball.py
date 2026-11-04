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
            x (float): Initial x coordinate of the ball's center
            y (float): Initial y coordinate of the ball's center
            radius (int): Radius of the ball in pixels
            speed_x (float): Horizontal speed of the ball
            speed_y (float): Vertical speed of the ball
            color (Tuple[int, int, int]): RGB color tuple for the ball
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y
        self.color = color
        
        # Create a rectangle representing the ball's bounding box
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)
    
    def move(self) -> None:
        """
        Move the ball according to its current speed.
        
        Updates the ball's position and its bounding rectangle.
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