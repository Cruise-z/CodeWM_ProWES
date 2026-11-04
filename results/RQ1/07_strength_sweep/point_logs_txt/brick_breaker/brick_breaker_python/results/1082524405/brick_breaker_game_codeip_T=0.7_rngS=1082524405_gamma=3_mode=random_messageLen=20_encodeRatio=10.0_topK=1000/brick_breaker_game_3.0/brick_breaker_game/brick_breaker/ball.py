"""Ball entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off surfaces.
    """

    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0,
                 speed_y: float = -5.0, color: Tuple[int, int, int] = (255, 255, 255)):
        """Initialize the ball with position, size, and movement properties.
        
        Args:
            x: Initial x-coordinate of the ball's center
            y: Initial y-coordinate of the ball's center
            radius: Radius of the ball (default: 10)
            speed_x: Horizontal speed of the ball (default: 5.0)
            speed_y: Vertical speed of the ball (default: -5.0)
            color: RGB color tuple for the ball (default: white)
        """
        self.radius = radius
        self.color = color
        
        # Position and velocity
        self.x = x
        self.y = y
        self.speed_x = speed_x
        self.speed_y = speed_y
        
        # Create a rect for collision detection
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    def move(self) -> None:
        """Update the ball's position based on its velocity."""
        self.x += self.speed_x
        self.y += self.speed_y
        
        # Update the rectangle position
        self.rect.x = int(self.x - self.radius)
        self.rect.y = int(self.y - self.radius)

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Reverse the ball's direction(s) based on the bounce parameters.
        
        Args:
            horizontal: If True, reverse the horizontal direction
            vertical: If True, reverse the vertical direction
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the ball.
        
        Returns:
            A tuple containing the x and y coordinates of the ball's center
        """
        return (self.x, self.y)