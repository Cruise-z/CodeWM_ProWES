"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Represents the bird in the Flappy Bird game.
    
    The bird has physical properties like position, velocity, and size.
    It responds to gravity and flap actions.
    """

    def __init__(self, x: float, y: float, width: int, height: int, 
                 flap_impulse: float = -8.0):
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
        self.vx = 0.0
        self.vy = 0.0
        self.width = width
        self.height = height
        self.alive = True
        self.collided = False
        self.flap_impulse = flap_impulse

    def flap(self) -> None:
        """Apply a flap impulse to the bird.
        
        Only applies the impulse if the bird is alive and hasn't already flapped.
        """
        if self.alive and not self.collided:
            self.vy = self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """Apply gravity to the bird's vertical velocity.
        
        Args:
            g: Gravity acceleration
        """
        if self.alive and not self.collided:
            self.vy += g

    def update_position(self) -> None:
        """Update the bird's position based on its velocity."""
        if self.alive and not self.collided:
            self.x += self.vx
            self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """Calculate the bounding box of the bird.
        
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
        """Reset the bird to initial state at a new position.
        
        Args:
            x: New horizontal position
            y: New vertical position
        """
        self.x = x
        self.y = y
        self.vx = 0.0
        self.vy = 0.0
        self.alive = True
        self.collided = False