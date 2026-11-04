"""
Pipe entity for the Flappy Bird game.
Handles pipe properties, movement, and collision detection.
"""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game."""
    
    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """
        Initialize a new Pipe instance.
        
        Args:
            x: X-coordinate of the pipe's left edge
            width: Width of the pipe
            gap_y: Y-coordinate of the center of the gap
            gap_size: Height of the gap between pipe segments
        """
        self.x: float = x
        self.width: int = width
        self.gap_y: float = gap_y
        self.gap_size: int = gap_size
        self.active: bool = True
        self.scored: bool = False
    
    def move(self, dx: float) -> None:
        """
        Move the pipe horizontally by the specified distance.
        
        Args:
            dx: Horizontal displacement (negative moves left)
        """
        self.x += dx
    
    def gap_bounds(self) -> Tuple[float, float]:
        """
        Calculate the vertical bounds of the pipe gap.
        
        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top: float = self.gap_y - self.gap_size / 2
        gap_bottom: float = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)
    
    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, int, float], Tuple[float, float, int, float]]:
        """
        Calculate the bounding boxes for the upper and lower pipe bodies.
        
        Args:
            world_height: Total height of the game world
            
        Returns:
            Tuple of (upper_rect, lower_rect) where each rect is (x, y, width, height)
        """
        gap_top, gap_bottom = self.gap_bounds()
        
        # Upper pipe region (from top to gap_top)
        upper_rect: Tuple[float, float, int, float] = (
            self.x,                           # x
            0,                                # y (top of screen)
            self.width,                       # width
            gap_top                           # height (to gap_top)
        )
        
        # Lower pipe region (from gap_bottom to bottom)
        lower_rect: Tuple[float, float, int, float] = (
            self.x,                           # x
            gap_bottom,                       # y (gap_bottom)
            self.width,                       # width
            world_height - gap_bottom         # height (to bottom)
        )
        
        return (upper_rect, lower_rect)