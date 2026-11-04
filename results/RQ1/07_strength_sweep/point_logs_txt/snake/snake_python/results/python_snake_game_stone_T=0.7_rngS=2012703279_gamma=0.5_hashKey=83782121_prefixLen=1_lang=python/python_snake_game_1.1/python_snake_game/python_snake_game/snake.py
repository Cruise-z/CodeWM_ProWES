"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import Tuple, List
import pygame


class Snake:
    """Represents the snake in the game."""
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 initial_direction: Tuple[int, int] = (1, 0),
                 segment_size: int = 20) -> None:
        """
        Initialize the Snake with its initial properties.
        
        Args:
            initial_position: The starting position of the snake's head
            initial_direction: The initial direction of movement (dx, dy)
            segment_size: The size of each snake segment in pixels
        """
        self._segment_size = segment_size
        self._segments = [initial_position]
        self._direction = initial_direction
        
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current positions of all snake segments.
        
        Returns:
            List of (x, y) coordinates for each segment
        """
        return self._segments.copy()
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            Position of the head as (x, y) tuple
        """
        return self._segments[0]
    
    @property
    def direction(self) -> Tuple[int, int]:
        """
        Get the current direction of movement.
        
        Returns:
            Direction vector as (dx, dy) tuple
        """
        return self._direction
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        This updates the position of each segment, with the head moving
        according to the current direction and other segments following
        the previous segment's position.
        """
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self.direction
        new_head = (head_x + dx * self._segment_size, head_y + dy * self._segment_size)
        
        # Update segments - move each segment to the position of the previous one
        # and update the head position
        self._segments = [new_head] + self._segments[:-1]
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the same position as the current tail,
        effectively increasing the snake's length.
        """
        # Add a new segment at the position of the last segment (tail)
        tail = self._segments[-1]
        self._segments.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake movement.
        
        Args:
            new_direction: New direction vector as (dx, dy) tuple
            
        Note:
            The direction cannot be directly opposite to the current direction
            (e.g., can't go left when currently going right).
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self._direction = new_direction