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
    
    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0,
                 speed_y: float = -5.0) -> None:
        """
        Initialize the ball with starting position and velocity.
        
        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            radius: Radius of the ball (default: 10)
            speed_x: Initial horizontal speed (default: 5.0)
            speed_y: Initial vertical speed (default: -5.0)
        """
        self.radius = radius
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)
        self.speed_x = speed_x
        self.speed_y = speed_y
        
    def move(self) -> None:
        """
        Move the ball according to its current velocity.
        
        Updates the ball's rectangle position based on speed.
        """
        self.rect.x += self.speed_x
        self.rect.y += self.speed_y
        
    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            direction: String indicating bounce direction ('horizontal' or 'vertical')
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y
            
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current center position of the ball.
        
        Returns:
            Tuple containing (x, y) center coordinates
        """
        return (self.rect.centerx, self.rect.centery)