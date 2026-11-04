"""Pipe entity for the Flappy Bird game.

This module implements the Pipe class which handles the properties and
movement of pipes in the game, including gap positioning and collision detection.
"""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game.

    Pipes have a horizontal position, width, and a vertical gap that the bird must navigate.
    They also track whether they are active (on-screen) and whether the bird has passed them.
    """

    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """Initialize a new Pipe instance.

        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center position of the gap
            gap_size: Height of the gap
        """
        self.x: float = x
        self.width: int = width
        self.gap_y: float = gap_y
        self.gap_size: int = gap_size
        self.active: bool = True
        self.scored: bool = False

    def move(self, dx: float) -> None:
        """Move the pipe horizontally by the specified delta.

        Args:
            dx: Horizontal distance to move (negative values move left)
        """
        self.x += dx

    def gap_bounds(self) -> Tuple[float, float]:
        """Calculate the vertical bounds of the pipe's gap.

        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top: float = self.gap_y - self.gap_size / 2
        gap_bottom: float = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], Tuple[float, float, float, float]]:
        """Calculate the bounding boxes for the upper and lower pipe bodies.

        Args:
            world_height: Total height of the game world

        Returns:
            Tuple of (upper_pipe_region, lower_pipe_region) where each region
            is a tuple of (left, top, right, bottom) coordinates
        """
        # Calculate gap boundaries
        gap_top, gap_bottom = self.gap_bounds()
        
        # Upper pipe region (from top to gap_top)
        upper_left: float = self.x
        upper_top: float = 0
        upper_right: float = self.x + self.width
        upper_bottom: float = gap_top
        upper_region: Tuple[float, float, float, float] = (upper_left, upper_top, upper_right, upper_bottom)
        
        # Lower pipe region (from gap_bottom to bottom)
        lower_left: float = self.x
        lower_top: float = gap_bottom
        lower_right: float = self.x + self.width
        lower_bottom: float = world_height
        lower_region: Tuple[float, float, float, float] = (lower_left, lower_top, lower_right, lower_bottom)
        
        return (upper_region, lower_region)