"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake entity in the game.
    
    The snake is composed of a list of segments, each with a position.
    It can move in four directions and grow when it eats food.
    """
    
    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self._segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and all other
        segments follow the previous segment's position.
        """
        # Get the current head position
        head_x, head_y = self._segments[0]
        
        # Calculate new head position based on direction
        new_head_x = head_x + self._direction[0] * self._segment_size
        new_head_y = head_y + self._direction[1] * self._segment_size
        
        # Add new head position to the beginning of segments list
        self._segments.insert(0, (new_head_x, new_head_y))
        
        # Remove the last segment (unless the snake is growing)
        if len(self._segments) > 1:
            self._segments.pop()
            
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method is called when the snake eats food.
        """
        # Get the position of the last segment
        tail_x, tail_y = self._segments[-1]
        
        # Add a new segment at the same position as the tail
        self._segments.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: New direction as (dx, dy) tuple
        """
        # Prevent 180-degree turns (can't reverse into itself)
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
            
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake's head
        """
        return self._segments[0]
        
    def get_segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            List of (x, y) coordinates for each segment
        """
        return self._segments[:]
        
    def get_length(self) -> int:
        """
        Get the current length of the snake.
        
        Returns:
            Number of segments in the snake
        """
        return len(self._segments)
        
    def reset(self, initial_position: Tuple[int, int]) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position of the snake's head
        """
        self._segments = [initial_position]
        self._direction = (1, 0)