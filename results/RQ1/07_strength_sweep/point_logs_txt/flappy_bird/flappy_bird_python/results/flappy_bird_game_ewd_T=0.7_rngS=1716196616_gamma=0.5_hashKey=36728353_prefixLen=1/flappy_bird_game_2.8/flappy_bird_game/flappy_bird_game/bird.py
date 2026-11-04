"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Bird entity with position, velocity, and physics."""

    def __init__(self, x: float, y: float, width: int, height: int, 
                 flap_impulse: float = 8.0) -> None:
        """Initialize bird with position and dimensions.
        
        Args:
            x: Initial horizontal position
            y: Initial vertical position
            width: Bird width
            height: Bird height
            flap_impulse: Vertical velocity change on flap
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.width = width
        self.height = height
        self.alive = True
        self.collided = False
        self.flap_impulse = flap_impulse

    def flap(self) -> None:
        """Apply upward impulse to bird."""
        if self.alive:
            self.vy = -self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """Apply gravity to bird velocity.
        
        Args:
            g: Gravity constant
        """
        if self.alive:
            self.vy += g

    def update_position(self) -> None:
        """Update bird position based on velocity."""
        if self.alive:
            self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """Calculate bounding box coordinates.
        
        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)

    def reset(self, x: float, y: float) -> None:
        """Reset bird to initial state.
        
        Args:
            x: New horizontal position
            y: New vertical position
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False