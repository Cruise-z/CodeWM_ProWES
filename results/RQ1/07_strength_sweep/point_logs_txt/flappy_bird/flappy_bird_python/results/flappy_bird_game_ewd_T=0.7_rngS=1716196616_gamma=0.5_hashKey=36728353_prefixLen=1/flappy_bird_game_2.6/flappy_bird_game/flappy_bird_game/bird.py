"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Bird entity with position, velocity, and physics."""

    def __init__(self, x: float, y: float, width: int, height: int, flap_impulse: float = 8.0):
        """
        Initialize the Bird.

        Args:
            x: Initial x position
            y: Initial y position
            width: Bird width
            height: Bird height
            flap_impulse: Velocity change when flapping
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
        """Apply a flap impulse to the bird."""
        self.vy = self.vy - self.flap_impulse

    def apply_gravity(self, gravity: float) -> None:
        """
        Apply gravity to the bird's vertical velocity.

        Args:
            gravity: Gravity constant to apply
        """
        self.vy = self.vy + gravity

    def update_position(self) -> None:
        """Update the bird's position based on its velocity."""
        self.y = self.y + self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the bird.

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
        Reset the bird to initial state at a given position.

        Args:
            x: New x position
            y: New y position
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False