"""Ball entity for the brick breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""
    
    def __init__(self, x: float, y: float, radius: int = 10, speed_x: float = 5.0, speed_y: float = 5.0):
        """Initialize the ball.
        
        Args:
            x: Initial x position of the ball
            y: Initial y position of the ball
            radius: Radius of the ball
            speed_x: Initial horizontal speed
            speed_y: Initial vertical speed
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = speed_x
        self.speed_y = speed_y
        self.color = (255, 255, 255)  # White color
        
    def move(self) -> None:
        """Move the ball based on its current speed."""
        self.x += self.speed_x
        self.y += self.speed_y
        
    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Bounce the ball off surfaces.
        
        Args:
            horizontal: If True, reverse horizontal direction
            vertical: If True, reverse vertical direction
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y
            
    def get_rect(self) -> pygame.Rect:
        """Get the rectangular area of the ball.
        
        Returns:
            pygame.Rect: Rectangle representing the ball's position and size
        """
        return pygame.Rect(self.x - self.radius, self.y - self.radius, 
                          self.radius * 2, self.radius * 2)
                          
    def reset_position(self, x: float, y: float) -> None:
        """Reset the ball to a new position.
        
        Args:
            x: New x position
            y: New y position
        """
        self.x = x
        self.y = y