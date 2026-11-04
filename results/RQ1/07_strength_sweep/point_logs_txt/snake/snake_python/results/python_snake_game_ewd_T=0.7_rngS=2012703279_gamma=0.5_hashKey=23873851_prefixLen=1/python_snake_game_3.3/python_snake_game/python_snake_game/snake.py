"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position management within the game.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of multiple segments that move together.
    It can grow when it consumes food and moves in a specified direction.
    """
    
    def __init__(self, initial_position: List[Tuple[int, int]]):
        """
        Initialize the Snake with an initial position.
        
        Args:
            initial_position: List of (x, y) tuples representing the snake's segments
        """
        self._segments = initial_position[:]
        self._direction = (1, 0)  # Start moving right
        
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current segments of the snake.
        
        Returns:
            List of (x, y) tuples representing each segment of the snake
        """
        return self._segments[:]
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            (x, y) tuple representing the head position
        """
        return self._segments[0]
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The snake's head moves according to its current direction,
        and the rest of the body follows the head's previous position.
        """
        # Get the current head position
        head_x, head_y = self._segments[0]
        delta_x, delta_y = self._direction
        
        # Calculate new head position
        new_head = (head_x + delta_x, head_y + delta_y)
        
        # Shift all segments to follow the head
        # Remove the tail segment
        self._segments.pop()
        # Add new head segment at the beginning
        self._segments.insert(0, new_head)
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the position of the current tail segment,
        effectively increasing the snake's length.
        """
        # Get the position of the last segment (tail)
        tail = self._segments[-1]
        
        # Add new segment at the tail position
        self._segments.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: Tuple (dx, dy) representing the new direction
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
    
    def get_next_head_position(self) -> Tuple[int, int]:
        """
        Get the position where the snake's head would be after moving.
        
        Returns:
            (x, y) tuple representing the next head position
        """
        head_x, head_y = self._segments[0]
        delta_x, delta_y = self._direction
        return (head_x + delta_x, head_y + delta_y)