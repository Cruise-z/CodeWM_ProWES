"""Ball entity for the brick breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""
    
    def __init__(self, x: float, y: float, radius: int = 10):
        """Initialize the ball with position and size.
        
        Args:
            x: Initial x coordinate of the ball center
            y: Initial y coordinate of the ball center
            radius: Radius of the ball (default: 10)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.velocity_x = 5.0
        self.velocity_y = -5.0
        self.color = (255, 255, 255)
    
    def move(self) -> None:
        """Update the ball's position based on its velocity."""
        self.x += self.velocity_x
        self.y += self.velocity_y
    
    def bounce(self, direction: str) -> None:
        """Change the ball's direction based on collision.
        
        Args:
            direction: Direction of bounce ('horizontal', 'vertical', or 'both')
        """
        if direction == 'horizontal':
            self.velocity_x = -self.velocity_x
        elif direction == 'vertical':
            self.velocity_y = -self.velocity_y
        elif direction == 'both':
            self.velocity_x = -self.velocity_x
            self.velocity_y = -self.velocity_y
    
    def get_rect(self) -> pygame.Rect:
        """Get the rectangular area occupied by the ball.
        
        Returns:
            pygame.Rect: Rectangle representing the ball's area
        """
        return pygame.Rect(
            self.x - self.radius,
            self.y - self.radius,
            self.radius * 2,
            self.radius * 2
        )
    
    def reset_position(self, x: float, y: float) -> None:
        """Reset the ball to a new position.
        
        Args:
            x: New x coordinate of the ball center
            y: New y coordinate of the ball center
        """
        self.x = x
        self.y = y