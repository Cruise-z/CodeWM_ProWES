"""
Pipe entity for the Flappy Bird game.
Handles pipe properties, movement, and collision detection.
"""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game."""
    
    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """
        Initialize the pipe with position, dimensions, and gap.
        
        Args:
            x: Pipe's x position (left edge)
            width: Pipe width
            gap_y: Center y position of the gap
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
        Move the pipe horizontally by dx amount.
        
        Args:
            dx: Horizontal displacement (negative for leftward movement)
        """
        self.x += dx
    
    def gap_bounds(self) -> Tuple[float, float]:
        """
        Calculate the top and bottom y-coordinates of the gap.
        
        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)
    
    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, int, float], Tuple[float, float, int, float]]:
        """
        Calculate the bounding boxes for the upper and lower pipe bodies.
        
        Args:
            world_height: Total height of the game world
            
        Returns:
            Tuple of (upper_rect, lower_rect) where each is 
            (x, y, width, height) representing the pipe body regions
        """
        gap_top, gap_bottom = self.gap_bounds()
        
        # Upper pipe region (from top to gap_top)
        upper_rect = (
            self.x,           # x
            0,                # y (top of screen)
            self.width,       # width
            gap_top           # height (to gap_top)
        )
        
        # Lower pipe region (from gap_bottom to bottom)
        lower_rect = (
            self.x,           # x
            gap_bottom,       # y (gap_bottom)
            self.width,       # width
            world_height - gap_bottom  # height (to bottom of screen)
        )
        
        return (upper_rect, lower_rect)