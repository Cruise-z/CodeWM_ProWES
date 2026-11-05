"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position management.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of a series of segments that move together.
    It can grow when it eats food and moves in response to user input.
    """
    
    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the Snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self.direction: Tuple[int, int] = (1, 0)  # Start moving right
        
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The x, y coordinates of the snake's head
        """
        return self._segments[0]
        
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all snake segments.
        
        Returns:
            A list of tuples representing each segment's position
        """
        return self._segments.copy()
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and the tail
        follows by removing the last segment.
        """
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self.direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Add new head and remove tail
        self._segments.insert(0, new_head)
        self._segments.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the same position as the current tail.
        """
        # Get the position of the last segment (tail)
        tail = self._segments[-1]
        
        # Add a new segment at the tail position
        self._segments.append(tail)
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's direction.
        
        Args:
            new_direction: The new direction as (dx, dy) tuple
            
        Note:
            The snake cannot reverse direction directly (e.g., from right to left).
        """
        # Prevent reversing direction directly
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
            
    def reset(self, initial_position: Tuple[int, int]) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position of the snake (x, y)
        """
        self._segments = [initial_position]
        self.direction = (1, 0)