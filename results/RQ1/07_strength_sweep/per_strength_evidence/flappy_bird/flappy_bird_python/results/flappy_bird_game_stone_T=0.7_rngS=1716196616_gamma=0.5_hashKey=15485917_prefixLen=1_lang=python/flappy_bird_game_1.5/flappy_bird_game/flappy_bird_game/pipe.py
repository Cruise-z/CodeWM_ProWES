"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game."""
    
    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """
        Initialize a new Pipe instance.
        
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
        """
        Move the pipe horizontally by the given delta.
        
        Args:
            dx: Horizontal displacement (negative for leftward movement)
        """
        self.x = self.x + dx
    
    def gap_bounds(self) -> Tuple[float, float]:
        """
        Calculate the vertical bounds of the gap in the pipe.
        
        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top: float = self.gap_y - self.gap_size / 2
        gap_bottom: float = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)
    
    def body_regions(self, world_height: int) -> Tuple[Tuple[int, int, int, int], Tuple[int, int, int, int]]:
        """
        Calculate the bounding boxes for the upper and lower pipe bodies.
        
        Args:
            world_height: Total height of the game world
            
        Returns:
            Tuple of (upper_rect, lower_rect) where each rect is (left, top, right, bottom)
        """
        # Upper pipe region
        upper_left: int = int(self.x)
        upper_top: int = 0
        upper_right: int = int(self.x + self.width)
        upper_bottom: int = int(self.gap_y - self.gap_size / 2)
        upper_rect: Tuple[int, int, int, int] = (upper_left, upper_top, upper_right, upper_bottom)
        
        # Lower pipe region
        lower_left: int = int(self.x)
        lower_top: int = int(self.gap_y + self.gap_size / 2)
        lower_right: int = int(self.x + self.width)
        lower_bottom: int = world_height
        lower_rect: Tuple[int, int, int, int] = (lower_left, lower_top, lower_right, lower_bottom)
        
        return (upper_rect, lower_rect)