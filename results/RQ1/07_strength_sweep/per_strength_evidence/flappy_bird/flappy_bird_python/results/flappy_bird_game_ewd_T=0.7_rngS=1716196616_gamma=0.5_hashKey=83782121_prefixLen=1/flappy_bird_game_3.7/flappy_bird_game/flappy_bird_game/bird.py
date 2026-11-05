"""
Bird entity for the Flappy Bird game.
Contains the bird's position, velocity, physics, and state management.
"""

from typing import Tuple


class Bird:
    """
    Represents a bird in the Flappy Bird game.
    
    Attributes:
        x (float): The x-coordinate of the bird's position.
        y (float): The y-coordinate of the bird's position.
        vy (float): The vertical velocity of the bird.
        width (int): The width of the bird.
        height (int): The height of the bird.
        alive (bool): Whether the bird is alive.
        collided (bool): Whether the bird has collided.
        flap_impulse (float): The vertical velocity impulse applied when flapping.
    """

    def __init__(self, x: float, y: float, width: int, height: int, flap_impulse: float = 8.0):
        """
        Initialize a new Bird instance.
        
        Args:
            x (float): The initial x-coordinate of the bird.
            y (float): The initial y-coordinate of the bird.
            width (int): The width of the bird.
            height (int): The height of the bird.
            flap_impulse (float): The vertical velocity impulse applied when flapping.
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
        """
        Apply gravity to the bird's vertical velocity.
        
        Args:
            g (float): The gravity constant to apply.
        """
        self.vy += g

    def flap(self) -> None:
        """
        Make the bird flap, applying an upward impulse to its vertical velocity.
        """
        self.vy = -self.flap_impulse

    def update_position(self) -> None:
        """
        Update the bird's position based on its current vertical velocity.
        """
        self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Calculate the bounding box coordinates of the bird.
        
        Returns:
            Tuple[float, float, float, float]: A tuple containing (left, top, right, bottom).
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)

    def reset(self, x: float, y: float) -> None:
        """
        Reset the bird to a new position and clear its state.
        
        Args:
            x (float): The new x-coordinate to reset to.
            y (float): The new y-coordinate to reset to.
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False