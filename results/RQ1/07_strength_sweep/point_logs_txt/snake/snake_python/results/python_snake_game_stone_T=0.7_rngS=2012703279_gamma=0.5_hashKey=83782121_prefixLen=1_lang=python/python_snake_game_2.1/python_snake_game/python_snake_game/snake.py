"""
Snake entity module for the Python Snake Game.

This module implements the Snake class which handles snake movement,
growth, and position management.
"""

from typing import Tuple, List
import pygame


class Snake:
    """
    Represents the snake in the game.
    
    The snake is composed of a list of segments, each with a position.
    It can move in four directions and grow when it eats food.
    """

    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 segment_size: int = 20) -> None:
        """
        Initialize the snake with an initial position and segment size.
        
        Args:
            initial_position: The starting position of the snake's head
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self.direction: Tuple[int, int] = (segment_size, 0)  # Start moving right

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            Position of the snake's head as (x, y)
        """
        return self._segments[0]

    @property
    def length(self) -> int:
        """
        Get the current length of the snake.
        
        Returns:
            Number of segments in the snake
        """
        return len(self._segments)

    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the previous segment's
        position, with the head moving according to the current direction.
        """
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self.direction
        new_head = (head_x + dx, head_y + dy)
        
        # Shift all segments and add new head
        self._segments = [new_head] + self._segments[:-1]

    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the position of the current tail segment.
        """
        # Get the position of the last segment (tail)
        tail = self._segments[-1]
        
        # Add new segment at the tail position
        self._segments.append(tail)

    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Prevents 180-degree turns (can't reverse into itself).
        
        Args:
            new_direction: New direction vector as (dx, dy)
        """
        # Check if the new direction is not opposite to current direction
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction

    def get_segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            List of positions for each segment
        """
        return self._segments.copy()

    def reset(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position of the snake's head
        """
        self._segments = [initial_position]
        self.direction = (self.segment_size, 0)