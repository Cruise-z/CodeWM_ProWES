"""Bird entity for the Flappy Bird game.

This module implements the Bird class which handles the physics and state
of the bird character including position, velocity, gravity, and flapping.
"""

from typing import Tuple


class Bird:
    """Represents the bird in the Flappy Bird game.
    
    The bird has physical properties like position and velocity, and
    behaviors like flapping and applying gravity.
    """

    def __init__(self, x: float, y: float, width: int, height: int, 
                 flap_impulse: float = -8.0) -> None:
        """Initialize a new Bird instance.
        
        Args:
            x: Initial horizontal position
            y: Initial vertical position
            width: Bird width
            height: Bird height
            flap_impulse: Vertical velocity change when flapping
        """
        self.x: float = x
        self.y: float = y
        self.width: int = width
        self.height: int = height
        self.vy: float = 0.0
        self.flap_impulse: float = flap_impulse
        self.alive: bool = True
        self.collided: bool = False

    def flap(self) -> None:
        """Apply a flap impulse to the bird, changing its vertical velocity."""
        if self.alive:
            self.vy = self.flap_impulse

    def apply_gravity(self, gravity: float) -> None:
        """Apply gravity to increase the bird's vertical velocity.
        
        Args:
            gravity: Gravitational acceleration
        """
        if self.alive:
            self.vy += gravity

    def update_position(self) -> None:
        """Update the bird's position based on its current velocity."""
        if self.alive:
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
        self.vy = 0.0
        self.alive = True
        self.collided = False