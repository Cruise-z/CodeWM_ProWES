"""
Bird entity for the Flappy Bird game.
Handles position, velocity, gravity, flap mechanics, and boundaries.
"""

from typing import Tuple


class Bird:
    """
    Represents the bird character in the Flappy Bird game.
    
    Attributes:
        x (float): Horizontal position of the bird
        y (float): Vertical position of the bird
        vy (float): Vertical velocity of the bird
        width (int): Width of the bird bounding box
        height (int): Height of the bird bounding box
        alive (bool): Whether the bird is alive
        collided (bool): Whether the bird has collided
        flap_impulse (float): Vertical velocity impulse applied when flapping
    """
    
    def __init__(self, x: float, y: float, width: int, height: int, 
                 flap_impulse: float = -8.0):
        """
        Initialize a new Bird instance.
        
        Args:
            x (float): Initial horizontal position
            y (float): Initial vertical position
            width (int): Width of the bird
            height (int): Height of the bird
            flap_impulse (float): Vertical velocity impulse when flapping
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
        Apply upward impulse to the bird.
        This simulates the bird flapping its wings.
        """
        self.vy = self.flap_impulse
    
    def apply_gravity(self, gravity: float) -> None:
        """
        Apply gravity to increase the bird's downward velocity.
        
        Args:
            gravity (float): Gravity constant to apply
        """
        self.vy += gravity
    
    def update_position(self) -> None:
        """
        Update the bird's position based on its current velocity.
        """
        self.x += 0  # Horizontal movement is handled elsewhere
        self.y += self.vy
    
    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the bird.
        
        Returns:
            Tuple[float, float, float, float]: (left, top, right, bottom) coordinates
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
            x (float): New horizontal position
            y (float): New vertical position
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False