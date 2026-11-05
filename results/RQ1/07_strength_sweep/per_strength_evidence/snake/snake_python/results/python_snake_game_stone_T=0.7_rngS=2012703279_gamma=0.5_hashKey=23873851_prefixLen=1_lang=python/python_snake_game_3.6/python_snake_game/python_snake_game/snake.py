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
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or the boundaries.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 segment_size: int = 20) -> None:
        """
        Initialize the Snake with an initial position and segment size.
        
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
            Tuple[int, int]: The x, y coordinates of the snake's head
        """
        return self._segments[0]
        
    @property
    def body(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake's body (excluding head).
        
        Returns:
            List[Tuple[int, int]]: List of x, y coordinates for each body segment
        """
        return self._segments[1:]
        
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
        
        # Add new head position
        self._segments.insert(0, new_head)
        
        # Remove tail segment (unless growing)
        self._segments.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This is called when the snake eats food.
        """
        # Get the position of the last segment
        tail = self._segments[-1]
        
        # Add new segment at the same position as the tail
        self._segments.append(tail)
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: New direction as (dx, dy) tuple
            
        Note:
            Prevents 180-degree turns (can't reverse into itself)
        """
        # Prevent 180-degree turn
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
            
    def get_segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            List[Tuple[int, int]]: List of x, y coordinates for each segment
        """
        return self._segments.copy()
        
    def reset(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position of the snake (x, y)
        """
        self._segments = [initial_position]
        self.direction = (1, 0)