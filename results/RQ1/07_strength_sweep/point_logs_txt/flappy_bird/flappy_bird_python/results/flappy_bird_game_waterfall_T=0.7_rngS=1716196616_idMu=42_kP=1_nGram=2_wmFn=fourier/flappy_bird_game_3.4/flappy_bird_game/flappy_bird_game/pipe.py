"""Pipe entity for Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game."""

    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """Initialize a new Pipe instance.
        
        Args:
            x: Initial x-coordinate of the pipe
            width: Width of the pipe
            gap_y: Y-coordinate of the top of the gap
            gap_size: Height of the gap
        """
        self.x = x
        self.width = width
        self.gap_y = gap_y
        self.gap_size = gap_size
        self.active = True
        self.scored = False

    def move(self, dx: float) -> None:
        """Move the pipe horizontally.
        
        Args:
            dx: Horizontal distance to move (negative for leftward movement)
        """
        self.x += dx

    def gap_bounds(self) -> Tuple[float, float]:
        """Get the y-coordinates of the top and bottom of the gap.
        
        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top = self.gap_y
        gap_bottom = self.gap_y + self.gap_size
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, int, int], Tuple[float, float, int, int]]:
        """Get the bounding rectangles for the upper and lower pipe bodies.
        
        Args:
            world_height: Height of the game world
            
        Returns:
            Tuple of (upper_rect, lower_rect) where each rect is 
            (x, y, width, height)
        """
        # Upper pipe rectangle: from top to gap_top
        upper_rect = (self.x, 0, self.width, self.gap_y)
        
        # Lower pipe rectangle: from gap_bottom to bottom of world
        lower_rect = (self.x, self.gap_y + self.gap_size, self.width, world_height - (self.gap_y + self.gap_size))
        
        return (upper_rect, lower_rect)