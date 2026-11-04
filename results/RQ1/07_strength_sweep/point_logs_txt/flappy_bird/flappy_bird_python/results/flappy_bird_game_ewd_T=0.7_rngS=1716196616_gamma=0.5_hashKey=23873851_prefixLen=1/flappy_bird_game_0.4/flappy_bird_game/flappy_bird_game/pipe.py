"""
Pipe entity for the Flappy Bird game.
Handles pipe properties, movement, and collision detection.
"""

from typing import Tuple


class Pipe:
    """
    Represents a pipe obstacle in the Flappy Bird game.
    
    Attributes:
        x (float): Horizontal position of the pipe
        width (int): Width of the pipe
        gap_y (float): Vertical position of the pipe's gap
        gap_size (int): Height of the pipe's gap
        active (bool): Whether the pipe is currently active (visible and can cause collision)
        scored (bool): Whether the bird has passed this pipe for scoring
    """
    
    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """
        Initialize a new Pipe instance.
        
        Args:
            x (float): Initial horizontal position
            width (int): Width of the pipe
            gap_y (float): Vertical position of the pipe's gap
            gap_size (int): Height of the pipe's gap
        """
        self.x = x
        self.width = width
        self.gap_y = gap_y
        self.gap_size = gap_size
        self.active = True
        self.scored = False
        
    def move(self, dx: float) -> None:
        """
        Move the pipe horizontally by the specified delta.
        
        Args:
            dx (float): Horizontal displacement (negative for leftward movement)
        """
        self.x += dx
        
    def gap_bounds(self) -> Tuple[float, float]:
        """
        Calculate the vertical bounds of the pipe's gap.
        
        Returns:
            Tuple[float, float]: (gap_top, gap_bottom)
        """
        gap_top = self.gap_y
        gap_bottom = self.gap_y + self.gap_size
        return (gap_top, gap_bottom)
        
    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], 
                                                       Tuple[float, float, float, float]]:
        """
        Calculate the bounding boxes for the upper and lower pipe bodies.
        
        Args:
            world_height (int): Total height of the game world
            
        Returns:
            Tuple[Tuple[float, float, float, float], Tuple[float, float, float, float]]: 
            ((upper_rect_left, upper_rect_top, upper_rect_width, upper_rect_height),
             (lower_rect_left, lower_rect_top, lower_rect_width, lower_rect_height))
        """
        # Upper pipe: from top to gap_top
        upper_rect = (self.x, 0, self.width, self.gap_y)
        
        # Lower pipe: from gap_bottom to bottom
        lower_rect = (self.x, self.gap_y + self.gap_size, self.width, world_height - (self.gap_y + self.gap_size))
        
        return (upper_rect, lower_rect)