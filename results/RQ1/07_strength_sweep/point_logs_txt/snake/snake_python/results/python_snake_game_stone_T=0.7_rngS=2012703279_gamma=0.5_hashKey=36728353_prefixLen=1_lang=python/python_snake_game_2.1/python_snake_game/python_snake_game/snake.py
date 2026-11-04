"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the game.
    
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
        
        # Add new head position to beginning of segments list
        self._segments = [(new_head_x, new_head_y)] + self._segments[:-1]
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the position of the current tail segment.
        """
        # Get the position of the last segment (tail)
        tail_x, tail_y = self._segments[-1]
        
        # Add a new segment at the tail position
        self._segments.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: The new direction as (dx, dy) where each value is -1, 0, or 1
        """
        # Prevent 180-degree turns (can't reverse direction)
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the head segment
        """
        return self._segments[0]
        
    def get_segments(self) -> List[Tuple[int, int]]:
        """
        Get all segment positions of the snake.
        
        Returns:
            A list of (x, y) coordinates for each segment
        """
        return self._segments[:]
        
    def get_length(self) -> int:
        """
        Get the current length of the snake.
        
        Returns:
            The number of segments in the snake
        """
        return len(self._segments)
        
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the head has collided with any body segment, False otherwise
        """
        head = self._segments[0]
        # Check if head position matches any body segment position
        for segment in self._segments[1:]:
            if segment == head:
                return True
        return False