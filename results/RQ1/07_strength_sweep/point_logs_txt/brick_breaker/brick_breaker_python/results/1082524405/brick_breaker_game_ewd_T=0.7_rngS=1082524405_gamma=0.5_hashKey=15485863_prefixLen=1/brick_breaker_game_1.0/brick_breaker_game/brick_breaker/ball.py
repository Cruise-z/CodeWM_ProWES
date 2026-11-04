"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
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
            x (float): Initial x-coordinate of the ball's center.
            y (float): Initial y-coordinate of the ball's center.
            radius (float): Radius of the ball (default: 10.0).
            speed_x (float): Horizontal speed of the ball (default: 5.0).
            speed_y (float): Vertical speed of the ball (default: -5.0).
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y

    def move(self) -> None:
        """
        Update the ball's position based on its current speed.
        
        This method modifies the ball's x and y coordinates by adding
        the respective speed values to them.
        """
        self.x += self.speed_x
        self.y += self.speed_y

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction based on the collision type.
        
        Args:
            direction (str): The direction of the bounce ('horizontal' or 'vertical').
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
            Tuple[float, float, float, float]: A tuple representing 
            (left, top, width, height) of the ball's bounding box.
        """
        return (self.x - self.radius, self.y - self.radius, 
                self.radius * 2, self.radius * 2)