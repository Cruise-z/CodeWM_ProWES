"""
Pipe entity for the Flappy Bird game.
This module implements the Pipe class with properties, movement, and collision handling.
"""

from typing import Tuple


class Pipe:
    """
    Represents a pipe obstacle in the Flappy Bird game.
    
    Attributes:
        x (float): Horizontal position of the pipe
        width (int): Width of the pipe
        gap_y (float): Y-coordinate of the center of the gap
        gap_size (int): Height of the gap between pipes
        active (bool): Whether the pipe is currently active (not yet passed by bird)
        scored (bool): Whether the bird has already scored for passing this pipe
    """

    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """
        Initialize a new Pipe instance.
        
        Args:
            x (float): Initial horizontal position
            width (int): Width of the pipe
            gap_y (float): Y-coordinate of the center of the gap
            gap_size (int): Height of the gap between pipes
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
        Calculate the top and bottom boundaries of the gap in the pipe.
        
        Returns:
            Tuple[float, float]: (gap_top, gap_bottom) coordinates
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], 
                                                       Tuple[float, float, float, float]]:
        """
        Calculate the bounding boxes for the upper and lower pipe bodies.
        
        Args:
            world_height (int): Total height of the game world
            
        Returns:
            Tuple[Tuple[float, float, float, float], Tuple[float, float, float, float]]: 
            ((upper_left, upper_top, upper_right, upper_bottom), 
             (lower_left, lower_top, lower_right, lower_bottom))
        """
        gap_top, gap_bottom = self.gap_bounds()
        
        # Upper pipe rectangle (from top to gap_top)
        upper_rect = (
            self.x,                    # left
            0,                         # top
            self.x + self.width,       # right
            gap_top                    # bottom
        )
        
        # Lower pipe rectangle (from gap_bottom to bottom)
        lower_rect = (
            self.x,                    # left
            gap_bottom,                # top
            self.x + self.width,       # right
            world_height               # bottom
        )
        
        return (upper_rect, lower_rect)