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
            x: Initial x-coordinate of the bird's center
            y: Initial y-coordinate of the bird's center
            width: Width of the bird
            height: Height of the bird
            flap_impulse: Vertical velocity applied when flapping
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.vy = 0.0  # Vertical velocity
        self.flap_impulse = flap_impulse
        self.alive = True
        self.collided = False

    def apply_gravity(self, g: float) -> None:
        """
        Apply gravity to the bird's vertical velocity.

        Args:
            g: Gravity constant
        """
        self.vy += g

    def flap(self) -> None:
        """
        Make the bird flap, applying an upward impulse to its velocity.
        """
        self.vy = -self.flap_impulse

    def update_position(self) -> None:
        """
        Update the bird's position based on its current vertical velocity.
        """
        self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Calculate the bounding box coordinates of the bird.

        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left = self.x - self.width / 2
        top = self.y - self.height / 2
        right = self.x + self.width / 2
        bottom = self.y + self.height / 2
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