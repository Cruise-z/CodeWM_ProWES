"""Brick entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed when hit by the ball.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20,
                 color: Tuple[int, int, int] = (255, 255, 255), health: int = 1):
        """Initialize the brick with position, size, appearance, and durability.
        
        Args:
            x: Initial x-coordinate of the brick's top-left corner
            y: Initial y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
            color: RGB color tuple for the brick (default: white)
            health: Number of hits required to destroy the brick (default: 1)
        """
        self.width = width
        self.height = height
        self.color = color
        self.health = health
        
        # Position
        self.x = x
        self.y = y
        
        # Create a rect for collision detection
        self.rect = pygame.Rect(x, y, width, height)
        
        # Track if the brick is destroyed
        self.destroyed = False

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.destroyed = True

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the brick.
        
        Returns:
            A tuple containing the x and y coordinates of the brick's top-left corner
        """
        return (self.x, self.y)