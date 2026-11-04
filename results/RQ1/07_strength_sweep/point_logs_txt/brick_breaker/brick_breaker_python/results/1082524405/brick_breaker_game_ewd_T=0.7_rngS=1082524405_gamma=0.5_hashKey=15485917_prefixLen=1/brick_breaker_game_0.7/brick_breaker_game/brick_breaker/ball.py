"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking within the game world.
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
            x: Initial x-coordinate of the ball center
            y: Initial y-coordinate of the ball center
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
        
        This method modifies the ball's x and y coordinates by adding
        the respective speed values to them.
        """
        self.x += self.speed_x
        self.y += self.speed_y

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal: If True, reverse the horizontal speed
            vertical: If True, reverse the vertical speed
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y

    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding rectangle of the ball.
        
        Returns:
            A tuple representing the ball's rectangle (x, y, width, height)
            where x,y is the top-left corner and width/height are the diameter
        """
        diameter = 2 * self.radius
        return (self.x - self.radius, self.y - self.radius, diameter, diameter)