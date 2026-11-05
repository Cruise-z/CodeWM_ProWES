"""
Pipe entity for the Flappy Bird game.
Handles pipe properties, movement, and collision detection.
"""

from typing import Tuple


class Pipe:
    """
    Represents a pipe obstacle in the Flappy Bird game.
    
    Attributes:
        x (float): Horizontal position of the pipe.
        width (int): Width of the pipe.
        gap_y (float): Vertical position of the pipe's gap center.
        gap_size (int): Height of the pipe's gap.
        active (bool): Whether the pipe is currently active (visible and actionable).
        scored (bool): Whether the bird has passed this pipe for scoring.
    """

    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """
        Initialize a new Pipe instance.
        
        Args:
            x (float): Initial horizontal position.
            width (int): Width of the pipe.
            gap_y (float): Vertical position of the pipe's gap center.
            gap_size (int): Height of the pipe's gap.
        """
        self.x = x
        self.width = width
        self.gap_y = gap_y
        self.gap_size = gap_size
        self.active = True
        self.scored = False

    def move(self, dx: float) -> None:
        """
        Move the pipe horizontally by the given distance.
        
        Args:
            dx (float): Horizontal displacement.
        """
        self.x += dx

    def gap_bounds(self) -> Tuple[float, float]:
        """
        Calculate the vertical boundaries of the pipe's gap.
        
        Returns:
            Tuple[float, float]: (gap_top, gap_bottom) coordinates.
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[int, int, int, int], Tuple[int, int, int, int]]:
        """
        Calculate the bounding boxes for the upper and lower pipe bodies.
        
        Args:
            world_height (int): Height of the game world.
            
        Returns:
            Tuple[Tuple[int, int, int, int], Tuple[int, int, int, int]]: 
            ((upper_left, upper_top, upper_right, upper_bottom),
             (lower_left, lower_top, lower_right, lower_bottom))
        """
        gap_top, gap_bottom = self.gap_bounds()
        
        # Upper pipe region (from top to gap_top)
        upper_left = int(self.x)
        upper_top = 0
        upper_right = int(self.x + self.width)
        upper_bottom = int(gap_top)
        
        # Lower pipe region (from gap_bottom to bottom)
        lower_left = int(self.x)
        lower_top = int(gap_bottom)
        lower_right = int(self.x + self.width)
        lower_bottom = world_height
        
        return ((upper_left, upper_top, upper_right, upper_bottom),
                (lower_left, lower_top, lower_right, lower_bottom))