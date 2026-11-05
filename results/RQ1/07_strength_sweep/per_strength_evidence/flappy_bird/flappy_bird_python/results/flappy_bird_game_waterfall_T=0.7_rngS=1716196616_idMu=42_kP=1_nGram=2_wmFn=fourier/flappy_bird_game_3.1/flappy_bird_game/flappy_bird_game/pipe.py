"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game."""

    def __init__(self, x: float, width: int, gap_y: float, gap_size: int):
        """
        Initialize a new Pipe instance.

        Args:
            x: Horizontal position of the pipe
            width: Width of the pipe
            gap_y: Vertical position of the top of the gap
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
            dx: Distance to move the pipe (negative for leftward movement)
        """
        self.x -= dx

    def gap_bounds(self) -> Tuple[float, float]:
        """
        Get the vertical bounds of the pipe gap.

        Returns:
            Tuple of (top_of_gap, bottom_of_gap) coordinates
        """
        gap_top = self.gap_y
        gap_bottom = self.gap_y + self.gap_size
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, int, int], Tuple[float, float, int, int]]:
        """
        Get the bounding rectangles for the upper and lower pipe bodies.

        Args:
            world_height: Total height of the game world

        Returns:
            Tuple of (upper_pipe_rect, lower_pipe_rect) where each rect is 
            (x, y, width, height)
        """
        # Upper pipe: from top to gap_y
        upper_pipe_rect = (self.x, 0, self.width, self.gap_y)
        
        # Lower pipe: from gap_y + gap_size to bottom of world
        lower_pipe_y = self.gap_y + self.gap_size
        lower_pipe_height = world_height - lower_pipe_y
        lower_pipe_rect = (self.x, lower_pipe_y, self.width, lower_pipe_height)
        
        return (upper_pipe_rect, lower_pipe_rect)