"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Represents the bird entity in the Flappy Bird game.
    
    The bird has position, velocity, and physics properties including
    gravity, flap impulse, and collision boundaries.
    """

    def __init__(self, x: float, y: float, width: int, height: int, 
                 flap_impulse: float = 8.0, gravity: float = 0.5):
        """Initialize the bird with position and physical properties.
        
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
        self.width = width
        self.height = height
        self.vy = 0.0
        self.flap_impulse = flap_impulse
        self.gravity = gravity
        self.alive = True
        self.collided = False

    def flap(self) -> None:
        """Apply a flap impulse to the bird, changing its vertical velocity."""
        self.vy = self.vy - self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """Apply gravity to the bird's vertical velocity.
        
        Args:
            g: Gravity acceleration
        """
        self.vy = self.vy + g

    def update_position(self) -> None:
        """Update the bird's position based on its current velocity."""
        self.x = self.x
        self.y = self.y + self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """Calculate the bird's bounding box coordinates.
        
        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)

    def reset(self, x: float, y: float) -> None:
        """Reset the bird to a new position with default state.
        
        Args:
            x: New horizontal position
            y: New vertical position
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False