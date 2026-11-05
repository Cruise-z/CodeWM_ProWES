"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple


class Snake:
    """
    Represents the snake in the game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or boundaries.
    """

    def __init__(self, initial_position: Tuple[int, int] = (100, 100)):
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake's head
        """
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        self._grow_pending: bool = False

    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current segments of the snake.
        
        Returns:
            List of (x, y) positions representing each segment
        """
        return self._segments.copy()

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            Position of the snake's head as (x, y)
        """
        return self._segments[0]

    @property
    def direction(self) -> Tuple[int, int]:
        """
        Get the current movement direction of the snake.
        
        Returns:
            Direction vector as (dx, dy)
        """
        return self._direction

    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of all segments based on the current direction.
        The tail segment is removed unless a growth is pending.
        """
        if not self._segments:
            return
            
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head
        self._segments.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if not self._grow_pending:
            self._segments.pop()
        else:
            # Reset grow flag after growing
            self._grow_pending = False

    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Prevents 180-degree turns (can't reverse directly).
        
        Args:
            new_direction: New direction vector as (dx, dy)
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction

    def grow(self) -> None:
        """
        Grow the snake by one segment.
        
        The snake will not remove its tail on the next move,
        effectively increasing its length.
        """
        self._grow_pending = True

    def check_collision(self, position: Tuple[int, int], 
                       exclude_tail: bool = False) -> bool:
        """
        Check if a given position collides with the snake.
        
        Args:
            position: Position to check for collision
            exclude_tail: If True, exclude the tail segment from collision check
            
        Returns:
            True if collision occurs, False otherwise
        """
        segments_to_check = self._segments[1:] if exclude_tail else self._segments
        
        return position in segments_to_check