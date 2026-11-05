"""
Bird entity for the Flappy Bird game.
Handles position, velocity, physics, and state management.
"""

from typing import Tuple


class Bird:
    """Represents the bird character in the Flappy Bird game."""

    def __init__(self, x: float, y: float, width: int, height: int, flap_impulse: float = 8.0):
        """
        Initialize a new Bird instance.

        Args:
            x: Initial horizontal position
            y: Initial vertical position
            width: Bird width
            height: Bird height
            flap_impulse: Vertical velocity impulse applied when flapping
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.vy = 0.0  # Vertical velocity
        self.alive = True
        self.collided = False
        self.flap_impulse = flap_impulse

    def flap(self) -> None:
        """
        Apply an upward impulse to the bird.
        This simulates the bird flapping its wings.
        """
        if self.alive:
            self.vy = -self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """
        Apply gravity to the bird's vertical velocity.

        Args:
            g: Gravity constant
        """
        if self.alive:
            self.vy += g

    def update_position(self) -> None:
        """
        Update the bird's vertical position based on its current velocity.
        """
        if self.alive:
            self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Calculate the bounding box coordinates of the bird.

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
        Reset the bird to initial state at given position.

        Args:
            x: New horizontal position
            y: New vertical position
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False