"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Represents the bird in the Flappy Bird game."""

    def __init__(self, x: float, y: float, width: int, height: int, flap_impulse: float = -8.0):
        """
        Initialize a new Bird instance.

        Args:
            x: Initial horizontal position
            y: Initial vertical position
            width: Width of the bird
            height: Height of the bird
            flap_impulse: Vertical velocity applied when flapping
        """
        self.x = x
        self.y = y
        self.vx = 0.0
        self.vy = 0.0
        self.width = width
        self.height = height
        self.alive = True
        self.collided = False
        self.flap_impulse = flap_impulse

    def flap(self) -> None:
        """
        Apply a flap impulse to the bird.
        This changes the vertical velocity to a positive value.
        """
        self.vy = self.flap_impulse

    def apply_gravity(self, gravity: float) -> None:
        """
        Apply gravity to the bird's vertical velocity.

        Args:
            gravity: Gravity constant to apply
        """
        self.vy += gravity

    def update_position(self) -> None:
        """Update the bird's position based on its velocity."""
        self.x += self.vx
        self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the bird.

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
        Reset the bird to a new position with default state.

        Args:
            x: New horizontal position
            y: New vertical position
        """
        self.x = x
        self.y = y
        self.vx = 0.0
        self.vy = 0.0
        self.alive = True
        self.collided = False