"""Bird entity for Flappy Bird game."""

from typing import Tuple


class Bird:
    """Represents the bird character in the Flappy Bird game."""

    def __init__(self, x: float, y: float, width: int, height: int, 
                 flap_impulse: float = 8.0, gravity: float = 0.5):
        """Initialize the bird with position, size, and physics parameters.
        
        Args:
            x: Initial x-coordinate of the bird
            y: Initial y-coordinate of the bird
            width: Width of the bird bounding box
            height: Height of the bird bounding box
            flap_impulse: Velocity change when bird flaps
            gravity: Acceleration applied downward each frame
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
        """Apply an upward impulse to the bird."""
        self.vy = self.vy - self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """Apply gravity to the bird's vertical velocity.
        
        Args:
            g: Gravity acceleration to apply
        """
        self.vy = self.vy + g

    def update_position(self) -> None:
        """Update the bird's position based on its velocity."""
        self.y = self.y + self.vy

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
        """Reset the bird to initial state at specified position.
        
        Args:
            x: New x-coordinate
            y: New y-coordinate
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False