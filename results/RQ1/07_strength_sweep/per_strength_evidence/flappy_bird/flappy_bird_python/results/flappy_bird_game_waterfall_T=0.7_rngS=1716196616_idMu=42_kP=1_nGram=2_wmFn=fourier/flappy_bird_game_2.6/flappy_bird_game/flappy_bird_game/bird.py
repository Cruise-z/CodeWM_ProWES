"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Bird entity with position, velocity, and physics."""

    def __init__(self, x: float, y: float, width: int, height: int, 
                 flap_impulse: float = 8.0, gravity: float = 0.5):
        """Initialize bird with position, size, and physics parameters.
        
        Args:
            x: Initial x position
            y: Initial y position
            width: Bird width
            height: Bird height
            flap_impulse: Velocity change when flapping
            gravity: Acceleration applied downward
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

    def flap(self) -> None:
        """Apply upward impulse to bird."""
        if self.alive and not self.collided:
            self.vy = -self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """Apply gravity to bird's velocity.
        
        Args:
            g: Gravity acceleration
        """
        if self.alive and not self.collided:
            self.vy += g

    def update_position(self) -> None:
        """Update bird's position based on velocity."""
        if self.alive and not self.collided:
            self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """Get bird's bounding box coordinates.
        
        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)

    def reset(self, x: float, y: float) -> None:
        """Reset bird to initial state at given position.
        
        Args:
            x: New x position
            y: New y position
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False