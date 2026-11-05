"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Python Snake Game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or the boundaries.
    """

    def __init__(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Initialize the snake with a given starting position.
        
        Args:
            initial_position: The x, y coordinates for the snake's head
        """
        self._segment_size = 20
        self._direction = (1, 0)  # Start moving right
        self._segments = [initial_position]
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the previous segment's position.
        """
        # Calculate new head position
        head_x, head_y = self._segments[0]
        dx, dy = self._direction
        new_head = (head_x + dx * self._segment_size, head_y + dy * self._segment_size)
        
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
        tail_x, tail_y = self._segments[-1]
        
        # Add a new segment at the same position as the tail
        self._segments.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: A tuple representing the new direction (dx, dy)
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
            
    def get_segments(self) -> List[Tuple[int, int]]:
        """
        Get the current positions of all snake segments.
        
        Returns:
            A list of tuples representing the (x, y) coordinates of each segment
        """
        return self._segments[:]
        
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            A tuple representing the (x, y) coordinates of the head
        """
        return self._segments[0]
        
    def get_length(self) -> int:
        """
        Get the current length of the snake.
        
        Returns:
            The number of segments in the snake
        """
        return len(self._segments)
        
    def check_self_collision(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the head collides with any other segment, False otherwise
        """
        head = self._segments[0]
        # Check if head position matches any other segment
        for segment in self._segments[1:]:
            if head == segment:
                return True
        return False
        
    def get_segment_size(self) -> int:
        """
        Get the size of each snake segment.
        
        Returns:
            The width and height of each segment in pixels
        """
        return self._segment_size