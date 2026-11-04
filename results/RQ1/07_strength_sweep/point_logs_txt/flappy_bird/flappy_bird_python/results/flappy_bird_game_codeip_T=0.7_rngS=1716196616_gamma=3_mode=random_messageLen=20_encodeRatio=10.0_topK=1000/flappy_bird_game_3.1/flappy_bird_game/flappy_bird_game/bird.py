"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Represents the bird in the Flappy Bird game."""

    def __init__(self, x: float, y: float, width: int, height: int, flap_impulse: float):
        """
        Initialize a new Bird instance.

        Args:
            x: Initial x-coordinate of the bird
            y: Initial y-coordinate of the bird
            width: Width of the bird
            height: Height of the bird
            flap_impulse: Vertical velocity change when flapping
        """
        self.x: float = x
        self.y: float = y
        self.vy: float = 0.0
        self.width: int = width
        self.height: int = height
        self.alive: bool = True
        self.collided: bool = False
        self.flap_impulse: float = flap_impulse

    def flap(self) -> None:
        """
        Make the bird flap, applying an upward impulse.
        """
        if self.alive:
            self.vy = self.flap_impulse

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
        Update the bird's position based on its vertical velocity.
        """
        if self.alive:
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