"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game.
    
    Pipes have a horizontal position, width, and a vertical gap.
    They move horizontally and can be marked as active or scored.
    """
    
    def __init__(self, 
                 x: float = 400.0, 
                 width: int = 50, 
                 gap_y: float = 200.0, 
                 gap_size: int = 150) -> None:
        """Initialize a new Pipe instance.
        
        Args:
            x: Initial horizontal position
            width: Pipe width
            gap_y: Vertical position of the gap center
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
            dx: Horizontal distance to move (negative for leftward)
        """
        self.x -= dx
    
    def gap_bounds(self) -> Tuple[float, float]:
        """Get the top and bottom boundaries of the pipe gap.
        
        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)
    
    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], 
                                                       Tuple[float, float, float, float]]:
        """Get the bounding rectangles for the upper and lower pipe bodies.
        
        Args:
            world_height: Total height of the game world
            
        Returns:
            Tuple of (upper_rect, lower_rect) where each rect is 
            (left, top, right, bottom)
        """
        # Upper pipe region (from top to gap_top)
        upper_rect = (
            self.x,           # left
            0,                # top
            self.x + self.width,  # right
            self.gap_y - self.gap_size / 2  # bottom (gap top)
        )
        
        # Lower pipe region (from gap_bottom to bottom)
        lower_rect = (
            self.x,           # left
            self.gap_y + self.gap_size / 2,  # top (gap bottom)
            self.x + self.width,  # right
            world_height      # bottom
        )
        
        return (upper_rect, lower_rect)