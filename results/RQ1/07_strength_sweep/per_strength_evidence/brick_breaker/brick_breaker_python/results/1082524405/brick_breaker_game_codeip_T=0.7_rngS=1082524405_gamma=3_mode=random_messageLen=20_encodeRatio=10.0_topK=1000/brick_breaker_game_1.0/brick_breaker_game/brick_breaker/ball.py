"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents the ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """

    def __init__(self, x: int, y: int, radius: int = 10, speed_x: float = 5.0, speed_y: float = -5.0):
        """
        Initialize a new Ball instance.
        
        Args:
            x (int): Initial x-coordinate of the ball's center.
            y (int): Initial y-coordinate of the ball's center.
            radius (int): Radius of the ball (default: 10).
            speed_x (float): Horizontal speed of the ball (default: 5.0).
            speed_y (float): Vertical speed of the ball (default: -5.0).
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y
        self.color = (255, 255, 255)  # White color
        
    def move(self) -> None:
        """
        Update the ball's position based on its speed.
        
        This method modifies the ball's x and y coordinates by adding
        the respective speed values.
        """
        self.x += self.speed_x
        self.y += self.speed_y
        
    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction when it hits a surface.
        
        Args:
            direction (str): Direction to bounce - 'horizontal' or 'vertical'.
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y
            
    def get_rect(self) -> pygame.Rect:
        """
        Get the rectangular bounding box of the ball.
        
        Returns:
            pygame.Rect: Rectangle representing the ball's position and size.
        """
        return pygame.Rect(
            self.x - self.radius,
            self.y - self.radius,
            self.radius * 2,
            self.radius * 2
        )