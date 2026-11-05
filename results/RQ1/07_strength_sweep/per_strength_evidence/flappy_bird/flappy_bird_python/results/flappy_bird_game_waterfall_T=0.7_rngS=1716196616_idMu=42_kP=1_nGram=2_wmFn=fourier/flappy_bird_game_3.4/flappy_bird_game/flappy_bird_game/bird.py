"""Bird entity for Flappy Bird game."""

from typing import Tuple


class Bird:
    """Represents the bird in the Flappy Bird game."""

    def __init__(self, x: float, y: float, width: int, height: int, flap_impulse: float = -8.0):
        """Initialize a new Bird instance.
        
        Args:
            x: Initial x-coordinate of the bird
            y: Initial y-coordinate of the bird
            width: Width of the bird
            height: Height of the bird
            flap_impulse: Vertical velocity change when flapping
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
        """Apply a flap impulse to the bird if it's alive."""
        if self.alive and not self.collided:
            self.vy = self.flap_impulse

    def apply_gravity(self, gravity: float) -> None:
        """Apply gravity to the bird's vertical velocity.
        
        Args:
            gravity: The gravitational acceleration
        """
        if self.alive and not self.collided:
            self.vy += gravity

    def update_position(self) -> None:
        """Update the bird's position based on its vertical velocity."""
        if self.alive and not self.collided:
            self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """Get the bounding box coordinates of the bird.
        
        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)

    def reset(self, x: float, y: float) -> None:
        """Reset the bird to initial conditions.
        
        Args:
            x: New x-coordinate
            y: New y-coordinate
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False