"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game.
    
    Pipes have a horizontal position, width, and a gap that the bird must navigate through.
    They move horizontally across the screen and have an active/scored lifecycle.
    """

    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """Initialize a new Pipe instance.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center of the gap in the pipe
            gap_size: Height of the gap in the pipe
        """
        self.x: float = x
        self.width: int = width
        self.gap_y: float = gap_y
        self.gap_size: int = gap_size
        self.active: bool = True
        self.scored: bool = False

    def move(self, dx: float) -> None:
        """Move the pipe horizontally by the given delta.
        
        Args:
            dx: Horizontal displacement (negative values move left)
        """
        self.x += dx

    def gap_bounds(self) -> Tuple[float, float]:
        """Calculate the vertical bounds of the pipe's gap.
        
        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top: float = self.gap_y - self.gap_size / 2
        gap_bottom: float = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[int, int, int, int], Tuple[int, int, int, int]]:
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
        upper_left: int = int(self.x)
        upper_top: int = 0
        upper_right: int = int(self.x + self.width)
        upper_bottom: int = int(gap_top)
        upper_region: Tuple[int, int, int, int] = (upper_left, upper_top, upper_right, upper_bottom)
        
        # Lower pipe region (from gap_bottom to bottom)
        lower_left: int = int(self.x)
        lower_top: int = int(gap_bottom)
        lower_right: int = int(self.x + self.width)
        lower_bottom: int = world_height
        lower_region: Tuple[int, int, int, int] = (lower_left, lower_top, lower_right, lower_bottom)
        
        return (upper_region, lower_region)