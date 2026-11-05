"""
Snake entity implementation for the Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake in the Snake Game.
    
    The snake is composed of multiple segments and moves in a grid-based
    environment. It can grow when it consumes food.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (10, 10)) -> None:
        """
        Initialize the Snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake (x, y)
        """
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake's head
        """
        return self._segments[0]
    
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of (x, y) coordinates representing each segment
        """
        return self._segments.copy()
    
    @property
    def direction(self) -> Tuple[int, int]:
        """
        Get the current movement direction of the snake.
        
        Returns:
            The direction as (dx, dy) where dx and dy are -1, 0, or 1
        """
        return self._direction
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and the tail
        segment is removed to maintain the snake's length (unless it grows).
        """
        if not self._segments:
            return
            
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head and remove tail
        self._segments.insert(0, new_head)
        self._segments.pop()
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake grows when it consumes food. The new segment is added
        at the position of the current tail segment.
        """
        if not self._segments:
            return
            
        # Get the position of the tail segment
        tail = self._segments[-1]
        
        # Add a new segment at the tail position
        self._segments.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: The new direction as (dx, dy)
            
        Note:
            The direction cannot be changed to the opposite of the current
            direction (e.g., if moving right, cannot immediately change to left).
        """
        # Prevent reversing into itself
        if (new_direction[0] != -self._direction[0] or 
            new_direction[1] != -self._direction[1]):
            self._direction = new_direction