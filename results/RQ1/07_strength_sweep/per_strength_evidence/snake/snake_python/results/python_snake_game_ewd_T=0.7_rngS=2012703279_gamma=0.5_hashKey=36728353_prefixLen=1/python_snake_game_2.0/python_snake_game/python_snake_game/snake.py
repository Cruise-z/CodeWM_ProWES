"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake Game.
    
    The snake is composed of a list of segments, each with a position.
    It can move in four directions (up, down, left, right) and grows
    when it eats food.
    """
    
    def __init__(self, initial_position: Tuple[int, int], 
                 segment_size: int = 20) -> None:
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake's head
            segment_size: The size of each snake segment in pixels
        """
        self._segment_size = segment_size
        self._segments = [initial_position]
        self._direction = (1, 0)  # Start moving right
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and all other
        segments follow the previous segment's position.
        """
        # Get the current head position
        head_x, head_y = self._segments[0]
        dx, dy = self._direction
        
        # Calculate new head position
        new_head = (head_x + dx * self._segment_size, 
                   head_y + dy * self._segment_size)
        
        # Add new head position to the beginning of segments list
        self._segments.insert(0, new_head)
        
        # Remove the last segment to maintain snake length
        self._segments.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the current position of the tail segment.
        """
        # Get the position of the last segment (tail)
        tail = self._segments[-1]
        
        # Add a new segment at the tail position
        self._segments.append(tail)
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: A tuple representing the new direction (dx, dy)
        """
        # Prevent 180-degree turns (can't reverse into itself)
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
            
    def get_positions(self) -> List[Tuple[int, int]]:
        """
        Get the positions of all snake segments.
        
        Returns:
            A list of tuples representing the (x, y) coordinates of each segment
        """
        return self._segments.copy()
        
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
            True if the head has collided with any body segment, False otherwise
        """
        head = self._segments[0]
        # Check if head position matches any body segment position
        for segment in self._segments[1:]:
            if segment == head:
                return True
        return False