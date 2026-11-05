"""Pipe entity for the Flappy Bird game."""

from typing import Tuple


class Pipe:
    """Represents a pipe obstacle in the Flappy Bird game.

    Attributes:
        x (float): The x-coordinate of the pipe's position.
        width (int): The width of the pipe.
        gap_y (float): The y-coordinate of the center of the gap.
        gap_size (int): The height of the gap between the upper and lower pipe sections.
        active (bool): Whether the pipe is currently active (not yet passed by the bird).
        scored (bool): Whether the bird has successfully passed this pipe for scoring.
    """

    def __init__(self, x: float, width: int, gap_y: float, gap_size: int) -> None:
        """Initialize a new Pipe instance.

        Args:
            x (float): The initial x-coordinate of the pipe.
            width (int): The width of the pipe.
            gap_y (float): The y-coordinate of the center of the gap.
            gap_size (int): The height of the gap between the upper and lower pipe sections.
        """
        self.x = x
        self.width = width
        self.gap_y = gap_y
        self.gap_size = gap_size
        self.active = True
        self.scored = False

    def move(self, dx: float) -> None:
        """Move the pipe horizontally by the given delta.

        Args:
            dx (float): The amount to move the pipe horizontally (negative moves left).
        """
        self.x = self.x - dx

    def gap_bounds(self) -> Tuple[float, float]:
        """Calculate the top and bottom y-coordinates of the gap.

        Returns:
            Tuple[float, float]: The (gap_top, gap_bottom) coordinates of the gap.
        """
        gap_top = self.gap_y - self.gap_size / 2
        gap_bottom = self.gap_y + self.gap_size / 2
        return (gap_top, gap_bottom)

    def body_regions(self, world_height: int) -> Tuple[Tuple[float, float, float, float], 
                                                       Tuple[float, float, float, float]]:
        """Calculate the bounding boxes for the upper and lower pipe bodies.

        Args:
            world_height (int): The total height of the game world.

        Returns:
            Tuple[Tuple[float, float, float, float], Tuple[float, float, float, float]]:
            The (upper_rect, lower_rect) where each rect is (left, top, right, bottom).
        """
        gap_top, gap_bottom = self.gap_bounds()
        
        # Upper pipe region (from top to gap_top)
        upper_rect = (
            self.x,           # left
            0,                # top
            self.x + self.width,  # right
            gap_top           # bottom
        )
        
        # Lower pipe region (from gap_bottom to bottom)
        lower_rect = (
            self.x,           # left
            gap_bottom,       # top
            self.x + self.width,  # right
            world_height      # bottom
        )
        
        return (upper_rect, lower_rect)