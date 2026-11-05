"""Bird entity for the Flappy Bird game.

This module implements the Bird class which handles the physics and state
of the bird character including position, velocity, gravity, and flapping.
"""

from typing import Tuple


class Bird:
    """Represents the bird in the Flappy Bird game.

    The bird has physical properties like position and velocity, and
    behavioral aspects like flapping and collision detection.
    """

    def __init__(self, x: float, y: float, width: int, height: int, 
                 flap_impulse: float = -8.0) -> None:
        """Initialize a new Bird instance.

        Args:
            x: Initial horizontal position
            y: Initial vertical position
            width: Bird width in pixels
            height: Bird height in pixels
            flap_impulse: Vertical velocity change when flapping
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.flap_impulse = flap_impulse
        
        # Physics state
        self.vy = 0.0  # Vertical velocity
        
        # Game state
        self.alive = True
        self.collided = False

    def flap(self) -> None:
        """Apply a flap impulse to the bird.

        This changes the bird's vertical velocity upward.
        """
        if self.alive:
            self.vy = self.flap_impulse

    def apply_gravity(self, gravity: float) -> None:
        """Apply gravity to the bird's vertical velocity.

        Args:
            gravity: Gravity acceleration to apply
        """
        if self.alive:
            self.vy += gravity

    def update_position(self) -> None:
        """Update the bird's position based on its current velocity."""
        if self.alive:
            self.y += self.vy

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