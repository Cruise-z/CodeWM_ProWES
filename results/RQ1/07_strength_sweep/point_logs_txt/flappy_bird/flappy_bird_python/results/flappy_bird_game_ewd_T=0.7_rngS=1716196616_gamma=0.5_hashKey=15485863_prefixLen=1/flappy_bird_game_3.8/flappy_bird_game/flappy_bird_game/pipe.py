"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Pipe entity with position, dimensions, and movement properties."""

    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """Initialize pipe with position, width, gap position, and gap size."""
        self.x = x
        self.width = width
        self.gap_y = gap_y
        self.gap_size = gap_size
        self.active = True
        self.scored = False

    def move(self, dx: float) -> None:
        """Move pipe horizontally by dx amount."""
        self.x -= dx

    def gap_bounds(self) -> Tuple[float, float]:
        """Calculate the top and bottom y-coordinates of the pipe gap."""
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], Tuple[float, float, float, float]]:
        """Calculate the bounding boxes for upper and lower pipe bodies.
        
        Returns:
            Tuple of (upper_pipe_region, lower_pipe_region) where each region 
            is a tuple of (left, top, right, bottom).
        """
        # Upper pipe region (from top to gap_top)
        upper_left = self.x
        upper_top = 0
        upper_right = self.x + self.width
        upper_bottom = self.gap_y - self.gap_size / 2
        
        # Lower pipe region (from gap_bottom to world_height)
        lower_left = self.x
        lower_top = self.gap_y + self.gap_size / 2
        lower_right = self.x + self.width
        lower_bottom = world_height
        
        upper_region = (upper_left, upper_top, upper_right, upper_bottom)
        lower_region = (lower_left, lower_top, lower_right, lower_bottom)
        
        return (upper_region, lower_region)