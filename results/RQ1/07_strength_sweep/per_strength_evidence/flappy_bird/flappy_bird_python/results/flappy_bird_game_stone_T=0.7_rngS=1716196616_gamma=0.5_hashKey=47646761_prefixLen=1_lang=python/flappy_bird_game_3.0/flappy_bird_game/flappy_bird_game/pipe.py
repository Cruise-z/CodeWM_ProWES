"""
Pipe entity for the Flappy Bird game.
Handles pipe properties, horizontal movement, and gap geometry.
"""

from typing import Tuple


class Pipe:
    """
    Represents a pipe obstacle in the Flappy Bird game.
    
    Attributes:
        x (float): Horizontal position of the pipe
        width (int): Width of the pipe
        gap_y (float): Vertical position of the gap center
        gap_size (int): Height of the gap
        active (bool): Whether the pipe is currently active (visible and can cause collision)
        scored (bool): Whether the player has scored for passing this pipe
    """
    
    def __init__(self, x: float, width: int, gap_y: float, gap_size: int) -> None:
        """
        Initialize a new Pipe instance.
        
        Args:
            x (float): Initial horizontal position
            width (int): Width of the pipe
            gap_y (float): Vertical position of the gap center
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
        Move the pipe horizontally by the specified distance.
        
        Args:
            dx (float): Distance to move (negative for leftward movement)
        """
        self.x -= dx
    
    def gap_bounds(self) -> Tuple[float, float]:
        """
        Calculate the vertical boundaries of the gap.
        
        Returns:
            Tuple[float, float]: (top_of_gap, bottom_of_gap) coordinates
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)
    
    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], 
                                                       Tuple[float, float, float, float]]:
        """
        Calculate the bounding boxes for the upper and lower pipe bodies.
        
        Args:
            world_height (int): Height of the game world
            
        Returns:
            Tuple[Tuple[float, float, float, float], Tuple[float, float, float, float]]: 
            ((upper_left, upper_top, upper_right, upper_bottom), 
             (lower_left, lower_top, lower_right, lower_bottom))
        """
        gap_top, gap_bottom = self.gap_bounds()
        
        # Upper pipe: from top to gap_top
        upper_rect = (
            self.x,                    # left
            0,                         # top
            self.x + self.width,       # right
            gap_top                    # bottom
        )
        
        # Lower pipe: from gap_bottom to bottom
        lower_rect = (
            self.x,                    # left
            gap_bottom,                # top
            self.x + self.width,       # right
            world_height               # bottom
        )
        
        return (upper_rect, lower_rect)