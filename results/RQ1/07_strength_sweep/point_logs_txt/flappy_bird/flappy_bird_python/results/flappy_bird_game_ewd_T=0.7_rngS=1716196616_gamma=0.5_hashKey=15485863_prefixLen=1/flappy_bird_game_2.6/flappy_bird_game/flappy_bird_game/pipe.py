"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game.
    
    Pipes have a horizontal position, width, and a gap that the bird must navigate through.
    They also track whether they are active (visible) and whether they have been scored.
    """
    
    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """Initialize a pipe with given properties.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center of the gap in the pipe
            gap_size: Height of the gap in the pipe
        """
        self.x = x
        self.width = width
        self.gap_y = gap_y
        self.gap_size = gap_size
        self.active = True
        self.scored = False
    
    def move(self, dx: float) -> None:
        """Move the pipe horizontally by the given distance.
        
        Args:
            dx: Distance to move the pipe (negative values move left)
        """
        self.x -= dx
    
    def gap_bounds(self) -> Tuple[float, float]:
        """Calculate the vertical bounds of the gap in the pipe.
        
        Returns:
            Tuple of (top_edge, bottom_edge) of the gap
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)
    
    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], 
                                                       Tuple[float, float, float, float]]:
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
        upper_rect = (
            self.x,                    # left
            0,                         # top
            self.x + self.width,       # right
            gap_top                    # bottom
        )
        
        # Lower pipe region (from gap_bottom to world_height)
        lower_rect = (
            self.x,                    # left
            gap_bottom,                # top
            self.x + self.width,       # right
            world_height               # bottom
        )
        
        return (upper_rect, lower_rect)