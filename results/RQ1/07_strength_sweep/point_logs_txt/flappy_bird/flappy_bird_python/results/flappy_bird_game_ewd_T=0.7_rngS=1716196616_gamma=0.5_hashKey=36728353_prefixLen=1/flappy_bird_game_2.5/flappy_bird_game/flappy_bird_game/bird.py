"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Bird entity with position, velocity, and physics."""

    def __init__(self, x: float, y: float, width: int, height: int):
        """Initialize bird with position and dimensions."""
        self.x: float = x
        self.y: float = y
        self.vy: float = 0.0
        self.width: int = width
        self.height: int = height
        self.alive: bool = True
        self.collided: bool = False
        self.flap_impulse: float = 8.0

    def flap(self) -> None:
        """Apply flap impulse to bird."""
        self.vy = self.vy - self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """Apply gravity to bird velocity."""
        self.vy = self.vy + g

    def update_position(self) -> None:
        """Update bird position based on velocity."""
        self.y = self.y + self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Get bird bounding box coordinates.
        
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
        Reset bird to initial state at given position.
        
        Args:
            x: New x coordinate
            y: New y coordinate
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False