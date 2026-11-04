"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game."""

    def __init__(self, x: float = 400.0, width: int = 50, gap_y: float = 200.0, gap_size: int = 150):
        """
        Initialize a new Pipe instance.

        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical position of the top of the gap
            gap_size: Height of the gap between pipes
        """
        self.x = x
        self.width = width
        self.gap_y = gap_y
        self.gap_size = gap_size
        self.active = True
        self.scored = False

    def move(self, dx: float) -> None:
        """
        Move the pipe horizontally.

        Args:
            dx: Change in horizontal position (negative for leftward movement)
        """
        self.x += dx

    def gap_bounds(self) -> Tuple[float, float]:
        """
        Get the top and bottom boundaries of the pipe gap.

        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top = self.gap_y
        gap_bottom = self.gap_y + self.gap_size
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float],
                                                       Tuple[float, float, float, float]]:
        """
        Get the bounding rectangles for the upper and lower pipe bodies.

        Args:
            world_height: Total height of the game world

        Returns:
            Tuple of (upper_rect, lower_rect) where each rect is (left, top, right, bottom)
        """
        # Upper pipe region (from top to gap_top)
        upper_rect = (
            self.x,           # left
            0,                # top
            self.x + self.width,  # right
            self.gap_y        # bottom (gap top)
        )
        
        # Lower pipe region (from gap_bottom to bottom of world)
        lower_rect = (
            self.x,           # left
            self.gap_y + self.gap_size,  # top (gap bottom)
            self.x + self.width,  # right
            world_height      # bottom
        )
        
        return (upper_rect, lower_rect)