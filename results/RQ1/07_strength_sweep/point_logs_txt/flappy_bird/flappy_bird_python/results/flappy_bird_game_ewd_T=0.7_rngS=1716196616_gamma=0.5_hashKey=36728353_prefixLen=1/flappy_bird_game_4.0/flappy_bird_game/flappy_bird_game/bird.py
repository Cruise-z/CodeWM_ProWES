"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Bird entity with position, velocity, and physics properties."""
    
    def __init__(self, x: float, y: float, width: int, height: int):
        """
        Initialize a Bird instance.
        
        Args:
            x: Initial x position
            y: Initial y position
            width: Bird width
            height: Bird height
        """
        self.x: float = x
        self.y: float = y
        self.vy: float = 0.0
        self.width: int = width
        self.height: int = height
        self.alive: bool = True
        self.collided: bool = False
        self.flap_impulse: float = -8.0
    
    def flap(self) -> None:
        """
        Apply a flap impulse to the bird.
        This changes the bird's vertical velocity.
        """
        self.vy = self.flap_impulse
    
    def apply_gravity(self, g: float) -> None:
        """
        Apply gravity to the bird's vertical velocity.
        
        Args:
            g: Gravity constant
        """
        self.vy += g
    
    def update_position(self) -> None:
        """
        Update the bird's position based on its vertical velocity.
        """
        self.y += self.vy
    
    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Calculate the bounding box coordinates of the bird.
        
        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left: float = self.x
        top: float = self.y
        right: float = self.x + self.width
        bottom: float = self.y + self.height
        return (left, top, right, bottom)
    
    def reset(self, x: float, y: float) -> None:
        """
        Reset the bird to initial state at a given position.
        
        Args:
            x: New x position
            y: New y position
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False