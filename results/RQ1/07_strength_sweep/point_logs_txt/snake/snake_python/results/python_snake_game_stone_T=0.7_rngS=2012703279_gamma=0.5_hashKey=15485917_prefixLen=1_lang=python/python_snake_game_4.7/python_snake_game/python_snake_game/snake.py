"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """Represents the snake in the game."""
    
    def __init__(self, initial_position: Tuple[int, int], initial_length: int = 3) -> None:
        """
        Initialize the Snake with an initial position and length.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            initial_length: The initial length of the snake in segments
        """
        self._segments: List[Tuple[int, int]] = []
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        self._next_direction: Tuple[int, int] = (1, 0)
        
        # Initialize snake segments
        x, y = initial_position
        for i in range(initial_length):
            self._segments.append((x - i, y))
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the current direction.
        """
        # Update direction
        self._direction = self._next_direction
        
        # Get the current head position
        head_x, head_y = self._segments[0]
        
        # Calculate new head position based on direction
        new_head_x = head_x + self._direction[0]
        new_head_y = head_y + self._direction[1]
        
        # Add new head position
        self._segments.insert(0, (new_head_x, new_head_y))
        
        # Remove tail segment (unless growing)
        self._segments.pop()
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the current tail position,
        effectively increasing the snake's length.
        """
        # Get the current tail position
        tail_x, tail_y = self._segments[-1]
        
        # Add new segment at tail position
        self._segments.append((tail_x, tail_y))
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: New direction as (x, y) tuple
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._next_direction = new_direction
    
    def get_segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            List of tuples representing the coordinates of each segment
        """
        return self._segments.copy()
    
    def get_head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            Position of the snake's head as (x, y) tuple
        """
        return self._segments[0]
    
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        head = self.get_head()
        # Check if head collides with any segment except the head itself
        for segment in self._segments[1:]:
            if segment == head:
                return True
        return False