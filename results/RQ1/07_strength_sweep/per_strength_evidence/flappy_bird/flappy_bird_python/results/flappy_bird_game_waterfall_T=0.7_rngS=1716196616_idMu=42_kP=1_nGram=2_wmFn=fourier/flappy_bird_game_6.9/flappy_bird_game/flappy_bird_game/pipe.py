"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game.
    
    Attributes:
        x (float): The x-coordinate of the pipe's position.
        width (int): The width of the pipe.
        gap_y (float): The y-coordinate of the center of the pipe gap.
        gap_size (int): The height of the pipe gap.
        active (bool): Whether the pipe is currently active (visible and affecting gameplay).
        scored (bool): Whether the bird has passed this pipe and been awarded points.
    """

    def __init__(self, 
                 x: float, 
                 width: int, 
                 gap_y: float, 
                 gap_size: int):
        """Initialize a new Pipe instance.
        
        Args:
            x (float): Initial x-coordinate.
            width (int): Width of the pipe.
            gap_y (float): Y-coordinate of the center of the gap.
            gap_size (int): Height of the gap.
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
            dx (float): Change in x-coordinate (negative for leftward movement).
        """
        self.x += dx

    def gap_bounds(self) -> Tuple[float, float]:
        """Get the y-coordinates of the top and bottom edges of the gap.
        
        Returns:
            Tuple of (gap_top, gap_bottom) coordinates.
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], Tuple[float, float, float, float]]:
        """Get the bounding rectangles for the upper and lower pipe bodies.
        
        Args:
            world_height (int): The height of the game world.
            
        Returns:
            Tuple of (upper_rect, lower_rect) where each rect is (left, top, right, bottom).
        """
        gap_top, gap_bottom = self.gap_bounds()
        
        # Upper pipe rectangle (from top to gap_top)
        upper_rect = (
            self.x,           # left
            0,                # top
            self.x + self.width,  # right
            gap_top           # bottom
        )
        
        # Lower pipe rectangle (from gap_bottom to world_height)
        lower_rect = (
            self.x,           # left
            gap_bottom,       # top
            self.x + self.width,  # right
            world_height      # bottom
        )
        
        return (upper_rect, lower_rect)