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
        self._growing: bool = False
        
    @property
    def body(self) -> List[Tuple[int, int]]:
        """Return the current body positions of the snake."""
        return self._body.copy()
    
    @property
    def head(self) -> Tuple[int, int]:
        """Return the position of the snake's head."""
        return self._body[0]
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the snake's body by adding a new head position and removing the tail
        unless the snake is growing.
        """
        # Calculate new head position based on current direction
        head_x, head_y = self._body[0]
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Insert new head at the beginning of the body
        self._body.insert(0, new_head)
        
        # Remove tail if not growing
        if not self._growing:
            self._body.pop()
        else:
            # Reset growing flag after growth
            self._growing = False
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: The new direction as (dx, dy)
        """
        # Prevent 180-degree turns (can't reverse into itself)
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
    
    def grow(self) -> None:
        """
        Grow the snake by one segment.
        
        The snake will not remove its tail on the next move.
        """
        self._growing = True
    
    def get_collision_positions(self) -> List[Tuple[int, int]]:
        """
        Get all positions where the snake could collide with itself.
        
        Returns:
            List of positions that would cause a collision with the snake's body
        """
        # Exclude the head from collision check since it's moving
        return self._body[1:]
    
    def is_colliding_with_self(self) -> bool:
        """
        Check if the snake's head is colliding with its own body.
        
        Returns:
            True if collision detected, False otherwise
        """
        head = self.head
        collision_positions = self.get_collision_positions()
        return head in collision_positions