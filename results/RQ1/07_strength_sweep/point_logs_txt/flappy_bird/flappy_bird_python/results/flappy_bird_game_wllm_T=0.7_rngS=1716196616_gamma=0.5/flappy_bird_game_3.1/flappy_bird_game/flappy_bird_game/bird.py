"""
Bird entity for the Flappy Bird game.
Handles position, velocity, physics, and state management.
"""

from typing import Tuple


class Bird:
    """Represents the bird character in the Flappy Bird game."""

    def __init__(self, x: float = 100, y: float = 300, width: int = 30, height: int = 30,
                 flap_impulse: float = 8.0, gravity: float = 0.5):
        """
        Initialize the bird with default or provided parameters.

        Args:
            x: Initial horizontal position
            y: Initial vertical position
            width: Width of the bird
            height: Height of the bird
            flap_impulse: Velocity change on flap
            gravity: Gravity constant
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
        """
        Apply a flap impulse to the bird.
        This changes the vertical velocity upward.
        """
        self.vy = -self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """
        Apply gravity to the bird's vertical velocity.

        Args:
            g: Gravity constant
        """
        self.vy += g

    def update_position(self) -> None:
        """
        Update the bird's position based on its current velocity.
        """
        self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Calculate the bounding box coordinates of the bird.

        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left = self.x - self.width / 2
        top = self.y - self.height / 2
        right = self.x + self.width / 2
        bottom = self.y + self.height / 2
        return (left, top, right, bottom)

    def reset(self, x: float, y: float) -> None:
        """
        Reset the bird to a new position with default state.

        Args:
            x: New horizontal position
            y: New vertical position
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False

    def hits_boundary(self, world_height: int) -> bool:
        """
        Check if the bird hits the top or bottom boundary.

        Args:
            world_height: Height of the game world

        Returns:
            True if the bird hits a boundary, False otherwise
        """
        bounds = self.bounds()
        return bounds[1] < 0 or bounds[3] > world_height

    def hits_pipe(self, pipe, world_height: int) -> bool:
        """
        Check if the bird collides with a pipe.

        Args:
            pipe: Pipe object to check collision with
            world_height: Height of the game world

        Returns:
            True if collision occurs, False otherwise
        """
        bird_bounds = self.bounds()
        gap_top, gap_bottom = pipe.gap_bounds()
        
        # Check if bird is within the pipe's horizontal range
        if (bird_bounds[0] < pipe.x + pipe.width and 
            bird_bounds[2] > pipe.x):
            
            # Check if bird is above the gap or below the gap
            if (bird_bounds[3] < gap_top or 
                bird_bounds[1] > gap_bottom):
                return True
        
        return False