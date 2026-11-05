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
        Get the position of the snake's head.
        
        Returns:
            Position of the snake's head as (x, y) tuple
        """
        return self._segments[0]
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of all segments based on the current direction.
        The head moves according to direction, and each subsequent segment
        follows the previous one.
        """
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Shift all segments to the next position
        self._segments = [new_head] + self._segments[:-1]
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: New direction as (dx, dy) tuple
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake will add a new segment at its current tail position,
        effectively increasing its length by one.
        """
        tail = self._segments[-1]
        self._segments.append(tail)
    
    def check_collision(self, other_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head collides with any of its own segments.
        
        Args:
            other_segments: List of segment positions to check against
            
        Returns:
            True if collision detected, False otherwise
        """
        head = self.head
        return head in other_segments