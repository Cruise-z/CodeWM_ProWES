"""
Bird entity for the Flappy Bird game.
Handles position, velocity, gravity, flapping, and boundaries.
"""

from typing import Tuple


class Bird:
    """Represents the bird in the Flappy Bird game."""

    def __init__(self, x: float, y: float, width: int, height: int, 
                 flap_impulse: float = 8.0, gravity: float = 0.5):
        """
        Initialize the bird with position, size, and physics properties.
        
        Args:
            x: Initial x-coordinate
            y: Initial y-coordinate
            width: Bird width
            height: Bird height
            flap_impulse: Velocity change when flapping
            gravity: Gravity acceleration
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.vy = 0.0  # Vertical velocity
        self.alive = True
        self.collided = False
        self.flap_impulse = flap_impulse
        self.gravity = gravity

    def flap(self) -> None:
        """
        Apply a flap impulse to the bird.
        This reduces vertical velocity to make the bird rise.
        """
        self.vy = self.vy - self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """
        Apply gravity to the bird's vertical velocity.
        
        Args:
            g: Gravity acceleration
        """
        self.vy = self.vy + g

    def update_position(self) -> None:
        """
        Update the bird's position based on its vertical velocity.
        """
        self.y = self.y + self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Calculate the bird's bounding box.
        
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
            x: New x-coordinate
            y: New y-coordinate
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False