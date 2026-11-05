"""
Bird entity for the Flappy Bird game.
Handles position, velocity, gravity, flapping, and boundary checking.
"""

from typing import Tuple


class Bird:
    """Represents the bird character in the Flappy Bird game."""
    
    def __init__(self, x: float, y: float, width: int, height: int, 
                 flap_impulse: float = -8.0, gravity: float = 0.5):
        """
        Initialize a new Bird instance.
        
        Args:
            x: Initial x-coordinate
            y: Initial y-coordinate
            width: Width of the bird
            height: Height of the bird
            flap_impulse: Vertical velocity change when flapping
            gravity: Acceleration due to gravity
        """
        self.x: float = x
        self.y: float = y
        self.vy: float = 0.0
        self.width: int = width
        self.height: int = height
        self.alive: bool = True
        self.collided: bool = False
        self.flap_impulse: float = flap_impulse
        self.gravity: float = gravity
    
    def flap(self) -> None:
        """
        Make the bird flap its wings, applying an upward impulse.
        """
        self.vy = self.flap_impulse
    
    def apply_gravity(self, g: float) -> None:
        """
        Apply gravity to the bird's vertical velocity.
        
        Args:
            g: Gravity acceleration
        """
        self.vy += g
    
    def update_position(self) -> None:
        """
        Update the bird's position based on its current velocity.
        """
        self.y += self.vy
    
    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Calculate the bounding box coordinates of the bird.
        
        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left: float = self.x
        top: float = self.y
        right: float = self.x + self.width
        bottom: float = self.y + self.height
        return (left, top, right, bottom)
    
    def reset(self, x: float, y: float) -> None:
        """
        Reset the bird to a new position with default state.
        
        Args:
            x: New x-coordinate
            y: New y-coordinate
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False