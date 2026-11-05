"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Represents the bird entity in the Flappy Bird game.
    
    The bird has position, velocity, and physics properties.
    It responds to flapping and gravity, and can collide with boundaries and pipes.
    """

    def __init__(self, x: float, y: float, width: int = 34, height: int = 24,
                 flap_impulse: float = -8.0, gravity: float = 0.5):
        """Initialize the bird with position and default properties.
        
        Args:
            x: Initial horizontal position
            y: Initial vertical position
            width: Bird width in pixels
            height: Bird height in pixels
            flap_impulse: Vertical velocity change when flapping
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
        """Apply a flap impulse to the bird.
        
        This reduces the vertical velocity, simulating upward flight.
        """
        self.vy = self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """Apply gravity to the bird's vertical velocity.
        
        Args:
            g: Gravity acceleration to apply
        """
        self.vy += g

    def update_position(self) -> None:
        """Update the bird's position based on its vertical velocity."""
        self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """Calculate the bounding box coordinates of the bird.
        
        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)

    def reset(self, x: float, y: float) -> None:
        """Reset the bird to initial state at given position.
        
        Args:
            x: New horizontal position
            y: New vertical position
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False