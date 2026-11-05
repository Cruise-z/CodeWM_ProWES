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

    def __init__(self, x: float, y: float, width: int, height: int):
        """
        Initialize bird with position and size.
        
        Args:
            x (float): Initial horizontal position
            y (float): Initial vertical position
            width (int): Bird width
            height (int): Bird height
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.width = width
        self.height = height
        self.alive = True
        self.collided = False
        self.flap_impulse = 8.0

    def flap(self) -> None:
        """
        Apply flap impulse to bird.
        Reduces vertical velocity (upward movement).
        """
        self.vy = self.vy - self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """
        Apply gravity to bird.
        
        Args:
            g (float): Gravity constant
        """
        self.vy = self.vy + g

    def update_position(self) -> None:
        """
        Update bird position based on velocity.
        """
        self.y = self.y + self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Calculate bounding box coordinates.
        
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