"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game.
    
    Attributes:
        x (float): The x-coordinate of the pipe's position.
        width (int): The width of the pipe.
        gap_y (float): The y-coordinate of the center of the gap.
        gap_size (int): The height of the gap between the upper and lower pipe sections.
        active (bool): Whether the pipe is currently active (visible and can cause collision).
        scored (bool): Whether the player has scored points for passing this pipe.
    """
    
    def __init__(self, x: float, width: int, gap_y: float, gap_size: int) -> None:
        """Initialize a new Pipe instance.
        
        Args:
            x (float): The initial x-coordinate.
            width (int): The width of the pipe.
            gap_y (float): The y-coordinate of the center of the gap.
            gap_size (int): The height of the gap between the upper and lower pipe sections.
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
            dx (float): The change in x-coordinate (negative for leftward movement).
        """
        self.x = self.x + dx
    
    def gap_bounds(self) -> Tuple[float, float]:
        """Calculate the top and bottom y-coordinates of the gap.
        
        Returns:
            Tuple[float, float]: (gap_top, gap_bottom) coordinates.
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)
    
    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], 
                                                       Tuple[float, float, float, float]]:
        """Calculate the bounding boxes for the upper and lower pipe sections.
        
        Args:
            world_height (int): The total height of the game world.
            
        Returns:
            Tuple[Tuple[float, float, float, float], Tuple[float, float, float, float]]: 
            ((upper_left, upper_top, upper_right, upper_bottom), 
             (lower_left, lower_top, lower_right, lower_bottom))
        """
        gap_top, gap_bottom = self.gap_bounds()
        
        # Upper pipe region (from top to gap_top)
        upper_left = self.x
        upper_top = 0
        upper_right = self.x + self.width
        upper_bottom = gap_top
        upper_rect = (upper_left, upper_top, upper_right, upper_bottom)
        
        # Lower pipe region (from gap_bottom to bottom)
        lower_left = self.x
        lower_top = gap_bottom
        lower_right = self.x + self.width
        lower_bottom = world_height
        lower_rect = (lower_left, lower_top, lower_right, lower_bottom)
        
        return (upper_rect, lower_rect)