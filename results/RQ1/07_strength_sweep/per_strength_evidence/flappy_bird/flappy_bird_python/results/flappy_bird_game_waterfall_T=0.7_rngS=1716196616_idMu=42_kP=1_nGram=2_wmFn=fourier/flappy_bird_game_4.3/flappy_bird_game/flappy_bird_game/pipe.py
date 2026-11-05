"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game."""

    def __init__(self, x: float = 400.0, width: int = 50, gap_y: float = 200.0, gap_size: int = 150):
        """
        Initialize a new Pipe instance.

        Args:
            x: Initial horizontal position
            width: Width of the pipe
            gap_y: Vertical position of the gap center
            gap_size: Height of the gap between pipe sections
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
        Get the bounding rectangles for the upper and lower pipe sections.

        Args:
            world_height: Total height of the game world

        Returns:
            Tuple of (upper_rect, lower_rect) where each rect is (left, top, right, bottom)
        """
        gap_top, gap_bottom = self.gap_bounds()
        
        # Upper pipe section (from top to gap_top)
        upper_rect = (
            self.x,           # left
            0,                # top
            self.x + self.width,  # right
            gap_top           # bottom
        )
        
        # Lower pipe section (from gap_bottom to world_height)
        lower_rect = (
            self.x,           # left
            gap_bottom,       # top
            self.x + self.width,  # right
            world_height      # bottom
        )
        
        return (upper_rect, lower_rect)