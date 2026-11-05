"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game.
    
    This class manages the game state, including the snake, food, and collision
    detection. It handles the game loop and determines when the game should end.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the game with default grid dimensions.
        
        Args:
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        self._game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling user input,
        updating game state, and checking for game over conditions.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # In a real implementation, this would contain the game loop
        # with pygame event handling and rendering
        # For now, we'll simulate a basic game flow
        
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            # Generate new food
            self._food.generate_food()
        
        # Check for wall collision
        if self._collision.check_wall_collision(self._snake.get_position()):
            self._game_over = True
            
        # Check for self collision
        if self._collision.check_self_collision(self._snake):
            self._game_over = True
            
        # Return appropriate status
        if self._game_over:
            return "game_over"
        else:
            return "success"
            
    def get_snake(self) -> Snake:
        """
        Get the snake instance.
        
        Returns:
            The Snake object representing the game's snake.
        """
        return self._snake
        
    def get_food(self) -> Food:
        """
        Get the food instance.
        
        Returns:
            The Food object representing the game's food.
        """
        return self._food
        
    def get_collision(self) -> Collision:
        """
        Get the collision detector instance.
        
        Returns:
            The Collision object used for collision detection.
        """
        return self._collision
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game has ended, False otherwise.
        """
        return self._game_over