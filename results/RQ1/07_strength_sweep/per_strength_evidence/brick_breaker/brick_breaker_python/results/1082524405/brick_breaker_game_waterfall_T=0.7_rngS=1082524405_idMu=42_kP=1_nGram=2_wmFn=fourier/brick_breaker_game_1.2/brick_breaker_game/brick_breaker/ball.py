"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

from typing import Tuple


class Ball:
    """
    Represents a ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """

    def __init__(self, x: float, y: float, radius: float = 10.0):
        """
        Initialize a new Ball instance.
        
        Args:
            x (float): Initial x-coordinate of the ball's center
            y (float): Initial y-coordinate of the ball's center
            radius (float): Radius of the ball, defaults to 10.0
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.dx = 0.0
        self.dy = 0.0
        
    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method should be called each frame to animate the ball's movement.
        """
        self.x += self.dx
        self.y += self.dy
        
    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal (bool): If True, reverse the horizontal velocity
            vertical (bool): If True, reverse the vertical velocity
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy
            
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the ball.
        
        Returns:
            Tuple[float, float]: A tuple containing (x, y) coordinates of the ball's center
        """
        return (self.x, self.y)
        
    def set_position(self, x: float, y: float) -> None:
        """
        Set the position of the ball.
        
        Args:
            x (float): New x-coordinate for the ball's center
            y (float): New y-coordinate for the ball's center
        """
        self.x = x
        self.y = y
        
    def get_velocity(self) -> Tuple[float, float]:
        """
        Get the current velocity of the ball.
        
        Returns:
            Tuple[float, float]: A tuple containing (dx, dy) velocity components
        """
        return (self.dx, self.dy)
        
    def set_velocity(self, dx: float, dy: float) -> None:
        """
        Set the velocity of the ball.
        
        Args:
            dx (float): New horizontal velocity
            dy (float): New vertical velocity
        """
        self.dx = dx
        self.dy = dy