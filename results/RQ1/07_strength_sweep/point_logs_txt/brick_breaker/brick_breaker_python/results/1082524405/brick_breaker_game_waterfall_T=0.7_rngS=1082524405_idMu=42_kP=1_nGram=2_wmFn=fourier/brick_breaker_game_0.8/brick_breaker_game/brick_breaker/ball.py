"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking.
"""

from typing import Tuple


class Ball:
    """
    Represents the ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """

    def __init__(self, x: float, y: float, radius: float = 10.0, speed_x: float = 5.0, speed_y: float = -5.0):
        """
        Initialize a new Ball instance.
        
        Args:
            x: Initial x-coordinate of the ball's center
            y: Initial y-coordinate of the ball's center
            radius: Radius of the ball (default: 10.0)
            speed_x: Initial horizontal speed (default: 5.0)
            speed_y: Initial vertical speed (default: -5.0)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y

    def move(self) -> None:
        """
        Update the ball's position based on its current speed.
        
        This method modifies the ball's x and y coordinates.
        """
        self.x += self.speed_x
        self.y += self.speed_y

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction based on the surface it hit.
        
        Args:
            direction: String indicating the bounce direction ('horizontal' or 'vertical')
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y
        else:
            raise ValueError("Direction must be 'horizontal' or 'vertical'")
            
    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding rectangle of the ball.
        
        Returns:
            Tuple of (x, y, width, height) representing the ball's rectangle
        """
        diameter = self.radius * 2
        return (self.x - self.radius, self.y - self.radius, diameter, diameter)