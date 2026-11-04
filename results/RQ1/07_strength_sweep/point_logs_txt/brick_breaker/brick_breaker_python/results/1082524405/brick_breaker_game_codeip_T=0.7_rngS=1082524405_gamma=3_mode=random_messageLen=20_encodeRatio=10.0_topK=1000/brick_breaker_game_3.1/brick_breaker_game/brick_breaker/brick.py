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
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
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
        
        # Brick state
        self.destroyed = False
        
        # Create a rect for collision detection
        self.rect = pygame.Rect(x, y, width, height)

    def destroy(self) -> None:
        """Mark the brick as destroyed.
        
        Once destroyed, the brick should not be rendered or participate in collisions.
        """
        self.destroyed = True

    def is_destroyed(self) -> bool:
        """Check if the brick has been destroyed.
        
        Returns:
            True if the brick is destroyed, False otherwise
        """
        return self.destroyed

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the brick.
        
        Returns:
            A tuple containing the x and y coordinates of the brick's top-left corner
        """
        return (self.x, self.y)