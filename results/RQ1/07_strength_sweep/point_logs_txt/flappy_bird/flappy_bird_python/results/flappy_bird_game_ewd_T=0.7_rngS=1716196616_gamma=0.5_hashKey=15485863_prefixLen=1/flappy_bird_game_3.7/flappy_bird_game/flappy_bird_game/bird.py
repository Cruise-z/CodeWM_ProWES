"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Bird entity with position, velocity, and physics."""

    def __init__(self, x: float, y: float, width: int, height: int, flap_impulse: float = -8.0):
        """Initialize bird with position, dimensions, and flap impulse."""
        self.x = x
        self.y = y
        self.vy = 0.0
        self.width = width
        self.height = height
        self.alive = True
        self.collided = False
        self.flap_impulse = flap_impulse

    def flap(self) -> None:
        """Apply flap impulse to bird's vertical velocity."""
        self.vy += self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """Apply gravity to bird's vertical velocity."""
        self.vy += g

    def update_position(self) -> None:
        """Update bird's position based on velocity."""
        self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """Calculate bird's bounding box coordinates (left, top, right, bottom)."""
        return (
            self.x,
            self.y,
            self.x + self.width,
            self.y + self.height
        )

    def reset(self, x: float, y: float) -> None:
        """Reset bird to initial state at given position."""
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False