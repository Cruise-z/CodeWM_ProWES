"""
Bird entity for the Flappy Bird game.
Contains physics and state management for the bird.
"""

from typing import Tuple


class Bird:
    """
    Bird entity with physics and state.
    
    Attributes:
        x (float): Horizontal position
        y (float): Vertical position
        vy (float): Vertical velocity
        width (int): Bird width
        height (int): Bird height
        alive (bool): Whether bird is alive
        collided (bool): Whether bird has collided
        flap_impulse (float): Vertical velocity applied on flap
    """

    def __init__(self, x: float, y: float, width: int, height: int,
                 flap_impulse: float = 8.0):
        """
        Initialize bird with position and size.
        
        Args:
            x (float): Initial horizontal position
            y (float): Initial vertical position
            width (int): Bird width
            height (int): Bird height
            flap_impulse (float): Vertical velocity applied on flap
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
        self.vy = -self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """
        Apply gravity to the bird's vertical velocity.
        
        Args:
            g (float): Gravity constant
        """
        self.vy += g

    def update_position(self) -> None:
        """
        Update bird's vertical position based on velocity.
        """
        self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the bird.
        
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