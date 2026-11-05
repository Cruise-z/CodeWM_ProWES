"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Pipe entity with position, dimensions, and movement properties."""

    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """Initialize the pipe with position, dimensions, and gap properties."""
        self.x = x
        self.width = width
        self.gap_y = gap_y
        self.gap_size = gap_size
        self.active = True
        self.scored = False

    def move(self, dx: float) -> None:
        """Move the pipe horizontally by dx amount."""
        self.x = self.x - dx

    def gap_bounds(self) -> Tuple[float, float]:
        """Calculate the top and bottom boundaries of the pipe gap."""
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], Tuple[float, float, float, float]]:
        """Calculate the bounding rectangles for the upper and lower pipe bodies.
        
        Returns:
            Tuple of (upper_pipe_rect, lower_pipe_rect) where each rect is 
            (left, top, right, bottom).
        """
        gap_top, gap_bottom = self.gap_bounds()
        
        # Upper pipe rectangle: from top to gap_top
        upper_rect = (self.x, 0, self.x + self.width, gap_top)
        
        # Lower pipe rectangle: from gap_bottom to world_height
        lower_rect = (self.x, gap_bottom, self.x + self.width, world_height)
        
        return (upper_rect, lower_rect)