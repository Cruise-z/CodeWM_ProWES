"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

import pygame
from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """Orchestrates the game state and controls the game loop."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with default grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        self._game_over = False
        self._score = 0
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if unsuccessful.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        cell_size = 30
        screen_width = self._grid_width * cell_size
        screen_height = self._grid_height * cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for controlling game speed
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle keyboard input for direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game(screen, cell_size)
            
            # Control game speed
            clock.tick(10)  # Adjust this value to change game speed
            
        # Clean up
        pygame.quit()
        
        # Return game status
        if self._game_over:
            return f"Game Over! Score: {self._score}"
        else:
            return "Game exited normally"
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking,
        and food generation.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_result = self._collision.check_collision(self._snake, self._food)
        
        # Handle collision results
        if collision_result == "wall" or collision_result == "self":
            self._game_over = True
        elif collision_result == "food":
            # Snake ate food
            self._snake.grow()
            self._score += 1
            self._food.generate_food()
    
    def _draw_game(self, screen: pygame.Surface, cell_size: int) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on.
            cell_size: Size of each grid cell in pixels.
        """
        # Fill screen with black
        screen.fill((0, 0, 0))
        
        # Draw snake
        snake_positions = self._snake.get_all_positions()
        for pos in snake_positions:
            rect = pygame.Rect(pos[0] * cell_size, pos[1] * cell_size, cell_size, cell_size)
            pygame.draw.rect(screen, (0, 255, 0), rect)  # Green snake
            
        # Draw food
        food_pos = self._food.get_position()
        rect = pygame.Rect(food_pos[0] * cell_size, food_pos[1] * cell_size, cell_size, cell_size)
        pygame.draw.rect(screen, (255, 0, 0), rect)  # Red food
        
        # Update display
        pygame.display.flip()