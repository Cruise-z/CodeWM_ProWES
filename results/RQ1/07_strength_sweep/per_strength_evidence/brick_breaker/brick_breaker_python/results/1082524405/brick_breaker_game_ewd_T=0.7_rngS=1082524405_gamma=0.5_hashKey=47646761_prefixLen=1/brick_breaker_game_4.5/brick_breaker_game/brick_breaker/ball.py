"""
Ball module for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

import math
from typing import Tuple


class Ball:
    """
    Represents a ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """

    def __init__(self, x: float, y: float, radius: float = 10.0) -> None:
        """
        Initialize a new ball.
        
        Args:
            x: Initial x-coordinate of the ball's center
            y: Initial y-coordinate of the ball's center
            radius: Radius of the ball (default: 10.0)
        """
        self.x = x
        self.y = y
        self.radius = radius
        
        # Movement velocity (pixels per frame)
        self.velocity_x = 0.0
        self.velocity_y = 0.0
        
        # Initial velocity (can be set after instantiation)
        self._initial_velocity_x = 0.0
        self._initial_velocity_y = 0.0

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method should be called every frame to animate the ball.
        """
        self.x += self.velocity_x
        self.y += self.velocity_y

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction by reversing velocity components.
        
        Args:
            horizontal: If True, reverse the horizontal velocity
            vertical: If True, reverse the vertical velocity
        """
        if horizontal:
            self.velocity_x = -self.velocity_x
        if vertical:
            self.velocity_y = -self.velocity_y

    def start_moving(self, speed: float = 5.0) -> None:
        """
        Start the ball moving with a given speed.
        
        Args:
            speed: Speed at which the ball should move (default: 5.0)
        """
        # Set initial velocity at a 45-degree angle
        angle = math.radians(45)
        self._initial_velocity_x = speed * math.cos(angle)
        self._initial_velocity_y = -speed * math.sin(angle)
        self.velocity_x = self._initial_velocity_x
        self.velocity_y = self._initial_velocity_y

    def reset_position(self, x: float, y: float) -> None:
        """
        Reset the ball's position to a new location.
        
        Args:
            x: New x-coordinate
            y: New y-coordinate
        """
        self.x = x
        self.y = y
        self.velocity_x = self._initial_velocity_x
        self.velocity_y = self._initial_velocity_y

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the ball.
        
        Returns:
            A tuple containing (x, y) coordinates of the ball's center
        """
        return (self.x, self.y)

    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding rectangle of the ball.
        
        Returns:
            A tuple representing (left, top, width, height) of the ball's bounding box
        """
        diameter = self.radius * 2
        return (self.x - self.radius, self.y - self.radius, diameter, diameter)