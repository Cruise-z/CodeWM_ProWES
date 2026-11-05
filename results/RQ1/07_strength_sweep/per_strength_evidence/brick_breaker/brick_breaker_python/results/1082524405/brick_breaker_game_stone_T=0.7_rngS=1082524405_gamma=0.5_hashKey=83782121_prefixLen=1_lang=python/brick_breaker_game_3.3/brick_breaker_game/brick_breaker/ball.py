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
    and interacts with bricks and the paddle.
    """

    def __init__(self, x: float, y: float, radius: float = 10.0, speed: float = 5.0):
        """
        Initialize a new Ball instance.
        
        Args:
            x (float): Initial x-coordinate of the ball.
            y (float): Initial y-coordinate of the ball.
            radius (float): Radius of the ball. Defaults to 10.0.
            speed (float): Speed of the ball. Defaults to 5.0.
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed = speed
        
        # Direction vector (normalized)
        self.dx = 1.0
        self.dy = -1.0
        
        # Velocity components
        self.velocity_x = self.dx * self.speed
        self.velocity_y = self.dy * self.speed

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
            horizontal (bool): If True, reverse the horizontal direction.
            vertical (bool): If True, reverse the vertical direction.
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
        Set the position of the ball.
        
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

    def set_velocity(self, vx: float, vy: float) -> None:
        """
        Set the velocity of the ball.
        
        Args:
            vx (float): New x-velocity.
            vy (float): New y-velocity.
        """
        self.velocity_x = vx
        self.velocity_y = vy

    def reset(self, x: float, y: float) -> None:
        """
        Reset the ball to a specific position with default direction.
        
        Args:
            x (float): X-coordinate to reset to.
            y (float): Y-coordinate to reset to.
        """
        self.set_position(x, y)
        self.set_velocity(self.dx * self.speed, self.dy * self.speed)