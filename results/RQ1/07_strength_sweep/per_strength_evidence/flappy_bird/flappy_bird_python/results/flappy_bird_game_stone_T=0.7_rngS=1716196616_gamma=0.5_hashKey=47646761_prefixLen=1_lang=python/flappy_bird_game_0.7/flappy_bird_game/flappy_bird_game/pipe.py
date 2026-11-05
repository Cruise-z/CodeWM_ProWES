"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game.
    
    Pipes have a horizontal position, width, and a vertical gap.
    They move horizontally and can be marked as active or scored.
    """

    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """Initialize a pipe with position and gap properties.
        
        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe in pixels
            gap_y: Vertical position of the gap center
            gap_size: Height of the gap between pipe segments
        """
        self.x = x
        self.width = width
        self.gap_y = gap_y
        self.gap_size = gap_size
        self.active = True
        self.scored = False

    def move(self, dx: float) -> None:
        """Move the pipe horizontally by the specified distance.
        
        Args:
            dx: Distance to move the pipe (negative for leftward movement)
        """
        self.x -= dx

    def gap_bounds(self) -> Tuple[float, float]:
        """Calculate the vertical boundaries of the pipe gap.
        
        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float],
                                                      Tuple[float, float, float, float]]:
        """Calculate the bounding boxes for the upper and lower pipe segments.
        
        Args:
            world_height: Total height of the game world
            
        Returns:
            Tuple of (upper_rect, lower_rect) where each is (left, top, right, bottom)
        """
        # Upper pipe: from top to gap_top
        upper_rect = (self.x, 0, self.x + self.width, self.gap_y - self.gap_size / 2)
        
        # Lower pipe: from gap_bottom to bottom
        lower_rect = (self.x, self.gap_y + self.gap_size / 2, 
                     self.x + self.width, world_height)
        
        return (upper_rect, lower_rect)