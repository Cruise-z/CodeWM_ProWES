"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

import math
from typing import Tuple


class Ball:
    """
    Represents a ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off surfaces according to
    physics rules. It has position, velocity, and radius attributes.
    """

    def __init__(self, x: float, y: float, radius: float = 10.0, 
                 velocity_x: float = 5.0, velocity_y: float = -5.0):
        """
        Initialize a new Ball instance.
        
        Args:
            x (float): Initial x-coordinate of the ball.
            y (float): Initial y-coordinate of the ball.
            radius (float): Radius of the ball (default: 10.0).
            velocity_x (float): Initial horizontal velocity (default: 5.0).
            velocity_y (float): Initial vertical velocity (default: -5.0).
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.velocity_x = velocity_x
        self.velocity_y = velocity_y

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method advances the ball's position by adding its velocity
        components to its current coordinates.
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
        Set the ball's position.
        
        Args:
            x (float): New x-coordinate.
            y (float): New y-coordinate.
        """
        self.x = x
        self.y = y

    def get_velocity(self) -> Tuple[float, float]:
        """
        Get the current velocity of the ball.
        
        Returns:
            Tuple[float, float]: A tuple containing (velocity_x, velocity_y).
        """
        return (self.velocity_x, self.velocity_y)

    def set_velocity(self, velocity_x: float, velocity_y: float) -> None:
        """
        Set the ball's velocity.
        
        Args:
            velocity_x (float): New horizontal velocity.
            velocity_y (float): New vertical velocity.
        """
        self.velocity_x = velocity_x
        self.velocity_y = velocity_y

    def get_radius(self) -> float:
        """
        Get the radius of the ball.
        
        Returns:
            float: The radius of the ball.
        """
        return self.radius

    def set_radius(self, radius: float) -> None:
        """
        Set the radius of the ball.
        
        Args:
            radius (float): New radius for the ball.
        """
        self.radius = radius