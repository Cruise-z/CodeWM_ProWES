"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Represents the bird in the Flappy Bird game.
    
    The bird has physical properties like position, velocity, and size.
    It responds to flapping actions and gravity, and can collide with
    boundaries and pipes.
    """

    def __init__(self, x: float, y: float, width: int, height: int, 
                 flap_impulse: float = -8.0) -> None:
        """Initialize a new Bird instance.
        
        Args:
            x: Initial horizontal position
            y: Initial vertical position
            width: Width of the bird
            height: Height of the bird
            flap_impulse: Vertical velocity change when flapping
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.flap_impulse = flap_impulse
        
        # Physical state
        self.vy = 0.0  # Vertical velocity
        self.alive = True
        self.collided = False

    def flap(self) -> None:
        """Apply a flap impulse to the bird, changing its vertical velocity."""
        if self.alive:
            self.vy = self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """Apply gravity to the bird's vertical velocity.
        
        Args:
            g: Gravity acceleration
        """
        if self.alive:
            self.vy += g

    def update_position(self) -> None:
        """Update the bird's position based on its vertical velocity."""
        if self.alive:
            self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """Calculate the bounding box of the bird.
        
        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)

    def reset(self, x: float, y: float) -> None:
        """Reset the bird to initial state at a given position.
        
        Args:
            x: New horizontal position
            y: New vertical position
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False