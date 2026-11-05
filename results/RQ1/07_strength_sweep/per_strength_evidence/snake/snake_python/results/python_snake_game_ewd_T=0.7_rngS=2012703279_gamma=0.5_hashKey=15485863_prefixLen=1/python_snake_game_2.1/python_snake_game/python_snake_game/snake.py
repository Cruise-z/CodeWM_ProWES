"""
Snake entity implementation for the Python Snake Game.

This module defines the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake Game.
    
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
        self._segments: List[Tuple[int, int]] = [initial_position]
        self.direction: Tuple[int, int] = (1, 0)  # Start moving right
        
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The x, y coordinates of the snake's head
        """
        return self._segments[0]
        
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of tuples representing each segment's position
        """
        return self._segments.copy()
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and all other 
        segments follow the previous segment's position.
        """
        # Calculate new head position based on current direction
        head_x, head_y = self.head
        dx, dy = self.direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Add new head position to the beginning of segments
        self._segments.insert(0, new_head)
        
        # Remove the last segment to maintain snake length (unless growing)
        # This will be handled by grow() method when food is eaten
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method should be called when the snake eats food.
        """
        # Simply don't remove the last segment during move() to grow the snake
        pass
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake movement.
        
        Args:
            new_direction: A tuple (dx, dy) representing the new direction
        """
        # Prevent 180-degree turns (can't go opposite to current direction)
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
            
    def check_collision(self, boundaries: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the boundaries.
        
        Args:
            boundaries: A tuple (width, height) representing game area boundaries
            
        Returns:
            True if collision with boundaries occurred, False otherwise
        """
        width, height = boundaries
        head_x, head_y = self.head
        
        # Check if head is outside the boundaries
        if (head_x < 0 or head_x >= width or 
            head_y < 0 or head_y >= height):
            return True
            
        return False
        
    def check_self_collision(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if collision with self occurred, False otherwise
        """
        # Check if head collides with any body segment
        head = self.head
        for segment in self._segments[1:]:
            if head == segment:
                return True
                
        return False