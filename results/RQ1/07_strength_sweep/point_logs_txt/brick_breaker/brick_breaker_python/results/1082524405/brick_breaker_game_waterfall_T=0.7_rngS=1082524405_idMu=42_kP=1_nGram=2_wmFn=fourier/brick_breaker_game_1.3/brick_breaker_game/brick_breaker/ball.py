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
    and interacts with other game elements like the paddle and bricks.
    """

    def __init__(self, x: float, y: float, radius: float = 10.0, 
                 speed: float = 5.0, angle: float = 0.0):
        """
        Initialize a new Ball instance.
        
        Args:
            x (float): Initial x-coordinate of the ball.
            y (float): Initial y-coordinate of the ball.
            radius (float): Radius of the ball (default: 10.0).
            speed (float): Movement speed of the ball (default: 5.0).
            angle (float): Initial movement angle in radians (default: 0.0).
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed = speed
        self.angle = angle
        
        # Velocity components
        self.vx = speed * math.cos(angle)
        self.vy = speed * math.sin(angle)

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method updates the ball's x and y coordinates according to
        its current velocity vector.
        """
        self.x += self.vx
        self.y += self.vy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal (bool): If True, reverse the horizontal velocity.
            vertical (bool): If True, reverse the vertical velocity.
        """
        if horizontal:
            self.vx = -self.vx
        if vertical:
            self.vy = -self.vy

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
            Tuple[float, float]: A tuple containing (vx, vy) velocity components.
        """
        return (self.vx, self.vy)

    def set_velocity(self, vx: float, vy: float) -> None:
        """
        Set the velocity of the ball.
        
        Args:
            vx (float): New horizontal velocity.
            vy (float): New vertical velocity.
        """
        self.vx = vx
        self.vy = vy

    def get_speed(self) -> float:
        """
        Get the current speed of the ball.
        
        Returns:
            float: The magnitude of the ball's velocity.
        """
        return math.sqrt(self.vx**2 + self.vy**2)

    def set_speed(self, speed: float) -> None:
        """
        Set the speed of the ball while maintaining direction.
        
        Args:
            speed (float): New speed value.
        """
        current_speed = self.get_speed()
        if current_speed > 0:
            scale = speed / current_speed
            self.vx *= scale
            self.vy *= scale
        else:
            # If speed is zero, set default direction
            self.vx = speed
            self.vy = 0