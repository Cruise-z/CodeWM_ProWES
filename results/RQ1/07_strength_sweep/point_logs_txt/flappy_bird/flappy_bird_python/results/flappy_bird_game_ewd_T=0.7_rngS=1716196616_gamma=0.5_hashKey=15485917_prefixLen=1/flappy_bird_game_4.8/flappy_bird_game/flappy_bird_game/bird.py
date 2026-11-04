"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Represents the bird in the Flappy Bird game.
    
    The bird has physical properties like position, velocity, and size.
    It responds to gravity and flapping actions.
    """

    def __init__(self, x: float, y: float, width: int, height: int, 
                 flap_impulse: float = 8.0, gravity: float = 0.5):
        """Initialize a new Bird instance.
        
        Args:
            x: Initial horizontal position
            y: Initial vertical position
            width: Bird width
            height: Bird height
            flap_impulse: Vertical velocity change when flapping
            gravity: Acceleration due to gravity
        """
        self.x: float = x
        self.y: float = y
        self.vx: float = 0.0
        self.vy: float = 0.0
        self.width: int = width
        self.height: int = height
        self.alive: bool = True
        self.collided: bool = False
        self.flap_impulse: float = flap_impulse
        self.gravity: float = gravity

    def flap(self) -> None:
        """Apply an upward impulse to the bird."""
        self.vy = -self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """Apply gravity to the bird's vertical velocity.
        
        Args:
            g: Gravity acceleration
        """
        self.vy += g

    def update_position(self) -> None:
        """Update the bird's position based on its velocity."""
        self.x += self.vx
        self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """Calculate the bird's bounding box.
        
        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left: float = self.x
        top: float = self.y
        right: float = self.x + self.width
        bottom: float = self.y + self.height
        return (left, top, right, bottom)

    def reset(self, x: float, y: float) -> None:
        """Reset the bird to initial state at a given position.
        
        Args:
            x: New horizontal position
            y: New vertical position
        """
        self.x = x
        self.y = y
        self.vx = 0.0
        self.vy = 0.0
        self.collided = False
        self.alive = True