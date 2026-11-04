"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
from enum import Enum


class Direction(Enum):
    """Enumeration of possible snake directions."""
    UP = (0, -1)
    DOWN = (0, 1)
    LEFT = (-1, 0)
    RIGHT = (1, 0)


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of a series of segments that move together.
    It can grow when it eats food and moves in a specified direction.
    """
    
    def __init__(self, initial_position: List[Tuple[int, int]]):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: List of (x, y) tuples representing the snake's body segments.
                              The first element is the head of the snake.
        """
        self._body = initial_position[:]
        self._direction = Direction.RIGHT
        self._growing = False
    
    @property
    def body(self) -> List[Tuple[int, int]]:
        """
        Get the current body positions of the snake.
        
        Returns:
            List of (x, y) tuples representing each segment of the snake's body.
        """
        return self._body[:]
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            Tuple (x, y) representing the head position.
        """
        return self._body[0]
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and if the snake
        is growing, the tail segment is not removed. Otherwise, the tail is
        removed to maintain constant length.
        """
        if not self._body:
            return
            
        # Calculate new head position based on current direction
        head_x, head_y = self._body[0]
        dx, dy = self._direction.value
        new_head = (head_x + dx, head_y + dy)
        
        # Insert new head at the beginning
        self._body.insert(0, new_head)
        
        # Remove tail if not growing
        if not self._growing:
            self._body.pop()
        else:
            # Reset growing flag after adding a segment
            self._growing = False
    
    def change_direction(self, new_direction: Direction) -> None:
        """
        Change the direction of the snake movement.
        
        Args:
            new_direction: The new direction to set for the snake.
        """
        # Prevent 180-degree turns (can't reverse into itself)
        if (new_direction.value[0] * -1, new_direction.value[1] * -1) != self._direction.value:
            self._direction = new_direction
    
    def grow(self) -> None:
        """
        Grow the snake by one segment.
        
        The next move will not remove the tail segment, effectively increasing
        the snake's length.
        """
        self._growing = True
    
    def get_segment_at(self, index: int) -> Tuple[int, int]:
        """
        Get the position of a specific segment of the snake.
        
        Args:
            index: Index of the segment to retrieve.
            
        Returns:
            Tuple (x, y) representing the segment's position.
            
        Raises:
            IndexError: If the index is out of range.
        """
        if index < 0 or index >= len(self._body):
            raise IndexError("Segment index out of range")
        return self._body[index]
    
    def get_length(self) -> int:
        """
        Get the current length of the snake.
        
        Returns:
            Integer representing the number of segments in the snake.
        """
        return len(self._body)
    
    def is_colliding_with_self(self) -> bool:
        """
        Check if the snake's head is colliding with any part of its body.
        
        Returns:
            Boolean indicating whether the snake has collided with itself.
        """
        if len(self._body) < 2:
            return False
        
        head = self._body[0]
        # Check if head position matches any body segment (excluding head itself)
        for segment in self._body[1:]:
            if segment == head:
                return True
        return False