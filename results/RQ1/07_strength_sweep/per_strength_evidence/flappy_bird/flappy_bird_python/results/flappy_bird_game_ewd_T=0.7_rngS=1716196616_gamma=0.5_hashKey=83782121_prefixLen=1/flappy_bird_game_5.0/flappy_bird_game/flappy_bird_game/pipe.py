"""
Pipe entity for the Flappy Bird game.
Contains the pipe's properties, movement logic, and collision detection.
"""

from typing import Tuple


class Pipe:
    """
    Represents a pipe obstacle in the Flappy Bird game.
    
    Pipes have a horizontal position, width, and a vertical gap.
    They move horizontally and can be marked as active or scored.
    """

    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """
        Initialize a new Pipe instance.
        
        Args:
            x: Initial horizontal position
            width: Pipe width
            gap_y: Vertical center of the gap
            gap_size: Height of the gap
        """
        self.x = x
        self.width = width
        self.gap_y = gap_y
        self.gap_size = gap_size
        self.active = True
        self.scored = False

    def move(self, dx: float) -> None:
        """
        Move the pipe horizontally by a given amount.
        
        Args:
            dx: Distance to move left (negative value)
        """
        self.x = self.x - dx

    def gap_bounds(self) -> Tuple[float, float]:
        """
        Calculate the vertical bounds of the pipe's gap.
        
        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], 
                                                       Tuple[float, float, float, float]]:
        """
        Calculate the bounding rectangles for the upper and lower pipe bodies.
        
        Args:
            world_height: Total height of the game world
            
        Returns:
            Tuple of (upper_rect, lower_rect) where each rect is 
            (left, top, right, bottom)
        """
        # Upper pipe rectangle
        upper_rect = (
            self.x,           # left
            0,                # top
            self.x + self.width,  # right
            self.gap_y - self.gap_size / 2  # bottom
        )
        
        # Lower pipe rectangle
        lower_rect = (
            self.x,           # left
            self.gap_y + self.gap_size / 2,  # top
            self.x + self.width,  # right
            world_height      # bottom
        )
        
        return (upper_rect, lower_rect)