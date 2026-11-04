"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or the game boundaries.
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
            The coordinates of the snake's head (x, y)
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
        # Calculate new head position based on current direction
        head_x, head_y = self.head
        dx, dy = self.direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Add new head position to the beginning of segments
        self._segments.insert(0, new_head)
        
        # Remove the last segment (unless growing)
        # This is handled by the grow method when food is eaten
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method should be called when the snake eats food.
        """
        # Simply don't remove the last segment, effectively growing the snake
        pass
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake movement.
        
        Args:
            new_direction: The new direction as (dx, dy) where:
                          (-1, 0) = left, (1, 0) = right, (0, -1) = up, (0, 1) = down
        """
        # Prevent 180-degree turns (can't reverse into yourself)
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
    
    def get_positions(self) -> List[Tuple[int, int]]:
        """
        Get all positions occupied by the snake segments.
        
        Returns:
            A list of tuples representing the (x, y) coordinates of each segment
        """
        return self._segments.copy()
    
    def collides_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head collides with any of its body segments, False otherwise
        """
        # Check if head position matches any body segment position
        head = self.head
        for segment in self._segments[1:]:  # Skip head segment
            if segment == head:
                return True
        return False