"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking.
"""

import math
from typing import Tuple


class Ball:
    """
    Represents a ball in the Brick Breaker game.
    
    The ball moves within the game window and bounces off walls,
    the paddle, and bricks. It has a position, velocity, and radius.
    """

    def __init__(self, x: float, y: float, radius: float = 10.0, 
                 velocity_x: float = 5.0, velocity_y: float = -5.0):
        """
        Initialize a new Ball instance.
        
        Args:
            x (float): Initial x-coordinate of the ball center.
            y (float): Initial y-coordinate of the ball center.
            radius (float): Radius of the ball. Defaults to 10.0.
            velocity_x (float): Initial horizontal velocity. Defaults to 5.0.
            velocity_y (float): Initial vertical velocity. Defaults to -5.0.
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.velocity_x = velocity_x
        self.velocity_y = velocity_y

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method updates the ball's x and y coordinates by adding
        the respective velocity values to them.
        """
        self.x += self.velocity_x
        self.y += self.velocity_y

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction based on the collision surface.
        
        Args:
            direction (str): The surface that caused the bounce.
                           Should be 'horizontal', 'vertical', or 'both'.
        """
        if direction == 'horizontal':
            self.velocity_x = -self.velocity_x
        elif direction == 'vertical':
            self.velocity_y = -self.velocity_y
        elif direction == 'both':
            self.velocity_x = -self.velocity_x
            self.velocity_y = -self.velocity_y