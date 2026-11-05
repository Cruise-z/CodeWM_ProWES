"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position management.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or the boundaries.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 segment_size: int = 20) -> None:
        """
        Initialize the Snake with an initial position and segment size.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The width and height of each snake segment
        """
        self.segment_size = segment_size
        self.segments: List[Tuple[int, int]] = [initial_position]
        self.direction: Tuple[int, int] = (1, 0)  # Start moving right
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and the tail
        is removed to maintain the snake's length until it grows.
        """
        # Get the current head position
        head_x, head_y = self.segments[0]
        
        # Calculate new head position based on direction
        new_head_x = head_x + self.direction[0] * self.segment_size
        new_head_y = head_y + self.direction[1] * self.segment_size
        
        # Insert new head at the beginning of the segments list
        self.segments.insert(0, (new_head_x, new_head_y))
        
        # Remove the last segment (tail) to maintain snake length
        self.segments.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method should be called when the snake eats food.
        """
        # Get the position of the last segment (tail)
        tail_x, tail_y = self.segments[-1]
        
        # Add a new segment at the tail position
        self.segments.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: A tuple representing the new direction (dx, dy)
        """
        # Prevent 180-degree turns (can't reverse into yourself)
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            A tuple containing the x and y coordinates of the head position
        """
        return self.segments[0]
        
    def get_segments(self) -> List[Tuple[int, int]]:
        """
        Get all the segments of the snake.
        
        Returns:
            A list of tuples representing each segment's position (x, y)
        """
        return self.segments.copy()
        
    def check_self_collision(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        # Get the head position
        head = self.get_head_position()
        
        # Check if head collides with any other segment
        for segment in self.segments[1:]:
            if segment == head:
                return True
        return False