"""
Bird entity for the Flappy Bird game.
Contains physics and state management for the bird.
"""

from typing import Tuple


class Bird:
    """Represents the bird in the Flappy Bird game."""
    
    def __init__(self, x: float, y: float, width: int, height: int, 
                 flap_impulse: float = 5.0, vy: float = 0.0):
        """
        Initialize a new Bird instance.
        
        Args:
            x: Initial x position
            y: Initial y position
            width: Bird width
            height: Bird height
            flap_impulse: Velocity change when flapping
            vy: Initial vertical velocity
        """
        self.x = x
        self.y = y
        self.vy = vy
        self.width = width
        self.height = height
        self.alive = True
        self.collided = False
        self.flap_impulse = flap_impulse
    
    def apply_gravity(self, g: float) -> None:
        """
        Apply gravity to the bird's vertical velocity.
        
        Args:
            g: Gravity constant
        """
        self.vy += g
    
    def flap(self) -> None:
        """
        Make the bird flap, changing its vertical velocity.
        """
        self.vy = self.vy - self.flap_impulse
    
    def update_position(self) -> None:
        """
        Update the bird's position based on its velocity.
        """
        self.y += self.vy
    
    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bird's bounding box coordinates.
        
        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)
    
    def reset(self, x: float, y: float) -> None:
        """
        Reset the bird to initial state at given position.
        
        Args:
            x: New x position
            y: New y position
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False