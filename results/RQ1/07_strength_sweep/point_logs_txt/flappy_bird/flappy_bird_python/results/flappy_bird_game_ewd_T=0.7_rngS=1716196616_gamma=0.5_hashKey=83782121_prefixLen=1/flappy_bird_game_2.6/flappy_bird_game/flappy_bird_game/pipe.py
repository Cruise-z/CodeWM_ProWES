"""
Pipe entity for the Flappy Bird game.
Handles pipe properties, movement, and collision boundaries.
"""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game."""

    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """
        Initialize a new Pipe instance.

        Args:
            x: X-coordinate of the pipe's left edge
            width: Width of the pipe
            gap_y: Y-coordinate of the center of the gap
            gap_size: Height of the gap between upper and lower pipe sections
        """
        self.x = x
        self.width = width
        self.gap_y = gap_y
        self.gap_size = gap_size
        self.active = True
        self.scored = False

    def move(self, dx: float) -> None:
        """
        Move the pipe horizontally by the given delta.

        Args:
            dx: Horizontal displacement (negative moves left)
        """
        self.x = self.x + dx

    def gap_bounds(self) -> Tuple[float, float]:
        """
        Calculate the vertical boundaries of the pipe's gap.

        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], 
                                                       Tuple[float, float, float, float]]:
        """
        Calculate the bounding boxes for the upper and lower pipe bodies.

        Args:
            world_height: Total height of the game world

        Returns:
            Tuple of (upper_rect, lower_rect) where each rect is (left, top, right, bottom)
        """
        # Upper pipe region
        upper_left = self.x
        upper_top = 0
        upper_right = self.x + self.width
        upper_bottom = self.gap_y - self.gap_size / 2
        
        # Lower pipe region
        lower_left = self.x
        lower_top = self.gap_y + self.gap_size / 2
        lower_right = self.x + self.width
        lower_bottom = world_height
        
        upper_rect = (upper_left, upper_top, upper_right, upper_bottom)
        lower_rect = (lower_left, lower_top, lower_right, lower_bottom)
        
        return (upper_rect, lower_rect)