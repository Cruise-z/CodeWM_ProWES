"""
Snake entity implementation for the snake game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake in the snake game.
    
    The snake is represented as a list of coordinates, where each coordinate
    represents a segment of the snake's body. The first element is the head
    of the snake.
    """
    
    def __init__(self, initial_position: List[Tuple[int, int]]):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: List of (x, y) tuples representing the snake's
                              initial segments. The first tuple is the head.
        """
        self._segments = initial_position[:]
        self._direction = (1, 0)  # Start moving right
        
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            Tuple of (x, y) coordinates representing the head position.
        """
        return self._segments[0]
    
    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            List of (x, y) coordinates representing all snake segments.
        """
        return self._segments[:]
    
    def move(self, direction: Tuple[int, int]) -> None:
        """
        Move the snake in the specified direction.
        
        Args:
            direction: Tuple of (dx, dy) representing the movement direction.
        """
        # Update direction
        self._direction = direction
        
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = direction
        new_head = (head_x + dx, head_y + dy)
        
        # Insert new head at the beginning
        self._segments.insert(0, new_head)
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        """
        # Keep the tail segment (last segment) - this effectively "grows" the snake
        pass  # The grow operation is handled in the game loop when food is eaten
    
    def shrink(self) -> None:
        """
        Remove the last segment of the snake (used for tail removal).
        """
        if len(self._segments) > 1:
            self._segments.pop()
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: Tuple of (dx, dy) representing the new direction.
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction