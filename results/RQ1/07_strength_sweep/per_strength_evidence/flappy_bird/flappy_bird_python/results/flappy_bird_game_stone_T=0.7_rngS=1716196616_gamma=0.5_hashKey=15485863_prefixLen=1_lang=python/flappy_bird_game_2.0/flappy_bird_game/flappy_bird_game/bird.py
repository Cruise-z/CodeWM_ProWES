"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Represents the bird in the Flappy Bird game."""
    
    def __init__(self, x: float, y: float, width: int = 34, height: int = 24,
                 flap_impulse: float = 8.0, gravity: float = 0.5):
        """
        Initialize a new Bird instance.
        
        Args:
            x: Initial x-coordinate of the bird
            y: Initial y-coordinate of the bird
            width: Width of the bird sprite
            height: Height of the bird sprite
            flap_impulse: Vertical velocity applied when flapping
            gravity: Acceleration due to gravity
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
        self.vy = -self.flap_impulse
        
    def apply_gravity(self, g: float) -> None:
        """
        Apply gravity to the bird's vertical velocity.
        
        Args:
            g: Gravity acceleration
        """
        self.vy += g
        
    def update_position(self) -> None:
        """Update the bird's position based on its velocity."""
        self.y += self.vy
        
    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Calculate the bounding box coordinates of the bird.
        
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
        Reset the bird to initial state at given position.
        
        Args:
            x: New x-coordinate
            y: New y-coordinate
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False