"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking.
"""

from typing import Optional


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game window boundaries.
    """
    
    def __init__(self, x: float, y: float, width: int = 100, height: int = 10) -> None:
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 100)
            height: Height of the paddle (default: 10)
        """
        self.x: float = x
        self.y: float = y
        self.width: int = width
        self.height: int = height
        self.speed: int = 8  # Movement speed
    
    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += direction * self.speed
    
    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the paddle.
        
        Returns:
            A tuple containing (left, top, right, bottom) coordinates
        """
        left: float = self.x
        top: float = self.y
        right: float = self.x + self.width
        bottom: float = self.y + self.height
        
        return (left, top, right, bottom)
    
    def clamp_to_bounds(self, min_x: float, max_x: float) -> None:
        """
        Keep the paddle within horizontal bounds.
        
        Args:
            min_x: Minimum allowed x-coordinate
            max_x: Maximum allowed x-coordinate
        """
        # Clamp x position to stay within bounds
        self.x = max(min_x, min(self.x, max_x - self.width))
    
    def reset_position(self, x: float, y: float) -> None:
        """
        Reset the paddle to a specific position.
        
        Args:
            x: New x-coordinate
            y: New y-coordinate
        """
        self.x = x
        self.y = y


def get_paddle_bounds(paddle: Paddle) -> Tuple[float, float, float, float]:
    """
    Helper function to get paddle bounds (alternative to calling method directly).
    
    Args:
        paddle: The paddle instance
        
    Returns:
        A tuple containing (left, top, right, bottom) coordinates
    """
    return paddle.get_bounds()