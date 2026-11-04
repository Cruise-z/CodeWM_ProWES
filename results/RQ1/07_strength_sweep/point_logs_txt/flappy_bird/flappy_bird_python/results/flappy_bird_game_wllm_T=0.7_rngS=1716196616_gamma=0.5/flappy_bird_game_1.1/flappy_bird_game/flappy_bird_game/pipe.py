"""
Pipe entity for the Flappy Bird game.
Handles pipe properties, movement, and collision regions.
"""

from typing import Tuple


class Pipe:
    """
    Pipe entity with position, size, and gap properties.
    
    Attributes:
        x (float): Horizontal position
        width (int): Pipe width
        gap_y (float): Vertical center of the gap
        gap_size (int): Height of the gap
        active (bool): Whether pipe is currently active (visible and actionable)
        scored (bool): Whether bird has passed this pipe for scoring
    """

    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """
        Initialize pipe with position and gap properties.
        
        Args:
            x (float): Initial horizontal position
            width (int): Pipe width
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
        Move pipe horizontally by delta.
        
        Args:
            dx (float): Horizontal displacement
        """
        self.x = self.x + dx

    def gap_bounds(self) -> Tuple[float, float]:
        """
        Calculate top and bottom boundaries of the gap.
        
        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], Tuple[float, float, float, float]]:
        """
        Calculate bounding boxes for upper and lower pipe bodies.
        
        Args:
            world_height (int): Total height of the game world
            
        Returns:
            Tuple of (upper_rect, lower_rect) where each is 
            (left, top, right, bottom)
        """
        # Upper pipe region (from top to gap_top)
        upper_rect = (
            self.x,                           # left
            0,                                # top
            self.x + self.width,              # right
            self.gap_y - self.gap_size / 2    # bottom
        )
        
        # Lower pipe region (from gap_bottom to world_height)
        lower_rect = (
            self.x,                           # left
            self.gap_y + self.gap_size / 2,   # top
            self.x + self.width,              # right
            world_height                      # bottom
        )
        
        return (upper_rect, lower_rect)