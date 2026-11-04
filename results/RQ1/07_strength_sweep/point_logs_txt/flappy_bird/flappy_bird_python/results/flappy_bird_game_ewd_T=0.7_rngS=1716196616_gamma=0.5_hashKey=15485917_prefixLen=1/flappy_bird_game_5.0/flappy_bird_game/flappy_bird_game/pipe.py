"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game.
    
    Pipes have a horizontal position, width, and a gap that the bird must navigate through.
    They also track whether they are active (can cause collisions) and whether the bird 
    has passed through them for scoring.
    """

    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """Initialize a new Pipe instance.
        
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
        """Move the pipe horizontally by the given delta.
        
        Args:
            dx: Horizontal distance to move (negative values move left)
        """
        self.x = self.x - dx

    def gap_bounds(self) -> Tuple[float, float]:
        """Calculate the top and bottom boundaries of the gap.
        
        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], 
                                                       Tuple[float, float, float, float]]:
        """Calculate the bounding rectangles for the upper and lower pipe bodies.
        
        Args:
            world_height: Total height of the game world
            
        Returns:
            Tuple of (upper_pipe_region, lower_pipe_region) where each region 
            is a tuple of (left, top, right, bottom) coordinates
        """
        gap_top, gap_bottom = self.gap_bounds()
        
        # Upper pipe region (from top to gap_top)
        upper_left = self.x
        upper_top = 0
        upper_right = self.x + self.width
        upper_bottom = gap_top
        upper_region = (upper_left, upper_top, upper_right, upper_bottom)
        
        # Lower pipe region (from gap_bottom to world_height)
        lower_left = self.x
        lower_top = gap_bottom
        lower_right = self.x + self.width
        lower_bottom = world_height
        lower_region = (lower_left, lower_top, lower_right, lower_bottom)
        
        return (upper_region, lower_region)