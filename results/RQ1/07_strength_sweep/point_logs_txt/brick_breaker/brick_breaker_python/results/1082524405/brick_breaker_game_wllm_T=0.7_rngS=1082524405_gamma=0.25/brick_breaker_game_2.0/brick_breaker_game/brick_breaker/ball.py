"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking within the game.
"""

from typing import Tuple


class Ball:
    """
    Represents a ball in the Brick Breaker game.
    
    The ball moves around the game screen and bounces off surfaces
    including the paddle, bricks, and walls.
    """

    def __init__(self, x: float, y: float, radius: int = 10) -> None:
        """
        Initialize a new Ball instance.
        
        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            radius: Radius of the ball (default: 10)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.dx = 3.0  # Horizontal velocity
        self.dy = -3.0  # Vertical velocity
        
    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method updates the ball's x and y coordinates according to
        its current horizontal (dx) and vertical (dy) velocities.
        """
        self.x += self.dx
        self.y += self.dy
        
    def bounce(self, collider) -> None:
        """
        Handle bouncing behavior when the ball collides with an object.
        
        Args:
            collider: Object that the ball collided with (e.g., paddle, brick, wall)
        """
        # Simple bounce logic - reverse vertical direction
        self.dy = -self.dy