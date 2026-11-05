"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Bird entity with physics and state management."""

    def __init__(self, x: float, y: float, width: int, height: int, flap_impulse: float = -8.0):
        """
        Initialize a new Bird instance.

        Args:
            x: Initial horizontal position
            y: Initial vertical position
            width: Bird width
            height: Bird height
            flap_impulse: Vertical velocity impulse applied when flapping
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
        Apply a flap impulse to the bird.
        This changes the vertical velocity upward.
        """
        self.vy = self.flap_impulse

    def apply_gravity(self, gravity: float) -> None:
        """
        Apply gravity to increase downward velocity.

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