"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game."""
    
    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """
        Initialize a new Pipe instance.
        
        Args:
            x: X-coordinate of the pipe's left edge
            width: Width of the pipe
            gap_y: Y-coordinate of the top of the gap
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
        Move the pipe horizontally by the given delta.
        
        Args:
            dx: Horizontal displacement (negative values move left)
        """
        self.x += dx
        
    def gap_bounds(self) -> Tuple[float, float]:
        """
        Calculate the top and bottom boundaries of the pipe gap.
        
        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top = self.gap_y
        gap_bottom = self.gap_y + self.gap_size
        return (gap_top, gap_bottom)
        
    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, int, int], Tuple[float, float, int, int]]:
        """
        Calculate the bounding rectangles for the upper and lower pipe bodies.
        
        Args:
            world_height: Total height of the game world
            
        Returns:
            Tuple of (upper_rect, lower_rect) where each is (x, y, width, height)
        """
        # Upper pipe: from top to gap_y
        upper_rect = (self.x, 0, self.width, self.gap_y)
        
        # Lower pipe: from gap_y + gap_size to world_height
        lower_y = self.gap_y + self.gap_size
        lower_height = world_height - lower_y
        lower_rect = (self.x, lower_y, self.width, lower_height)
        
        return (upper_rect, lower_rect)