"""
Bird entity for the Flappy Bird game.
Handles position, velocity, gravity, flapping, and boundaries.
"""

from typing import Tuple


class Bird:
    """
    Bird entity with physics and state management.
    
    Attributes:
        x (float): Horizontal position
        y (float): Vertical position
        vy (float): Vertical velocity
        width (int): Bird width
        height (int): Bird height
        alive (bool): Whether bird is alive
        collided (bool): Whether bird has collided
        flap_impulse (float): Velocity change on flap
    """
    
    def __init__(self, x: float, y: float, width: int, height: int, 
                 flap_impulse: float = 8.0):
        """
        Initialize bird with position and dimensions.
        
        Args:
            x (float): Initial horizontal position
            y (float): Initial vertical position
            width (int): Bird width
            height (int): Bird height
            flap_impulse (float): Velocity change when flapping (default: 8.0)
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.width = width
        self.height = height
        self.alive = True
        self.collided = False
        self.flap_impulse = flap_impulse
    
    def flap(self) -> None:
        """
        Make the bird flap, applying upward impulse.
        """
        if self.alive:
            self.vy = -self.flap_impulse
    
    def apply_gravity(self, gravity: float) -> None:
        """
        Apply gravity to increase vertical velocity.
        
        Args:
            gravity (float): Gravity acceleration
        """
        if self.alive:
            self.vy += gravity
    
    def update_position(self) -> None:
        """
        Update bird position based on current velocity.
        """
        if self.alive:
            self.y += self.vy
    
    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the bird.
        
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
        Reset bird to initial state at given position.
        
        Args:
            x (float): New horizontal position
            y (float): New vertical position
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False