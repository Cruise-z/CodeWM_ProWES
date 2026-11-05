"""
Bird entity for the Flappy Bird game.
Handles position, velocity, physics, and state management.
"""

from typing import Tuple


class Bird:
    """Represents the bird in the Flappy Bird game."""
    
    def __init__(self, x: float, y: float, width: int, height: int, 
                 flap_impulse: float = 8.0, gravity: float = 0.5):
        """
        Initialize the bird with position, size, and physics properties.
        
        Args:
            x: Initial horizontal position
            y: Initial vertical position
            width: Bird width
            height: Bird height
            flap_impulse: Vertical velocity change on flap
            gravity: Acceleration due to gravity
        """
        self.x: float = x
        self.y: float = y
        self.vy: float = 0.0
        self.width: int = width
        self.height: int = height
        self.alive: bool = True
        self.collided: bool = False
        self.flap_impulse: float = flap_impulse
        self.gravity: float = gravity
    
    def flap(self) -> None:
        """
        Apply a flap impulse to the bird.
        Reduces vertical velocity to make the bird jump upward.
        """
        self.vy = -self.flap_impulse
    
    def apply_gravity(self, g: float) -> None:
        """
        Apply gravity to the bird's vertical velocity.
        
        Args:
            g: Gravity acceleration
        """
        self.vy += g
    
    def update_position(self) -> None:
        """
        Update the bird's position based on its current velocity.
        """
        self.x += 0  # Horizontal movement is handled by game logic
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
        Reset the bird to initial state at given position.
        
        Args:
            x: New horizontal position
            y: New vertical position
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False