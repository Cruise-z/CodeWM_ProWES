"""Bird entity for Flappy Bird game."""

from typing import Tuple


class Bird:
    """Represents the bird in the Flappy Bird game."""

    def __init__(self, x: float = 50.0, y: float = 300.0, width: int = 30, height: int = 20,
                 flap_impulse: float = -8.0, gravity: float = 0.5):
        """
        Initialize a new Bird instance.

        Args:
            x: Initial horizontal position
            y: Initial vertical position
            width: Bird width
            height: Bird height
            flap_impulse: Vertical velocity change when flapping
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
            g: Gravity acceleration
        """
        self.vy += g

    def flap(self) -> None:
        """
        Make the bird flap, changing its vertical velocity.
        """
        self.vy = self.flap_impulse

    def update_position(self) -> None:
        """
        Update the bird's position based on its vertical velocity.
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

    def reset(self, x: float = 50.0, y: float = 300.0) -> None:
        """
        Reset the bird to initial state.

        Args:
            x: New horizontal position
            y: New vertical position
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False