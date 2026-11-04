"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Represents the bird character in the Flappy Bird game."""

    def __init__(self, x: float = 100.0, y: float = 300.0, width: int = 30, height: int = 30,
                 flap_impulse: float = 8.0, gravity: float = 0.5):
        """
        Initialize a new Bird instance.

        Args:
            x: Initial x-coordinate of the bird
            y: Initial y-coordinate of the bird
            width: Width of the bird sprite
            height: Height of the bird sprite
            flap_impulse: Vertical velocity applied when flapping
            gravity: Acceleration due to gravity
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.width = width
        self.height = height
        self.alive = True
        self.collided = False
        self.flap_impulse = flap_impulse
        self.gravity = gravity

    def apply_gravity(self, g: float) -> None:
        """
        Apply gravity to the bird's vertical velocity.

        Args:
            g: Gravity acceleration value
        """
        self.vy += g

    def flap(self) -> None:
        """
        Make the bird flap, applying an upward impulse.
        """
        self.vy = -self.flap_impulse

    def update_position(self) -> None:
        """
        Update the bird's position based on its current velocity.
        """
        self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the bird.

        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left = self.x - self.width / 2
        top = self.y - self.height / 2
        right = self.x + self.width / 2
        bottom = self.y + self.height / 2
        return (left, top, right, bottom)

    def reset(self, x: float = 100.0, y: float = 300.0) -> None:
        """
        Reset the bird to its initial state.

        Args:
            x: New x-coordinate
            y: New y-coordinate
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False