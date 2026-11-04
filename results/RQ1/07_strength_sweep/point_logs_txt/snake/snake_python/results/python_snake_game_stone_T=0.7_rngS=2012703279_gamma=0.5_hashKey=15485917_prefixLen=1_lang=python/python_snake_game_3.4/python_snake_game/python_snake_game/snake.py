"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """Represents the snake in the game."""
    
    def __init__(self, initial_position: Tuple[int, int], 
                 initial_length: int = 3) -> None:
        """
        Initialize the Snake with a starting position and length.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            initial_length: The initial length of the snake in segments
        """
        self._segments: List[Tuple[int, int]] = []
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        
        # Initialize snake segments
        x, y = initial_position
        for i in range(initial_length):
            self._segments.append((x - i, y))
    
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current segments of the snake.
        
        Returns:
            List of (x, y) tuples representing each segment position
        """
        return self._segments.copy()
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            The (x, y) position of the snake's head
        """
        return self._segments[0]
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the snake's segments by removing the tail and adding a new head
        based on the current direction.
        """
        # Get current head position
        head_x, head_y = self._segments[0]
        
        # Calculate new head position based on direction
        new_head_x = head_x + self._direction[0]
        new_head_y = head_y + self._direction[1]
        
        # Add new head position
        self._segments.insert(0, (new_head_x, new_head_y))
        
        # Remove tail segment (last element)
        self._segments.pop()
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the current tail position, effectively
        increasing the snake's length by one segment.
        """
        # Get the current tail position
        tail = self._segments[-1]
        
        # Add a new segment at the tail position
        self._segments.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: New direction as (x, y) tuple
        """
        # Prevent 180-degree turns (can't reverse into itself)
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction