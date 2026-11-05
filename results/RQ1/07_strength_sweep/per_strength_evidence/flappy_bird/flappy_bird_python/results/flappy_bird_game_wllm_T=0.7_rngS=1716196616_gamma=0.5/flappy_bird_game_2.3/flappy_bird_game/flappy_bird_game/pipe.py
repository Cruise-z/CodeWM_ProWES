"""
Pipe entity for the Flappy Bird game.
Handles pipe geometry, movement, and scoring logic.
"""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game."""

    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """
        Initialize a pipe with position, size, and gap properties.
        
        Args:
            x: X-coordinate of the pipe's left edge
            width: Width of the pipe
            gap_y: Y-coordinate of the center of the gap
            gap_size: Height of the gap between pipe segments
        """
        self.x: float = x
        self.width: int = width
        self.gap_y: float = gap_y
        self.gap_size: int = gap_size
        self.active: bool = True
        self.scored: bool = False

    def move(self, dx: float) -> None:
        """
        Move the pipe horizontally by delta x.
        
        Args:
            dx: Horizontal displacement (negative moves left)
        """
        self.x -= dx

    def gap_bounds(self) -> Tuple[float, float]:
        """
        Calculate the top and bottom Y-coordinates of the gap.
        
        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top: float = self.gap_y - self.gap_size / 2
        gap_bottom: float = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], Tuple[float, float, float, float]]:
        """
        Calculate the bounding boxes for the upper and lower pipe segments.
        
        Args:
            world_height: Total height of the game world
            
        Returns:
            Tuple of (upper_rect, lower_rect) where each is (left, top, right, bottom)
        """
        # Upper pipe rectangle (from top to gap_top)
        upper_rect: Tuple[float, float, float, float] = (
            self.x,                           # left
            0,                                # top
            self.x + self.width,              # right
            self.gap_y - self.gap_size / 2    # bottom
        )
        
        # Lower pipe rectangle (from gap_bottom to world_height)
        lower_rect: Tuple[float, float, float, float] = (
            self.x,                           # left
            self.gap_y + self.gap_size / 2,   # top
            self.x + self.width,              # right
            world_height                      # bottom
        )
        
        return (upper_rect, lower_rect)