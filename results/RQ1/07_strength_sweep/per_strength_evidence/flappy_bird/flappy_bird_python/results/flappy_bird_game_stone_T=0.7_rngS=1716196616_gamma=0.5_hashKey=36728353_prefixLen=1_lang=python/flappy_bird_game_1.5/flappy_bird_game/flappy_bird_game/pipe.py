"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Pipe entity with position, size, and movement properties."""

    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """
        Initialize the pipe.

        Args:
            x: Initial x position
            width: Pipe width
            gap_y: Y position of the gap center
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
        Move the pipe horizontally.

        Args:
            dx: Horizontal displacement (negative for leftward movement)
        """
        self.x += dx

    def gap_bounds(self) -> Tuple[float, float]:
        """
        Calculate the top and bottom boundaries of the gap.

        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, int, float], Tuple[float, float, int, float]]:
        """
        Calculate the bounding boxes for the upper and lower pipe bodies.

        Args:
            world_height: Total height of the game world

        Returns:
            Tuple of (upper_rect, lower_rect) where each rect is (x, y, width, height)
        """
        # Upper pipe: from top to gap_y
        upper_rect = (self.x, 0, self.width, self.gap_y - self.gap_size / 2)
        
        # Lower pipe: from gap_y + gap_size/2 to bottom
        lower_rect = (self.x, self.gap_y + self.gap_size / 2, self.width, 
                     world_height - (self.gap_y + self.gap_size / 2))
        
        return (upper_rect, lower_rect)