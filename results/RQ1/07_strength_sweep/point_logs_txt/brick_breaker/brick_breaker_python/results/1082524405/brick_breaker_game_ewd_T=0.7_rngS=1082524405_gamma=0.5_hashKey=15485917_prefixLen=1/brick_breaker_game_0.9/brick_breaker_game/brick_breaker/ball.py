"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking.
"""

import math
from typing import Tuple


class Ball:
    """
    Represents the ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off surfaces
    including the paddle, walls, and bricks.
    """

    def __init__(self, x: float, y: float, radius: float = 5.0, 
                 speed: float = 3.0, angle: float = 45.0) -> None:
        """
        Initialize a new Ball instance.
        
        Args:
            x (float): Initial x-coordinate of the ball center.
            y (float): Initial y-coordinate of the ball center.
            radius (float): Radius of the ball. Defaults to 5.0.
            speed (float): Speed of the ball in pixels per frame. Defaults to 3.0.
            angle (float): Initial movement angle in degrees. Defaults to 45.0.
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed = speed
        self.angle = angle
        
        # Convert angle to radians for trigonometric calculations
        self.angle_rad = math.radians(angle)
        
        # Calculate initial velocity components
        self.velocity_x = self.speed * math.cos(self.angle_rad)
        self.velocity_y = self.speed * math.sin(self.angle_rad)

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        """
        self.x += self.velocity_x
        self.y += self.velocity_y

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            direction (str): The direction of the bounce ('horizontal', 'vertical', or 'both').
        """
        if direction == 'horizontal':
            self.velocity_x = -self.velocity_x
        elif direction == 'vertical':
            self.velocity_y = -self.velocity_y
        elif direction == 'both':
            self.velocity_x = -self.velocity_x
            self.velocity_y = -self.velocity_y