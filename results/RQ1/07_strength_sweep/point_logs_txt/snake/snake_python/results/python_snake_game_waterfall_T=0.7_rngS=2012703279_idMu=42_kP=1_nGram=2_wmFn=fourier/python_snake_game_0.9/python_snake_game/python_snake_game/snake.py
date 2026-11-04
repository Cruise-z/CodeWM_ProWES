"""
Snake entity implementation for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or the boundaries.
    """
    
    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the Snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self.segments: List[Tuple[int, int]] = [initial_position]
        self.direction: Tuple[int, int] = (1, 0)  # Start moving right
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and all other
        segments follow the previous segment's position.
        """
        # Get the current head position
        head_x, head_y = self.segments[0]
        
        # Calculate new head position based on direction
        new_head_x = head_x + self.direction[0] * self.segment_size
        new_head_y = head_y + self.direction[1] * self.segment_size
        
        # Insert new head position at the beginning
        self.segments.insert(0, (new_head_x, new_head_y))
        
        # Remove the last segment (unless we're growing)
        if len(self.segments) > 1:
            self.segments.pop()
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake grows when it eats food. The new segment is added
        at the position of the current tail segment.
        """
        # Get the position of the last segment (tail)
        tail_x, tail_y = self.segments[-1]
        
        # Add a new segment at the tail position
        self.segments.append((tail_x, tail_y))
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: The new direction as (dx, dy) where
                           dx and dy are -1, 0, or 1
        """
        # Prevent 180-degree turns (can't go opposite to current direction)
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
    
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake's head
        """
        return self.segments[0]
    
    def get_all_segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of (x, y) coordinates for each segment
        """
        return self.segments.copy()
    
    def check_self_collision(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        head = self.get_head_position()
        # Check if head position matches any other segment
        for i, segment in enumerate(self.segments):
            if i > 0 and segment == head:
                return True
        return False