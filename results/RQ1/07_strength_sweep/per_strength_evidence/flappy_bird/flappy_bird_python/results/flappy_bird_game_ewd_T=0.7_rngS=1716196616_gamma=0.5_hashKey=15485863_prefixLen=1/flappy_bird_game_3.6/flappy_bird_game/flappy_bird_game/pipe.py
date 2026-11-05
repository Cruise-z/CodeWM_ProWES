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
        """Move pipe horizontally by specified distance."""
        self.x -= dx

    def gap_bounds(self) -> Tuple[float, float]:
        """Calculate top and bottom y-coordinates of the pipe gap."""
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], Tuple[float, float, float, float]]:
        """Calculate upper and lower pipe body regions as rectangles."""
        gap_top, gap_bottom = self.gap_bounds()
        
        # Upper pipe region: from top to gap_top
        upper_rect = (
            self.x,           # left
            0,                # top
            self.x + self.width,  # right
            gap_top           # bottom
        )
        
        # Lower pipe region: from gap_bottom to bottom
        lower_rect = (
            self.x,           # left
            gap_bottom,       # top
            self.x + self.width,  # right
            world_height      # bottom
        )
        
        return (upper_rect, lower_rect)