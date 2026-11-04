"""
Pipe entity for the Flappy Bird game.
Handles pipe properties, movement, and collision geometry.
"""

from typing import Tuple


class Pipe:
    """
    Represents a pipe obstacle in the Flappy Bird game.
    
    Attributes:
        x (float): Horizontal position of the pipe
        width (int): Width of the pipe
        gap_y (float): Vertical center of the gap in the pipe
        gap_size (int): Height of the gap in the pipe
        active (bool): Whether the pipe is currently active (can cause collision)
        scored (bool): Whether the bird has passed this pipe for scoring
    """
    
    def __init__(self, x: float, width: int, gap_y: float, gap_size: int) -> None:
        """
        Initialize a new Pipe instance.
        
        Args:
            x (float): Initial horizontal position
            width (int): Width of the pipe
            gap_y (float): Vertical center of the gap
            gap_size (int): Height of the gap
        """
        self.x = x
        self.width = width
        self.gap_y = gap_y
        self.gap_size = gap_size
        self.active = True
        self.scored = False
    
    def move(self, dx: float) -> None:
        """
        Move the pipe horizontally.
        
        Args:
            dx (float): Distance to move (negative for leftward movement)
        """
        self.x -= dx
    
    def gap_bounds(self) -> Tuple[float, float]:
        """
        Calculate the vertical boundaries of the pipe's gap.
        
        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)
    
    def body_regions(self, world_height: int) -> Tuple[Tuple[int, int, int, int], Tuple[int, int, int, int]]:
        """
        Calculate the bounding boxes for the upper and lower pipe bodies.
        
        Args:
            world_height (int): Height of the game world
            
        Returns:
            Tuple of (upper_rect, lower_rect) where each is 
            (left, top, right, bottom) coordinates
        """
        left = int(self.x)
        right = int(self.x + self.width)
        gap_top, gap_bottom = self.gap_bounds()
        
        # Upper pipe: from top to gap_top
        upper_rect = (left, 0, right, int(gap_top))
        
        # Lower pipe: from gap_bottom to bottom
        lower_rect = (left, int(gap_bottom), right, world_height)
        
        return (upper_rect, lower_rect)