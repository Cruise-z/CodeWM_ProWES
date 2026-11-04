"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position management.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of a list of body segments, where each segment
    is represented by its (x, y) coordinates on the game grid.
    """

    def __init__(self, initial_position: List[Tuple[int, int]]):
        """
        Initialize the Snake with an initial position.
        
        Args:
            initial_position: List of (x, y) tuples representing the snake's body segments.
        """
        self._body = initial_position[:]
        self._direction = (1, 0)  # Start moving right
        
    @property
    def body(self) -> List[Tuple[int, int]]:
        """
        Get the current body segments of the snake.
        
        Returns:
            List of (x, y) tuples representing the snake's body segments.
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
        
        The head moves according to the current direction, and the tail
        follows by removing the last segment.
        """
        if not self._body:
            return
            
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head and remove tail
        self._body.insert(0, new_head)
        self._body.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake grows by adding a new segment at the position of the current tail.
        """
        if not self._body:
            return
            
        # Add new segment at the tail position
        tail = self._body[-1]
        self._body.append(tail)
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake movement.
        
        Args:
            new_direction: Tuple (dx, dy) representing the new direction.
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
            
    def get_segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            List of (x, y) tuples representing all body segments.
        """
        return self._body[:]
        
    def is_colliding_with_self(self) -> bool:
        """
        Check if the snake is colliding with itself.
        
        Returns:
            True if the snake's head collides with any other segment, False otherwise.
        """
        if len(self._body) < 2:
            return False
            
        head = self.head
        # Check if head collides with any body segment except the head itself
        for segment in self._body[1:]:
            if segment == head:
                return True
        return False