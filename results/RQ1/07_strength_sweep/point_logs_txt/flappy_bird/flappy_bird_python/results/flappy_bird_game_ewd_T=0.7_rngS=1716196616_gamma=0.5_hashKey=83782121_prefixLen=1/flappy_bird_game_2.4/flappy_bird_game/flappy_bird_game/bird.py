"""
Bird entity for the Flappy Bird game.
Contains the Bird class with position, velocity, physics, and collision handling.
"""

from typing import Tuple


class Bird:
    """
    Bird entity with physics and collision properties.
    
    Attributes:
        x (float): Horizontal position
        y (float): Vertical position
        vy (float): Vertical velocity
        width (int): Bird width
        height (int): Bird height
        alive (bool): Whether bird is alive
        collided (bool): Whether bird has collided
        flap_impulse (float): Vertical velocity impulse applied on flap
    """

    def __init__(self, x: float, y: float, width: int, height: int, 
                 flap_impulse: float = 8.0):
        """
        Initialize a new Bird instance.
        
        Args:
            x (float): Initial horizontal position
            y (float): Initial vertical position
            width (int): Bird width
            height (int): Bird height
            flap_impulse (float): Vertical velocity impulse on flap (default 8.0)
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
        Apply upward impulse to bird.
        """
        self.vy = -self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """
        Apply gravity to bird's vertical velocity.
        
        Args:
            g (float): Gravity constant
        """
        self.vy += g

    def update_position(self) -> None:
        """
        Update bird's position based on current velocity.
        """
        self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Get bounding box coordinates of the bird.
        
        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        return (
            self.x,
            self.y,
            self.x + self.width,
            self.y + self.height
        )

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