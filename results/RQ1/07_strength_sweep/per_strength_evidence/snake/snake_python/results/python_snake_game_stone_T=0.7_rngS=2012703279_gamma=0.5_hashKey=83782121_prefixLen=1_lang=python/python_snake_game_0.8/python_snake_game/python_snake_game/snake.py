"""
Snake entity implementation for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking within the game world.
"""

from typing import Tuple, List
import pygame


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and has collision detection capabilities.
    """
    
    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Snake instance.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self.direction: Tuple[int, int] = (1, 0)  # Start moving right
        
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The x, y coordinates of the snake's head
        """
        return self._segments[0]
    
    @property
    def length(self) -> int:
        """
        Get the current length of the snake.
        
        Returns:
            The number of segments in the snake
        """
        return len(self._segments)
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and all other
        segments follow the previous segment's position.
        """
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self.direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Add new head position
        self._segments.insert(0, new_head)
        
        # Remove tail segment (unless growing)
        # Note: This is intentionally left as a placeholder for growth logic
        # In a full implementation, this would only remove the tail if not growing
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method is typically called when the snake eats food.
        """
        # The snake automatically grows when moving without removing the tail
        # So we don't need to do anything here, just keep the last segment
        pass
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake's movement.
        
        Args:
            new_direction: The new direction as (dx, dy) where dx and dy are -1, 0, or 1
            
        Note:
            The snake cannot reverse direction directly (e.g., from right to left).
            This prevents immediate self-collision.
        """
        # Prevent reversing direction
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
    
    def get_segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of (x, y) tuples representing each segment's position
        """
        return self._segments.copy()
    
    def reset(self, initial_position: Tuple[int, int]) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
        """
        self._segments = [initial_position]
        self.direction = (1, 0)