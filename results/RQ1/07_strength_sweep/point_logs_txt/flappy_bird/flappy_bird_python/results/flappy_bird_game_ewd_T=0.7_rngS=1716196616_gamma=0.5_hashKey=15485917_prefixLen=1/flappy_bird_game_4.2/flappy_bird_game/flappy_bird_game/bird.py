"""
Bird entity for the Flappy Bird game.
Handles position, velocity, gravity, flapping, and boundaries.
"""

from typing import Tuple


class Bird:
    """
    Represents the bird in the Flappy Bird game.
    
    Attributes:
        x (float): Horizontal position of the bird.
        y (float): Vertical position of the bird.
        vy (float): Vertical velocity of the bird.
        width (int): Width of the bird bounding box.
        height (int): Height of the bird bounding box.
        alive (bool): Whether the bird is alive.
        collided (bool): Whether the bird has collided.
        flap_impulse (float): Vertical velocity applied when flapping.
    """

    def __init__(self, x: float, y: float, width: int, height: int, flap_impulse: float):
        """
        Initialize a new Bird instance.
        
        Args:
            x (float): Initial horizontal position.
            y (float): Initial vertical position.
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

    def flap(self) -> None:
        """
        Apply an upward impulse to the bird.
        This is called when the player wants to make the bird fly upwards.
        """
        if self.alive:
            self.vy = self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """
        Apply gravity to the bird's vertical velocity.
        
        Args:
            g (float): Gravity acceleration.
        """
        if self.alive:
            self.vy += g

    def update_position(self) -> None:
        """
        Update the bird's vertical position based on its velocity.
        """
        if self.alive:
            self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Calculate the bounding box coordinates of the bird.
        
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
        Reset the bird to a new position and clear its state.
        
        Args:
            x (float): New horizontal position.
            y (float): New vertical position.
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False