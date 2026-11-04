"""
Snake entity implementation for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """Represents the snake in the game."""
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 initial_direction: Tuple[int, int] = (1, 0),
                 segment_size: int = 20) -> None:
        """
        Initialize the Snake with its initial properties.
        
        Args:
            initial_position: The starting position of the snake head
            initial_direction: The initial direction of movement (dx, dy)
            segment_size: The size of each snake segment
        """
        self.segment_size = segment_size
        self.direction = initial_direction
        self.segments = [initial_position]
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the current direction.
        The head moves while the tail follows.
        """
        # Calculate new head position
        head_x, head_y = self.segments[0]
        dx, dy = self.direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Add new head position
        self.segments.insert(0, new_head)
        
        # Remove tail segment (unless growing)
        self.segments.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the position of the current tail segment.
        """
        # Get the position of the last segment (tail)
        tail_x, tail_y = self.segments[-1]
        
        # Add new segment at the tail position
        self.segments.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: The new direction as (dx, dy) tuple
        """
        self.direction = new_direction
        
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake head
        """
        return self.segments[0]
        
    def get_segments(self) -> List[Tuple[int, int]]:
        """
        Get all segment positions of the snake.
        
        Returns:
            A list of (x, y) coordinates for each segment
        """
        return self.segments[:]
        
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the head has collided with any body segment, False otherwise
        """
        head = self.get_head_position()
        # Check if head collides with any body segment (excluding head itself)
        for segment in self.get_segments()[1:]:
            if segment == head:
                return True
        return False