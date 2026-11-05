"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Represents the bird in the Flappy Bird game."""

    def __init__(self, x: float, y: float, width: int, height: int):
        """
        Initialize a new Bird instance.

        Args:
            x: Initial horizontal position
            y: Initial vertical position
            width: Bird width
            height: Bird height
        """
        self.x: float = x
        self.y: float = y
        self.vy: float = 0.0
        self.width: int = width
        self.height: int = height
        self.alive: bool = True
        self.collided: bool = False
        self.flap_impulse: float = 8.0

    def flap(self) -> None:
        """
        Apply an upward impulse to the bird.
        """
        self.vy = -self.flap_impulse

    def apply_gravity(self, gravity: float) -> None:
        """
        Apply gravity to the bird's vertical velocity.

        Args:
            gravity: Gravity constant to apply
        """
        self.vy += gravity

    def update_position(self) -> None:
        """
        Update the bird's position based on its current velocity.
        """
        self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Calculate the bounding box of the bird.

        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left: float = self.x
        top: float = self.y
        right: float = self.x + self.width
        bottom: float = self.y + self.height
        return (left, top, right, bottom)

    def reset(self, x: float, y: float) -> None:
        """
        Reset the bird to its initial state.

        Args:
            x: New horizontal position
            y: New vertical position
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False