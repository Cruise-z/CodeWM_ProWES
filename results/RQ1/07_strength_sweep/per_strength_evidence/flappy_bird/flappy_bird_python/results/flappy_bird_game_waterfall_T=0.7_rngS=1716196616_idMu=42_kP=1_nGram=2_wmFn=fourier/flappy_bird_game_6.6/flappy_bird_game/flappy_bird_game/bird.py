"""
Bird entity for the Flappy Bird game.
Handles position, velocity, gravity, flapping, and boundaries.
"""

from typing import Tuple


class Bird:
    """
    Represents the bird character in the Flappy Bird game.
    
    Attributes:
        x (float): Horizontal position of the bird's left edge.
        y (float): Vertical position of the bird's top edge.
        vy (float): Vertical velocity of the bird.
        width (int): Width of the bird sprite.
        height (int): Height of the bird sprite.
        alive (bool): Whether the bird is alive.
        collided (bool): Whether the bird has collided.
        flap_impulse (float): Vertical velocity applied when flapping.
    """
    
    def __init__(self, x: float = 100, y: float = 300, width: int = 30, height: int = 30, 
                 flap_impulse: float = -8.0):
        """
        Initialize a new Bird instance.
        
        Args:
            x (float): Initial horizontal position. Defaults to 100.
            y (float): Initial vertical position. Defaults to 300.
            width (int): Width of the bird. Defaults to 30.
            height (int): Height of the bird. Defaults to 30.
            flap_impulse (float): Vertical velocity applied when flapping. Defaults to -8.0.
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.width = width
        self.height = height
        self.alive = True
        self.collided = False
        self.flap_impulse = flap_impulse
    
    def apply_gravity(self, g: float) -> None:
        """
        Apply gravity to the bird's vertical velocity.
        
        Args:
            g (float): Gravity acceleration.
        """
        self.vy += g
    
    def flap(self) -> None:
        """
        Make the bird flap, applying an upward impulse.
        """
        self.vy = self.flap_impulse
    
    def update_position(self) -> None:
        """
        Update the bird's position based on its velocity.
        """
        self.y += self.vy
    
    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the bird.
        
        Returns:
            Tuple[float, float, float, float]: (left, top, right, bottom) coordinates.
        """
        return (self.x, self.y, self.x + self.width, self.y + self.height)
    
    def reset(self, x: float = 100, y: float = 300) -> None:
        """
        Reset the bird to its initial state.
        
        Args:
            x (float): Reset horizontal position. Defaults to 100.
            y (float): Reset vertical position. Defaults to 300.
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False