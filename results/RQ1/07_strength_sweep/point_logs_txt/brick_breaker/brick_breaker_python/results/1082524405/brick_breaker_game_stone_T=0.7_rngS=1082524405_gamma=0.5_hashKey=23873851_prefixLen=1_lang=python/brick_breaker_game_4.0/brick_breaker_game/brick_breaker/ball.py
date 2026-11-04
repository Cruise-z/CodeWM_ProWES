"""Ball entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off surfaces.
    """

    def __init__(self, x: float, y: float, radius: float = 10.0, 
                 color: Tuple[int, int, int] = (255, 255, 255)) -> None:
        """Initialize the ball with position, size, and color.
        
        Args:
            x: Initial x-coordinate of the ball's center
            y: Initial y-coordinate of the ball's center
            radius: Radius of the ball (default: 10.0)
            color: RGB color tuple for the ball (default: white)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.color = color
        
        # Movement properties
        self.dx = 0.0  # Horizontal velocity
        self.dy = 0.0  # Vertical velocity
        
        # Bounding rectangle for collision detection
        self.rect = pygame.Rect(x - radius, y - radius, radius * 2, radius * 2)

    def move(self) -> None:
        """Update the ball's position based on its velocity."""
        self.x += self.dx
        self.y += self.dy
        
        # Update the bounding rectangle
        self.rect.x = int(self.x - self.radius)
        self.rect.y = int(self.y - self.radius)

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Change the ball's direction based on collision.
        
        Args:
            horizontal: If True, reverse horizontal velocity
            vertical: If True, reverse vertical velocity
        """
        if horizontal:
            self.dx *= -1
        if vertical:
            self.dy *= -1

    def set_velocity(self, dx: float, dy: float) -> None:
        """Set the ball's velocity.
        
        Args:
            dx: Horizontal velocity
            dy: Vertical velocity
        """
        self.dx = dx
        self.dy = dy

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the ball.
        
        Returns:
            A tuple containing (x, y) coordinates of the ball's center
        """
        return (self.x, self.y)

    def get_rect(self) -> pygame.Rect:
        """Get the ball's bounding rectangle.
        
        Returns:
            A pygame.Rect representing the ball's boundaries
        """
        return self.rect