"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Pipe entity with position, dimensions, and movement properties."""
    
    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """
        Initialize a Pipe instance.
        
        Args:
            x: Initial x position
            width: Pipe width
            gap_y: Y coordinate of the gap center
            gap_size: Height of the gap
        """
        self.x: float = x
        self.width: int = width
        self.gap_y: float = gap_y
        self.gap_size: int = gap_size
        self.active: bool = True
        self.scored: bool = False
    
    def move(self, dx: float) -> None:
        """
        Move the pipe horizontally.
        
        Args:
            dx: Horizontal displacement (negative for leftward movement)
        """
        self.x += dx
    
    def gap_bounds(self) -> Tuple[float, float]:
        """
        Calculate the top and bottom boundaries of the gap.
        
        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top: float = self.gap_y
        gap_bottom: float = self.gap_y + self.gap_size
        return (gap_top, gap_bottom)
    
    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], 
                                                       Tuple[float, float, float, float]]:
        """
        Calculate the bounding rectangles for the upper and lower pipe bodies.
        
        Args:
            world_height: Height of the game world
            
        Returns:
            Tuple of (upper_pipe_rect, lower_pipe_rect) where each is 
            (left, top, right, bottom)
        """
        # Upper pipe rectangle: (x, 0, x+width, gap_y)
        upper_rect: Tuple[float, float, float, float] = (
            self.x, 
            0.0, 
            self.x + self.width, 
            self.gap_y
        )
        
        # Lower pipe rectangle: (x, gap_y+gap_size, x+width, world_height)
        lower_rect: Tuple[float, float, float, float] = (
            self.x, 
            self.gap_y + self.gap_size, 
            self.x + self.width, 
            float(world_height)
        )
        
        return (upper_rect, lower_rect)