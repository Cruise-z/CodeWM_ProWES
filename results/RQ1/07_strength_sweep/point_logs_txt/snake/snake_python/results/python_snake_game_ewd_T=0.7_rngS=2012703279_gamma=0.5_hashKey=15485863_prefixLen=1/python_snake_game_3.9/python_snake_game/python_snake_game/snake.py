"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """Represents the snake in the game."""
    
    def __init__(self, initial_position: Tuple[int, int], 
                 initial_direction: Tuple[int, int] = (1, 0)) -> None:
        """
        Initialize the Snake with a starting position and direction.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            initial_direction: The initial direction of movement (dx, dy)
        """
        self._body: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = initial_direction
        self._grow_pending: int = 0
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the snake's body positions based on its current direction.
        """
        if not self._body:
            return
            
        # Get the head position
        head_x, head_y = self._body[0]
        dx, dy = self._direction
        
        # Calculate new head position
        new_head = (head_x + dx, head_y + dy)
        
        # Insert new head at the beginning
        self._body.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if self._grow_pending > 0:
            self._grow_pending -= 1
        else:
            self._body.pop()
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: The new direction (dx, dy)
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
    
    def grow(self) -> None:
        """
        Grow the snake by one segment.
        
        The snake will grow when it eats food. This method marks that
        the next move should not remove the tail.
        """
        self._grow_pending += 1
    
    def get_body(self) -> List[Tuple[int, int]]:
        """
        Get the current positions of all segments of the snake.
        
        Returns:
            A list of tuples representing the (x, y) coordinates of each segment
        """
        return self._body.copy()
    
    def get_head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            A tuple representing the (x, y) coordinates of the head
        """
        if not self._body:
            return (0, 0)
        return self._body[0]
    
    def get_direction(self) -> Tuple[int, int]:
        """
        Get the current direction of the snake.
        
        Returns:
            A tuple representing the direction (dx, dy)
        """
        return self._direction
    
    def set_direction(self, direction: Tuple[int, int]) -> None:
        """
        Set the direction of the snake directly.
        
        Args:
            direction: The new direction (dx, dy)
        """
        self._direction = direction