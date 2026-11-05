"""
Game orchestration module for the Python Snake Game.

This module contains the Game class which orchestrates the game lifecycle,
managing the snake, food, and collision detection components.
"""

import pygame
from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """Orchestrates the game lifecycle and manages game components."""
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 initial_snake_position: Tuple[int, int] = (10, 10)):
        """
        Initialize the game with specified grid size and snake position.
        
        Args:
            grid_size: The dimensions of the game grid (width, height).
            initial_snake_position: The starting position of the snake head (x, y).
        """
        self._grid_width, self._grid_height = grid_size
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        self._game_over = False
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if unsuccessful.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        cell_size = 20
        screen_width = self._grid_width * cell_size
        screen_height = self._grid_height * cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        while not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._game_over = True
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key inputs for snake direction
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Move snake
            self._snake.move()
            
            # Check for collisions
            collision_result = self._collision.check_collision(self._snake, self._food)
            
            # Handle collision results
            if collision_result == "self" or collision_result == "boundary":
                self._game_over = True
            elif collision_result == "food":
                # Grow snake and generate new food
                self._snake.grow()
                self._food.generate_food()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self._snake.get_body_positions():
                pygame.draw.rect(
                    screen,
                    (0, 255, 0),  # Green color
                    (segment[0] * cell_size, segment[1] * cell_size, cell_size, cell_size)
                )
            
            # Draw food
            food_pos = self._food.get_position()
            pygame.draw.rect(
                screen,
                (255, 0, 0),  # Red color
                (food_pos[0] * cell_size, food_pos[1] * cell_size, cell_size, cell_size)
            )
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 frames per second
        
        # Clean up
        pygame.quit()
        
        # Return appropriate result
        if collision_result == "self" or collision_result == "boundary":
            return "game_over"
        else:
            return "success"
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food.generate_food()
        self._game_over = False