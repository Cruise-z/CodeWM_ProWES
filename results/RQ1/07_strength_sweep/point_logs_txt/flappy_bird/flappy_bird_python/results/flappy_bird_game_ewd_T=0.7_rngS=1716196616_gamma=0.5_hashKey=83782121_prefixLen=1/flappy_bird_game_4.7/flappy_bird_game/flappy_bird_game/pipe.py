"""
Pipe entity for the Flappy Bird game.
Contains the properties and movement logic for pipes.
"""

from typing import Tuple


class Pipe:
    """
    Represents a pipe obstacle in the Flappy Bird game.
    
    Attributes:
        x (float): The x-coordinate of the pipe's position.
        width (int): The width of the pipe.
        gap_y (float): The y-coordinate of the center of the pipe gap.
        gap_size (int): The height of the pipe gap.
        active (bool): Whether the pipe is currently active (visible and actionable).
        scored (bool): Whether the bird has been scored for passing this pipe.
    """

    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """
        Initialize a new Pipe instance.
        
        Args:
            x (float): The initial x-coordinate of the pipe.
            width (int): The width of the pipe.
            gap_y (float): The y-coordinate of the center of the pipe gap.
            gap_size (int): The height of the pipe gap.
        """
        self.x = x
        self.width = width
        self.gap_y = gap_y
        self.gap_size = gap_size
        self.active = True
        self.scored = False

    def move(self, dx: float) -> None:
        """
        Move the pipe horizontally by a given distance.
        
        Args:
            dx (float): The horizontal distance to move the pipe.
        """
        self.x -= dx

    def gap_bounds(self) -> Tuple[float, float]:
        """
        Calculate the top and bottom boundaries of the pipe gap.
        
        Returns:
            Tuple[float, float]: (gap_top, gap_bottom) coordinates.
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], 
                                                       Tuple[float, float, float, float]]:
        """
        Calculate the bounding rectangles for the upper and lower parts of the pipe.
        
        Args:
            world_height (int): The height of the game world.
            
        Returns:
            Tuple[Tuple[float, float, float, float], Tuple[float, float, float, float]]: 
            ((upper_left, upper_top, upper_right, upper_bottom), 
             (lower_left, lower_top, lower_right, lower_bottom))
        """
        gap_top, gap_bottom = self.gap_bounds()
        
        # Upper pipe rectangle
        upper_rect = (
            self.x,           # left
            0,                # top
            self.x + self.width,  # right
            gap_top           # bottom
        )
        
        # Lower pipe rectangle
        lower_rect = (
            self.x,           # left
            gap_bottom,       # top
            self.x + self.width,  # right
            world_height      # bottom
        )
        
        return (upper_rect, lower_rect)