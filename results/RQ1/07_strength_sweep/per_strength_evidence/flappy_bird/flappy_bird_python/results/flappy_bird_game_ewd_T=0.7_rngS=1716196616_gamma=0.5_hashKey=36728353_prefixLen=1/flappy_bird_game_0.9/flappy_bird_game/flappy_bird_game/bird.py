"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Bird entity with position, velocity, and physics."""

    def __init__(self, x: float, y: float, width: int, height: int, 
                 flap_impulse: float = 8.0, gravity: float = 0.5):
        """
        Initialize the bird with position, size, and physics properties.
        
        Args:
            x: Initial x position
            y: Initial y position
            width: Bird width
            height: Bird height
            flap_impulse: Velocity change when flapping
            gravity: Gravity acceleration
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
        self.gravity = gravity

    def flap(self) -> None:
        """Apply flap impulse to the bird."""
        self.vy = self.vy - self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """
        Apply gravity to the bird's vertical velocity.
        
        Args:
            g: Gravity acceleration
        """
        self.vy = self.vy + g

    def update_position(self) -> None:
        """Update bird position based on velocity."""
        self.x = self.x + self.vx
        self.y = self.y + self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Calculate bird bounding box coordinates.
        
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
        Reset bird to initial state at given position.
        
        Args:
            x: New x position
            y: New y position
        """
        self.x = x
        self.y = y
        self.vx = 0.0
        self.vy = 0.0
        self.alive = True
        self.collided = False