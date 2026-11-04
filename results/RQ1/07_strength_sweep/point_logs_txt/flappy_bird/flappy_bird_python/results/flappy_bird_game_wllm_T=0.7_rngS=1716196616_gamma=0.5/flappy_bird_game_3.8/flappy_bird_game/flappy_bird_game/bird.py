"""
Bird entity for the Flappy Bird game.
Handles position, velocity, physics, and state management.
"""

from typing import Tuple


class Bird:
    """Represents the bird character in the Flappy Bird game."""

    def __init__(self, x: float, y: float, width: int, height: int,
                 flap_impulse: float = 8.0, gravity: float = 0.5):
        """
        Initialize the bird with position, size, and physics properties.

        Args:
            x: Initial x-coordinate
            y: Initial y-coordinate
            width: Width of the bird
            height: Height of the bird
            flap_impulse: Vertical velocity applied when flapping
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
        Apply an upward impulse to the bird.
        This simulates the bird flapping its wings.
        """
        self.vy = -self.flap_impulse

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