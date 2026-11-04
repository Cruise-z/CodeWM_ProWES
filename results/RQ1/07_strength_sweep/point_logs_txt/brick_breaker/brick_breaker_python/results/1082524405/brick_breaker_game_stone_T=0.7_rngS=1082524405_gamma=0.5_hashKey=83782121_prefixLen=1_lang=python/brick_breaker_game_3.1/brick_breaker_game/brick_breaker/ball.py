"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

import math
from typing import Tuple


class Ball:
    """
    Represents the ball in the Brick Breaker game.
    
    The ball moves around the screen, bounces off surfaces,
    and interacts with other game objects.
    """

    def __init__(self, x: float, y: float, radius: float = 10.0, 
                 speed: float = 5.0, angle: float = 0.0) -> None:
        """
        Initialize a new Ball instance.
        
        Args:
            x (float): Initial x-coordinate of the ball.
            y (float): Initial y-coordinate of the ball.
            radius (float): Radius of the ball (default: 10.0).
            speed (float): Speed of the ball movement (default: 5.0).
            angle (float): Initial movement angle in radians (default: 0.0).
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed = speed
        self.angle = angle
        
        # Velocity components for movement
        self.velocity_x = speed * math.cos(angle)
        self.velocity_y = speed * math.sin(angle)

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method updates the ball's x and y coordinates by adding
        the respective velocity components.
        """
        self.x += self.velocity_x
        self.y += self.velocity_y

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal (bool): If True, reverse the horizontal velocity.
            vertical (bool): If True, reverse the vertical velocity.
        """
        if horizontal:
            self.velocity_x = -self.velocity_x
        if vertical:
            self.velocity_y = -self.velocity_y

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the ball.
        
        Returns:
            Tuple[float, float]: A tuple containing (x, y) coordinates.
        """
        return (self.x, self.y)
        
    def set_position(self, x: float, y: float) -> None:
        """
        Set the ball's position directly.
        
        Args:
            x (float): New x-coordinate.
            y (float): New y-coordinate.
        """
        self.x = x
        self.y = y

    def get_velocity(self) -> Tuple[float, float]:
        """
        Get the current velocity components of the ball.
        
        Returns:
            Tuple[float, float]: A tuple containing (velocity_x, velocity_y).
        """
        return (self.velocity_x, self.velocity_y)
        
    def set_velocity(self, velocity_x: float, velocity_y: float) -> None:
        """
        Set the ball's velocity components directly.
        
        Args:
            velocity_x (float): New horizontal velocity.
            velocity_y (float): New vertical velocity.
        """
        self.velocity_x = velocity_x
        self.velocity_y = velocity_y