"""
Ball entity for the brick breaker game.

This module defines the Ball class which represents the ball in the game.
It handles the ball's movement, bouncing behavior, and position tracking.
"""

import pygame
from typing import Tuple


class Ball:
    """
    Represents the ball in the brick breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """
    
    def __init__(self, x: float, y: float, radius: float = 10.0, 
                 speed_x: float = 5.0, speed_y: float = -5.0) -> None:
        """
        Initialize a new ball.
        
        Args:
            x: Initial x coordinate of the ball's center
            y: Initial y coordinate of the ball's center
            radius: Radius of the ball (default: 10.0)
            speed_x: Initial horizontal speed (default: 5.0)
            speed_y: Initial vertical speed (default: -5.0)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y
        
        # Create rectangle representation for collision detection
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)
    
    def move(self) -> None:
        """
        Move the ball according to its current speed.
        
        Updates the ball's position and rectangle representation.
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
            horizontal: If True, reverse horizontal direction
            vertical: If True, reverse vertical direction
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y