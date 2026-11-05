"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which represents the ball in the game,
handling its position, movement, and bouncing behavior.
"""

from typing import Tuple


class Ball:
    """
    Represents a ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off surfaces.
    """

    def __init__(self, x: float, y: float, radius: float = 10.0, speed_x: float = 3.0, speed_y: float = -3.0) -> None:
        """
        Initialize a new Ball instance.
        
        Args:
            x: Initial x-coordinate of the ball's center
            y: Initial y-coordinate of the ball's center
            radius: Radius of the ball (default: 10.0)
            speed_x: Initial horizontal speed (default: 3.0)
            speed_y: Initial vertical speed (default: -3.0)
        """
        self.x: float = x
        self.y: float = y
        self.radius: float = radius
        self.speed_x: float = speed_x
        self.speed_y: float = speed_y

    def move(self) -> None:
        """
        Update the ball's position based on its speed.
        
        This method modifies the ball's x and y coordinates by adding
        the respective speed values.
        """
        self.x += self.speed_x
        self.y += self.speed_y

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction based on the surface it hit.
        
        Args:
            direction: String indicating which axis to reverse
                      ("horizontal" or "vertical")
        """
        if direction == "horizontal":
            self.speed_x = -self.speed_x
        elif direction == "vertical":
            self.speed_y = -self.speed_y