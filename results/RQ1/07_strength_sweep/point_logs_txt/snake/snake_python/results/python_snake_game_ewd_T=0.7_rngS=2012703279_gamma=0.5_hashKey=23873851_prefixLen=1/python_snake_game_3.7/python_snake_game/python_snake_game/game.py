"""
Game orchestration module for the Python Snake Game.

This module contains the Game class which orchestrates the main game loop,
managing the snake, food, collision detection, and overall game state.
"""

import pygame
from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game controller class that manages the game state and logic flow.
    
    This class handles the game loop, user input, game updates, and rendering
    of the snake, food, and game elements.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15, 
                 cell_size: int = 30):
        """
        Initialize the Game with specified grid dimensions and cell size.
        
        Args:
            grid_width: Width of the game grid in cells
            grid_height: Height of the game grid in cells
            cell_size: Size of each grid cell in pixels
        """
        # Store game configuration
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        
        # Initialize game objects
        initial_snake_position = [(grid_width // 2, grid_height // 2)]
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode(
            (grid_width * cell_size, grid_height * cell_size)
        )
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
        # Game state
        self._game_over = False
        self._score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key inputs
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Update game state
            if not self._game_over:
                self._update_game_state()
            
            # Render everything
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        return "success" if running else "error"
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision detection.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        head_position = self._snake.head
        
        # Check wall collision
        if self._collision.check_wall_collision(head_position):
            self._game_over = True
            return
        
        # Check self collision
        if self._collision.check_self_collision(self._snake):
            self._game_over = True
            return
        
        # Check food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food(self._snake.segments)
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
        
        # Draw food
        food_rect = pygame.Rect(
            self._food.position[0] * self._cell_size,
            self._food.position[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Update display
        pygame.display.flip()