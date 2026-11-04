"""
Pipe entity for the Flappy Bird game.
Handles pipe properties, horizontal movement, and collision regions.
"""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game."""

    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """
        Initialize the Pipe.

        Args:
            x: Initial x-coordinate of the pipe
            width: Width of the pipe
            gap_y: Y-coordinate of the center of the gap
            gap_size: Height of the gap between pipes
        """
        self.x: float = x
        self.width: int = width
        self.gap_y: float = gap_y
        self.gap_size: int = gap_size
        self.active: bool = True
        self.scored: bool = False

    def move(self, dx: float) -> None:
        """
        Move the pipe horizontally.

        Args:
            dx: Change in x-coordinate (negative for leftward movement)
        """
        self.x += dx

    def gap_bounds(self) -> Tuple[float, float]:
        """
        Calculate the top and bottom y-coordinates of the gap.

        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top: float = self.gap_y - self.gap_size / 2
        gap_bottom: float = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], 
                                                      Tuple[float, float, float, float]]:
        """
        Calculate the bounding boxes for the upper and lower pipe bodies.

        Args:
            world_height: Height of the game world

        Returns:
            Tuple of (upper_rect, lower_rect) where each rect is (left, top, right, bottom)
        """
        gap_top, gap_bottom = self.gap_bounds()
        
        # Upper pipe region (from top to gap_top)
        upper_rect: Tuple[float, float, float, float] = (
            self.x, 0.0, self.x + self.width, gap_top
        )
        
        # Lower pipe region (from gap_bottom to bottom)
        lower_rect: Tuple[float, float, float, float] = (
            self.x, gap_bottom, self.x + self.width, float(world_height)
        )
        
        return (upper_rect, lower_rect)