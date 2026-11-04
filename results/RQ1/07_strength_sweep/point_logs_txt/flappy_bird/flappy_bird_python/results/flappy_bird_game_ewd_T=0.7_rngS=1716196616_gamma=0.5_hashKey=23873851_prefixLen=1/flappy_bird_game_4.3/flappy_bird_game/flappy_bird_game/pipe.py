"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Pipe entity with properties and movement logic."""

    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """
        Initialize a new Pipe instance.

        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical center position of the gap
            gap_size: Height of the gap
        """
        self.x: float = x
        self.width: int = width
        self.gap_y: float = gap_y
        self.gap_size: int = gap_size
        self.active: bool = True
        self.scored: bool = False

    def move(self, dx: float) -> None:
        """
        Move the pipe horizontally by dx amount.

        Args:
            dx: Horizontal displacement (negative for leftward movement)
        """
        self.x -= dx

    def gap_bounds(self) -> Tuple[float, float]:
        """
        Calculate the vertical bounds of the pipe's gap.

        Returns:
            Tuple of (gap_top, gap_bottom) coordinates
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[int, int, int, int], Tuple[int, int, int, int]]:
        """
        Calculate the bounding boxes for the upper and lower pipe bodies.

        Args:
            world_height: Total height of the game world

        Returns:
            Tuple of (upper_pipe_rect, lower_pipe_rect) where each rect is (x, y, x+w, y+h)
        """
        gap_top, gap_bottom = self.gap_bounds()
        
        # Upper pipe rectangle (from top to gap_top)
        upper_rect = (int(self.x), 0, int(self.x + self.width), int(gap_top))
        
        # Lower pipe rectangle (from gap_bottom to bottom)
        lower_rect = (int(self.x), int(gap_bottom), int(self.x + self.width), world_height)
        
        return (upper_rect, lower_rect)