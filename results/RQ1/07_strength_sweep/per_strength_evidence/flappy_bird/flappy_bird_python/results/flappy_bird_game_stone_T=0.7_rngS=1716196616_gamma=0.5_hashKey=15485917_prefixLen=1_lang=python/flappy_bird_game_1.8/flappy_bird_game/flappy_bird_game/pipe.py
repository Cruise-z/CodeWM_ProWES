"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game."""

    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """
        Initialize a new Pipe instance.

        Args:
            x: The initial x-coordinate of the pipe.
            width: The width of the pipe.
            gap_y: The y-coordinate of the center of the gap.
            gap_size: The height of the gap between the upper and lower parts.
        """
        self.x = x
        self.width = width
        self.gap_y = gap_y
        self.gap_size = gap_size
        self.active = True
        self.scored = False

    def move(self, dx: float) -> None:
        """
        Move the pipe horizontally by the given delta.

        Args:
            dx: The horizontal distance to move the pipe.
        """
        self.x += dx

    def gap_bounds(self) -> Tuple[float, float]:
        """
        Calculate the top and bottom y-coordinates of the gap.

        Returns:
            A tuple representing (gap_top, gap_bottom) coordinates.
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], Tuple[float, float, float, float]]:
        """
        Calculate the bounding boxes for the upper and lower pipe bodies.

        Args:
            world_height: The height of the game world.

        Returns:
            A tuple containing (upper_rect, lower_rect) where each rect is
            a tuple representing (left, top, right, bottom) coordinates.
        """
        gap_top, gap_bottom = self.gap_bounds()
        
        # Upper pipe region
        upper_rect = (
            self.x,           # left
            0,                # top
            self.x + self.width,  # right
            gap_top           # bottom
        )
        
        # Lower pipe region
        lower_rect = (
            self.x,           # left
            gap_bottom,       # top
            self.x + self.width,  # right
            world_height      # bottom
        )
        
        return (upper_rect, lower_rect)