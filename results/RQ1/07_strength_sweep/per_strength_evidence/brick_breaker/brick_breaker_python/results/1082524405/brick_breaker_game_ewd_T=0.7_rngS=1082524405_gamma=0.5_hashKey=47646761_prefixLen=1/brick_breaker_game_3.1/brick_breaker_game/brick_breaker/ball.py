"""
Ball module for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking.
"""

from typing import Tuple


class Ball:
    """
    Represents a ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """
    
    def __init__(self, x: float, y: float, radius: float = 10.0,
                 speed_x: float = 3.0, speed_y: float = -3.0) -> None:
        """
        Initialize a new Ball instance.
        
        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            radius: Radius of the ball (default: 10.0)
            speed_x: Initial horizontal speed (default: 3.0)
            speed_y: Initial vertical speed (default: -3.0)
        """
        self.x: float = x
        self.y: float = y
        self.radius: float = radius
        self.speed_x: float = speed_x
        self.speed_y: float = speed_y
    
    def move(self) -> None:
        """
        Move the ball by its current speed.
        
        Updates the ball's position based on its horizontal and vertical speeds.
        """
        self.x += self.speed_x
        self.y += self.speed_y
    
    def bounce(self, direction: str) -> None:
        """
        Make the ball bounce off surfaces.
        
        Args:
            direction: Direction of the bounce ('horizontal' or 'vertical')
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y