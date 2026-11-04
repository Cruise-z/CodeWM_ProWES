"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Bird entity with physics and state management."""

    def __init__(self, x: float, y: float, width: int, height: int, flap_impulse: float = 8.0):
        """
        Initialize the bird.

        Args:
            x: Initial x position
            y: Initial y position
            width: Bird width
            height: Bird height
            flap_impulse: Vertical velocity change on flap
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
        Make the bird flap, changing its vertical velocity.
        """
        if self.alive:
            self.vy = -self.flap_impulse

    def apply_gravity(self, gravity: float) -> None:
        """
        Apply gravity to the bird's vertical velocity.

        Args:
            gravity: Gravity constant to apply
        """
        if self.alive:
            self.vy += gravity

    def update_position(self) -> None:
        """
        Update the bird's position based on its vertical velocity.
        """
        if self.alive:
            self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bird's bounding box coordinates.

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
            x: New x position
            y: New y position
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False