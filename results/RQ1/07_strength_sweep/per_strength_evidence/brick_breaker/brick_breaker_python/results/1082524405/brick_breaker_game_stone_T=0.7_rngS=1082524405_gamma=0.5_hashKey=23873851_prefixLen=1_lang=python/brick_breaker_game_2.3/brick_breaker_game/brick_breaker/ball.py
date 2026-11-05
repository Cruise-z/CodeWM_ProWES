"""Ball entity for the Brick Breaker game."""

import math
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off surfaces.
    """

    def __init__(self, x: float, y: float, radius: float = 10.0, speed: float = 5.0):
        """Initialize the ball with starting position and properties.
        
        Args:
            x: Initial x-coordinate of the ball center
            y: Initial y-coordinate of the ball center
            radius: Radius of the ball (default: 10.0)
            speed: Movement speed of the ball (default: 5.0)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed = speed
        self.dx = speed
        self.dy = -speed  # Start moving upward

    def move(self) -> None:
        """Move the ball by its velocity vector."""
        self.x += self.dx
        self.y += self.dy

    def bounce(self, direction: str) -> None:
        """Change the ball's direction upon collision.
        
        Args:
            direction: The direction of the bounce ('horizontal', 'vertical', or 'both')
        """
        if direction == 'horizontal':
            self.dx = -self.dx
        elif direction == 'vertical':
            self.dy = -self.dy
        elif direction == 'both':
            self.dx = -self.dx
            self.dy = -self.dy