"""
Game orchestration module for the Snake Game.

This module implements the main game loop and orchestrates the interactions
between the snake, food, and collision detection systems.
"""

from typing import Optional, Tuple
from pygame import Vector2
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game logic.
    
    This class manages the game state, including the snake, food, and collision
    detection, and controls the main game loop.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20),
                 initial_snake_position: Tuple[int, int] = (10, 10),
                 initial_direction: Tuple[int, int] = (1, 0)) -> None:
        """
        Initialize the Game with specified parameters.
        
        Args:
            grid_size: The dimensions of the game grid (width, height).
            initial_snake_position: The starting position of the snake (x, y).
            initial_direction: The initial movement direction of the snake (dx, dy).
        """
        self._grid_size = grid_size
        self._snake = Snake(initial_snake_position, initial_direction)
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        self._game_over = False
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if game exits normally.
        """
        # For now, just return None to indicate normal execution
        # In a more complex implementation, this would contain the actual game loop
        return None
        
    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles the snake movement, food generation, and collision checking.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            # Generate new food
            self._food.generate_food(self._snake.segments)
            
        # Check for collisions
        if (self._collision.check_collision(self._snake, self._food) or
            self._collision.check_boundary_collision(self._snake)):
            self._game_over = True
            
    def change_snake_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: The new direction as a tuple (dx, dy).
        """
        self._snake.change_direction(new_direction)
        
    @property
    def snake(self) -> Snake:
        """
        Get the snake instance.
        
        Returns:
            Snake: The current snake instance.
        """
        return self._snake
        
    @property
    def food(self) -> Food:
        """
        Get the food instance.
        
        Returns:
            Food: The current food instance.
        """
        return self._food
        
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self._game_over