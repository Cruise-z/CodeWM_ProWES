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
    It grows when it eats food and can collide with itself or walls.
    """

    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 initial_direction: str = "RIGHT"):
        """
        Initialize the snake with a starting position and direction.
        
        Args:
            initial_position: The starting position of the snake's head
            initial_direction: The initial movement direction of the snake
        """
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: str = initial_direction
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
            The (x, y) position of the snake's head
        """
        return self._segments[0]
    
    @property
    def direction(self) -> str:
        """
        Get the current movement direction of the snake.
        
        Returns:
            The current direction ("UP", "DOWN", "LEFT", "RIGHT")
        """
        return self._direction
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the snake's segments by removing the tail and adding a new head
        at the appropriate position based on the current direction.
        """
        if not self._segments:
            return
            
        # Get current head position
        head_x, head_y = self._segments[0]
        
        # Calculate new head position based on direction
        if self._direction == "UP":
            new_head = (head_x, head_y - 10)
        elif self._direction == "DOWN":
            new_head = (head_x, head_y + 10)
        elif self._direction == "LEFT":
            new_head = (head_x - 10, head_y)
        elif self._direction == "RIGHT":
            new_head = (head_x + 10, head_y)
        else:
            # Invalid direction, keep current head
            new_head = (head_x, head_y)
            
        # Add new head
        self._segments.insert(0, new_head)
        
        # Remove tail if not growing
        if not self._grow_pending:
            self._segments.pop()
        else:
            # Reset grow flag after growing
            self._grow_pending = False
    
    def change_direction(self, new_direction: str) -> None:
        """
        Change the snake's movement direction.
        
        Prevents 180-degree turns (e.g., from UP to DOWN).
        
        Args:
            new_direction: The new direction to move ("UP", "DOWN", "LEFT", "RIGHT")
        """
        # Prevent 180-degree turns
        if ((self._direction == "UP" and new_direction != "DOWN") or
            (self._direction == "DOWN" and new_direction != "UP") or
            (self._direction == "LEFT" and new_direction != "RIGHT") or
            (self._direction == "RIGHT" and new_direction != "LEFT")):
            self._direction = new_direction
    
    def grow(self) -> None:
        """
        Grow the snake by one segment.
        
        The snake will not actually move until the next call to move().
        Instead, it will add a new segment at the tail during the next move.
        """
        self._grow_pending = True
    
    def get_body_segments(self) -> List[Tuple[int, int]]:
        """
        Get all body segments except the head.
        
        Returns:
            List of (x, y) positions representing the snake's body segments
        """
        return self._segments[1:].copy()
    
    def is_self_colliding(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the head collides with any body segment, False otherwise
        """
        if len(self._segments) < 2:
            return False
            
        head = self._segments[0]
        body_segments = self._segments[1:]
        
        return head in body_segments