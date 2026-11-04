"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that manages the game loop and interactions.
    
    This class orchestrates the snake movement, food generation, and collision
    detection to create a complete snake game experience.
    """

    def __init__(self, grid_width: int = 800, grid_height: int = 600, cell_size: int = 10):
        """
        Initialize the game with specified grid dimensions.
        
        Args:
            grid_width: Width of the game grid in pixels
            grid_height: Height of the game grid in pixels
            cell_size: Size of each grid cell in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        
        # Initialize game components
        self._snake = Snake()
        self._food = Food(grid_width, grid_height, cell_size)
        self._collision = Collision(grid_width, grid_height, cell_size)
        
        # Game state
        self._score = 0
        self._game_over = False
        
        # Initialize pygame display
        pygame.display.set_mode((grid_width, grid_height))
        pygame.display.set_caption("Python Snake Game")

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("quit" or "game_over")
        """
        # Initialize pygame clock for frame rate control
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key inputs for direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction("UP")
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction("DOWN")
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction("LEFT")
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction("RIGHT")
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.display.quit()
        pygame.quit()
        
        if self._game_over:
            return "game_over"
        else:
            return "quit"

    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checks.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        head_position = self._snake.head
        segments = self._snake.segments
        food_position = self._food.position
        
        # Check wall collision
        if self._collision.check_wall_collision(head_position):
            self._game_over = True
            return
            
        # Check self collision
        if self._collision.check_self_collision(head_position, segments):
            self._game_over = True
            return
            
        # Check food collision
        if self._collision.check_food_collision(head_position, food_position):
            # Grow the snake and increase score
            self._snake.grow()
            self._score += 1
            
            # Generate new food
            self._food.generate_food(segments)

    def _draw_game(self) -> None:
        """
        Draw the current game state to the screen.
        """
        # Fill the screen with black background
        pygame.display.get_surface().fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                pygame.display.get_surface(),
                (0, 255, 0),  # Green color for snake
                pygame.Rect(segment[0], segment[1], self._cell_size, self._cell_size)
            )
        
        # Draw food
        pygame.draw.rect(
            pygame.display.get_surface(),
            (255, 0, 0),  # Red color for food
            pygame.Rect(self._food.position[0], self._food.position[1], 
                       self._cell_size, self._cell_size)
        )
        
        # Update the display
        pygame.display.flip()

    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score of the game
        """
        return self._score

    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food.generate_food(self._snake.segments)
        self._score = 0
        self._game_over = False