"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Represents the bird in the Flappy Bird game."""

    def __init__(self, x: float, y: float, width: int, height: int, 
                 flap_impulse: float = 8.0, gravity: float = 0.5):
        """Initialize the bird with position, dimensions, and physics properties.
        
        Args:
            x: Initial x-coordinate of the bird's left edge
            y: Initial y-coordinate of the bird's top edge
            width: Width of the bird
            height: Height of the bird
            flap_impulse: Vertical velocity applied when flapping
            gravity: Acceleration due to gravity
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.vy = 0.0  # Vertical velocity
        self.alive = True
        self.collided = False
        self.flap_impulse = flap_impulse
        self.gravity = gravity

    def flap(self) -> None:
        """Apply an upward impulse to the bird."""
        if self.alive and not self.collided:
            self.vy = -self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """Apply gravity to the bird's vertical velocity.
        
        Args:
            g: Gravity acceleration
        """
        if self.alive and not self.collided:
            self.vy += g

    def update_position(self) -> None:
        """Update the bird's position based on its vertical velocity."""
        if self.alive and not self.collided:
            self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """Calculate the bounding box coordinates of the bird.
        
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
        """Reset the bird to initial state at given position.
        
        Args:
            x: New x-coordinate
            y: New y-coordinate
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False