"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

from typing import Tuple


class Ball:
    """
    Represents the ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off surfaces
    including the paddle, walls, and bricks.
    """

    def __init__(self, x: float, y: float, radius: float, speed_x: float = 5.0, speed_y: float = 5.0):
        """
        Initialize a new Ball instance.
        
        Args:
            x (float): Initial x-coordinate of the ball.
            y (float): Initial y-coordinate of the ball.
            radius (float): Radius of the ball.
            speed_x (float): Horizontal speed of the ball. Defaults to 5.0.
            speed_y (float): Vertical speed of the ball. Defaults to 5.0.
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y

    def move(self) -> None:
        """
        Update the ball's position based on its current speed.
        
        This method updates the ball's x and y coordinates by adding
        the respective speed values to them.
        """
        self.x += self.speed_x
        self.y += self.speed_y

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction based on the collision surface.
        
        Args:
            direction (str): The surface that caused the bounce.
                             Expected values are 'horizontal', 'vertical',
                             'top', 'bottom', 'left', 'right'.
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y
        elif direction == 'top' or direction == 'bottom':
            self.speed_y = -self.speed_y
        elif direction == 'left' or direction == 'right':
            self.speed_x = -self.speed_x