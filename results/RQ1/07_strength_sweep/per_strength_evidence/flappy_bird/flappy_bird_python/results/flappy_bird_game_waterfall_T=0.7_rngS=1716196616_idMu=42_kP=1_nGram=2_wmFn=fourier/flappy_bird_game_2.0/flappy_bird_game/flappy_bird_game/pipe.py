"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game."""

    def __init__(self, x: float = 400.0, width: int = 50, gap_y: float = 200.0, gap_size: int = 150):
        """
        Initialize a new Pipe instance.

        Args:
            x: Initial x-coordinate of the pipe
            width: Width of the pipe
            gap_y: Y-coordinate of the center of the gap
            gap_size: Height of the gap between pipes
        """
        self.x = x
        self.width = width
        self.gap_y = gap_y
        self.gap_size = gap_size
        self.active = True
        self.scored = False

    def move(self, dx: float) -> None:
        """
        Move the pipe horizontally by dx amount.

        Args:
            dx: Horizontal distance to move (negative for leftward movement)
        """
        self.x += dx

    def gap_bounds(self) -> Tuple[float, float]:
        """
        Get the top and bottom boundaries of the pipe gap.

        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float],
                                                       Tuple[float, float, float, float]]:
        """
        Get the bounding boxes for the upper and lower pipe regions.

        Args:
            world_height: Height of the game world

        Returns:
            Tuple of (upper_rect, lower_rect) where each rect is (left, top, right, bottom)
        """
        gap_top, gap_bottom = self.gap_bounds()
        
        # Upper pipe region (from top to gap_top)
        upper_left = self.x - self.width / 2
        upper_top = 0
        upper_right = self.x + self.width / 2
        upper_bottom = gap_top
        upper_rect = (upper_left, upper_top, upper_right, upper_bottom)
        
        # Lower pipe region (from gap_bottom to bottom of screen)
        lower_left = self.x - self.width / 2
        lower_top = gap_bottom
        lower_right = self.x + self.width / 2
        lower_bottom = world_height
        lower_rect = (lower_left, lower_top, lower_right, lower_bottom)
        
        return (upper_rect, lower_rect)