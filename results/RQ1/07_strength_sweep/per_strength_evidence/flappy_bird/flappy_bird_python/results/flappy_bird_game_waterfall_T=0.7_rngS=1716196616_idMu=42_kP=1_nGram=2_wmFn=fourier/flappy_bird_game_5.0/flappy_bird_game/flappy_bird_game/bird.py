"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Represents the bird character in the Flappy Bird game.
    
    Attributes:
        x (float): The x-coordinate of the bird's position.
        y (float): The y-coordinate of the bird's position.
        vy (float): The vertical velocity of the bird.
        width (int): The width of the bird sprite.
        height (int): The height of the bird sprite.
        alive (bool): Whether the bird is currently alive.
        collided (bool): Whether the bird has collided with something.
        flap_impulse (float): The vertical velocity applied when flapping.
    """
    
    def __init__(self, 
                 x: float = 100.0, 
                 y: float = 300.0, 
                 width: int = 30, 
                 height: int = 30,
                 flap_impulse: float = -8.0):
        """Initialize a new Bird instance.
        
        Args:
            x (float): Initial x-coordinate.
            y (float): Initial y-coordinate.
            width (int): Width of the bird.
            height (int): Height of the bird.
            flap_impulse (float): Vertical velocity applied when flapping.
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.width = width
        self.height = height
        self.alive = True
        self.collided = False
        self.flap_impulse = flap_impulse
    
    def apply_gravity(self, g: float) -> None:
        """Apply gravity to the bird's vertical velocity.
        
        Args:
            g (float): Gravity acceleration.
        """
        self.vy += g
    
    def flap(self) -> None:
        """Make the bird flap, applying an upward impulse."""
        self.vy = self.flap_impulse
    
    def update_position(self) -> None:
        """Update the bird's position based on its velocity."""
        self.y += self.vy
    
    def bounds(self) -> Tuple[float, float, float, float]:
        """Get the bounding box coordinates of the bird.
        
        Returns:
            Tuple[float, float, float, float]: (left, top, right, bottom) coordinates.
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)
    
    def reset(self, x: float, y: float) -> None:
        """Reset the bird to a new position with initial state.
        
        Args:
            x (float): New x-coordinate.
            y (float): New y-coordinate.
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False