"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game.
    
    Pipes have a horizontal position, width, and a vertical gap.
    They move horizontally and can be marked as active or scored.
    """
    
    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """Initialize a pipe with position, size, and gap parameters.
        
        Args:
            x: X-coordinate of the pipe's left edge
            width: Width of the pipe
            gap_y: Y-coordinate of the center of the gap
            gap_size: Height of the gap between pipe sections
        """
        self.x = x
        self.width = width
        self.gap_y = gap_y
        self.gap_size = gap_size
        self.active = True
        self.scored = False
    
    def move(self, dx: float) -> None:
        """Move the pipe horizontally by the given delta.
        
        Args:
            dx: Horizontal displacement (negative for leftward movement)
        """
        self.x += dx
    
    def gap_bounds(self) -> Tuple[float, float]:
        """Calculate the top and bottom boundaries of the pipe gap.
        
        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)
    
    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], 
                                                       Tuple[float, float, float, float]]:
        """Calculate the bounding boxes for the upper and lower pipe sections.
        
        Args:
            world_height: Total height of the game world
            
        Returns:
            Tuple of (upper_rect, lower_rect) where each is a tuple of 
            (left, top, right, bottom) coordinates
        """
        # Upper pipe section (from top to gap_top)
        upper_rect = (
            self.x,                    # left
            0,                         # top
            self.x + self.width,       # right
            self.gap_bounds()[0]       # bottom (gap_top)
        )
        
        # Lower pipe section (from gap_bottom to world_height)
        lower_rect = (
            self.x,                    # left
            self.gap_bounds()[1],      # top (gap_bottom)
            self.x + self.width,       # right
            world_height               # bottom
        )
        
        return (upper_rect, lower_rect)