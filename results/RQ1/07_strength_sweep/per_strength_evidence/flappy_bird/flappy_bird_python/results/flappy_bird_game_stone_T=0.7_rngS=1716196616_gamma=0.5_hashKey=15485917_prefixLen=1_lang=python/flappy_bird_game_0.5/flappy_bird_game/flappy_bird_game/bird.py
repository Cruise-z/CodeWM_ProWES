"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Represents the bird in the Flappy Bird game.
    
    The bird has physical properties like position, velocity, and size.
    It responds to gravity and flapping actions.
    """
    
    def __init__(self, x: float, y: float, width: int, height: int, 
                 flap_impulse: float = 8.0, gravity: float = 0.5):
        """Initialize the bird with position, size, and physics properties.
        
        Args:
            x: Initial x-coordinate of the bird's center
            y: Initial y-coordinate of the bird's center
            width: Width of the bird
            height: Height of the bird
            flap_impulse: Vertical velocity change when flapping
            gravity: Acceleration due to gravity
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
        self.gravity = gravity
        
    def flap(self) -> None:
        """Apply an upward impulse to the bird."""
        if self.alive and not self.collided:
            self.vy = -self.flap_impulse
            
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
        left = self.x - self.width / 2
        top = self.y - self.height / 2
        right = self.x + self.width / 2
        bottom = self.y + self.height / 2
        return (left, top, right, bottom)
        
    def reset(self, x: float, y: float) -> None:
        """Reset the bird to a new position and clear its state.
        
        Args:
            x: New x-coordinate
            y: New y-coordinate
        """
        self.x = x
        self.y = y
        self.vx = 0.0
        self.vy = 0.0
        self.collided = False
        self.alive = True