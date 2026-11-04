"""
Bird entity for the Flappy Bird game.
Handles position, velocity, gravity, flapping, and boundaries.
"""

from typing import Tuple


class Bird:
    """Represents the bird character in the Flappy Bird game."""

    def __init__(self, x: float, y: float, width: int, height: int, flap_impulse: float = 8.0):
        """
        Initialize a new Bird instance.

        Args:
            x: Initial x-coordinate (left position)
            y: Initial y-coordinate (top position)
            width: Width of the bird
            height: Height of the bird
            flap_impulse: Vertical velocity change when flapping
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
        Apply a flap impulse to the bird, changing its vertical velocity.
        This simulates the bird "flapping" upward.
        """
        self.vy = self.vy - self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """
        Apply gravity to the bird, increasing its downward velocity.

        Args:
            g: Gravity constant to apply
        """
        self.vy = self.vy + g

    def update_position(self) -> None:
        """
        Update the bird's position based on its current velocity.
        """
        self.y = self.y + self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Calculate the bounding box coordinates of the bird.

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
        Reset the bird to a new position and clear its state.

        Args:
            x: New x-coordinate
            y: New y-coordinate
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False