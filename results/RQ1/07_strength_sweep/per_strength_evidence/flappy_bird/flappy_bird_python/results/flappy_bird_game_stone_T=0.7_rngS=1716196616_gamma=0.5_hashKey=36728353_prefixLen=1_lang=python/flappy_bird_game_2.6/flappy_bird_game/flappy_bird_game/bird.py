"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Bird entity with position, velocity, and physics."""

    def __init__(self, x: float, y: float, width: int, height: int, 
                 flap_impulse: float = 8.0, gravity: float = 0.5):
        """
        Initialize bird with position and dimensions.

        Args:
            x: Initial horizontal position
            y: Initial vertical position
            width: Bird width
            height: Bird height
            flap_impulse: Vertical velocity change on flap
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
        Apply gravity to update vertical velocity.

        Args:
            g: Gravity acceleration
        """
        self.vy += g

    def flap(self) -> None:
        """
        Make the bird flap, reversing vertical velocity.
        """
        self.vy = -self.flap_impulse

    def update_position(self) -> None:
        """
        Update bird position based on current velocity.
        """
        self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Get bounding box coordinates (left, top, right, bottom).

        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left = self.x - self.width / 2
        top = self.y - self.height / 2
        right = self.x + self.width / 2
        bottom = self.y + self.height / 2
        return (left, top, right, bottom)

    def reset(self, x: float, y: float) -> None:
        """
        Reset bird to initial state at given position.

        Args:
            x: New horizontal position
            y: New vertical position
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False