"""
Bird entity for the Flappy Bird game.
Handles position, velocity, gravity, flapping, and boundaries.
"""

from typing import Tuple


class Bird:
    """
    Represents the bird character in the Flappy Bird game.
    
    Attributes:
        x (float): The x-coordinate of the bird's position.
        y (float): The y-coordinate of the bird's position.
        vy (float): The vertical velocity of the bird.
        width (int): The width of the bird.
        height (int): The height of the bird.
        alive (bool): Whether the bird is alive.
        collided (bool): Whether the bird has collided.
        flap_impulse (float): The vertical velocity applied when flapping.
    """

    def __init__(self, x: float, y: float, width: int, height: int, flap_impulse: float = 8.0):
        """
        Initializes a new Bird instance.
        
        Args:
            x (float): The initial x-coordinate.
            y (float): The initial y-coordinate.
            width (int): The width of the bird.
            height (int): The height of the bird.
            flap_impulse (float): The vertical velocity applied when flapping.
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
        Applies gravity to the bird's vertical velocity.
        
        Args:
            g (float): The gravity constant.
        """
        self.vy += g

    def flap(self) -> None:
        """
        Makes the bird flap, applying an upward impulse.
        """
        self.vy = -self.flap_impulse

    def update_position(self) -> None:
        """
        Updates the bird's position based on its velocity.
        """
        self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Calculates the bounding box coordinates of the bird.
        
        Returns:
            Tuple[float, float, float, float]: (left, top, right, bottom) coordinates.
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)

    def reset(self, x: float, y: float) -> None:
        """
        Resets the bird to a new position with default state.
        
        Args:
            x (float): The new x-coordinate.
            y (float): The new y-coordinate.
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False