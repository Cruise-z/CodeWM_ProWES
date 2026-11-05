"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking within the game.
"""

from typing import Tuple


class Ball:
    """
    Represents the ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off surfaces
    including the paddle, walls, and bricks.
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
        self.dx = 0.0  # Horizontal velocity
        self.dy = 0.0  # Vertical velocity
        
    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method updates the ball's x and y coordinates by adding
        the current velocity values (dx and dy).
        """
        self.x += self.dx
        self.y += self.dy
        
    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Reverse the ball's direction based on collision type.
        
        Args:
            horizontal (bool): If True, reverse horizontal velocity (dx)
            vertical (bool): If True, reverse vertical velocity (dy)
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy
            
    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the ball's bounding rectangle for collision detection.
        
        Returns:
            Tuple[float, float, float, float]: (x, y, width, height) 
            representing the ball's bounding box
        """
        return (self.x - self.radius, self.y - self.radius, 
                self.radius * 2, self.radius * 2)
                
    def reset_position(self, x: float, y: float) -> None:
        """
        Reset the ball's position to specified coordinates.
        
        Args:
            x (float): New x-coordinate for the ball
            y (float): New y-coordinate for the ball
        """
        self.x = x
        self.y = y