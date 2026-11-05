"""Brick entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed when hit by the ball.
    """

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20,
                 color: Tuple[int, int, int] = (255, 255, 255), points: int = 10):
        """Initialize the brick with position, size, appearance, and score value.
        
        Args:
            x: Initial x-coordinate of the brick's top-left corner
            y: Initial y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 75)
            height: Height of the brick (default: 20)
            color: RGB color tuple for the brick (default: white)
            points: Points awarded when the brick is destroyed (default: 10)
        """
        self.width = width
        self.height = height
        self.color = color
        self.points = points
        
        # Position
        self.x = x
        self.y = y
        
        # State: True if the brick is still active, False if destroyed
        self.active = True
        
        # Create a rect for collision detection
        self.rect = pygame.Rect(x, y, width, height)

    def destroy(self) -> None:
        """Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be visible or interactable.
        """
        self.active = False

    def is_active(self) -> bool:
        """Check if the brick is still active (not destroyed).
        
        Returns:
            True if the brick is active, False otherwise
        """
        return self.active

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the brick.
        
        Returns:
            A tuple containing the x and y coordinates of the brick's top-left corner
        """
        return (self.x, self.y)