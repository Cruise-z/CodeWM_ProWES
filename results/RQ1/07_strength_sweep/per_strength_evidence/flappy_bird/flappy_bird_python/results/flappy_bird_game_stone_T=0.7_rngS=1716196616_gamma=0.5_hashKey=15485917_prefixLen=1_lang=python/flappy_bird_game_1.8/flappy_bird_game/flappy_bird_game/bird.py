"""Bird entity for the Flappy Bird game."""

from typing import Tuple


class Bird:
    """Represents the bird in the Flappy Bird game."""

    def __init__(self, x: float, y: float, width: int, height: int):
        """
        Initialize a new Bird instance.

        Args:
            x: The initial x-coordinate of the bird.
            y: The initial y-coordinate of the bird.
            width: The width of the bird.
            height: The height of the bird.
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.width = width
        self.height = height
        self.alive = True
        self.collided = False
        self.flap_impulse = 8.0

    def flap(self) -> None:
        """
        Apply an upward impulse to the bird.
        This is called when the player wants to make the bird fly up.
        """
        self.vy = -self.flap_impulse

    def apply_gravity(self, g: float) -> None:
        """
        Apply gravity to the bird's vertical velocity.

        Args:
            g: The gravity constant to apply.
        """
        self.vy += g

    def update_position(self) -> None:
        """
        Update the bird's position based on its current velocity.
        """
        self.y += self.vy

    def bounds(self) -> Tuple[float, float, float, float]:
        """
        Calculate the bounding box of the bird.

        Returns:
            A tuple representing (left, top, right, bottom) coordinates.
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)

    def reset(self, x: float, y: float) -> None:
        """
        Reset the bird to its initial state at a given position.

        Args:
            x: The x-coordinate to reset the bird to.
            y: The y-coordinate to reset the bird to.
        """
        self.x = x
        self.y = y
        self.vy = 0.0
        self.alive = True
        self.collided = False