"""
Ball entity for the brick breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

from typing import Tuple


class Ball:
    """
    Represents the ball in the brick breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """

    def __init__(self, x: float, y: float, radius: float, speed_x: float = 5.0, speed_y: float = 5.0) -> None:
        """
        Initialize a new ball.
        
        Args:
            x: Initial x coordinate of the ball's center
            y: Initial y coordinate of the ball's center
            radius: Radius of the ball
            speed_x: Initial horizontal speed (default: 5.0)
            speed_y: Initial vertical speed (default: 5.0)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y
        
    def move(self) -> None:
        """
        Move the ball by its current speed.
        
        Updates the ball's position based on its velocity.
        """
        self.x += self.speed_x
        self.y += self.speed_y
        
    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal: If True, reverse the horizontal direction
            vertical: If True, reverse the vertical direction
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y
            
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the ball.
        
        Returns:
            A tuple containing (x, y) coordinates of the ball's center
        """
        return (self.x, self.y)
        
    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the ball.
        
        Returns:
            A tuple containing (left, top, right, bottom) coordinates
        """
        left = self.x - self.radius
        top = self.y - self.radius
        right = self.x + self.radius
        bottom = self.y + self.radius
        return (left, top, right, bottom)