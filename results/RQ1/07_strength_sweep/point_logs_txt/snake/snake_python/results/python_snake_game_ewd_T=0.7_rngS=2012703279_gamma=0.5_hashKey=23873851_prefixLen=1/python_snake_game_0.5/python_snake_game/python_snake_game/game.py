"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """Main game class that orchestrates the game lifecycle and state management."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15, 
                 cell_size: int = 30, initial_speed: int = 100):
        """
        Initialize the game with specified parameters.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
            cell_size: Size of each cell in pixels.
            initial_speed: Initial game speed in milliseconds per move.
        """
        # Game configuration
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        self._initial_speed = initial_speed
        
        # Game state
        self._score = 0
        self._game_over = False
        self._paused = False
        
        # Initialize game objects
        self._snake = Snake([(grid_width // 2, grid_height // 2)])
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode(
            (grid_width * cell_size, grid_height * cell_size)
        )
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if successful.
        """
        # Main game loop
        while not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    return "quit"
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
                    elif event.key == pygame.K_SPACE:
                        self._paused = not self._paused
                    elif event.key == pygame.K_r and self._game_over:
                        self._restart_game()
            
            # Skip game logic if paused
            if not self._paused:
                # Update game state
                self._update_game_state()
                
                # Draw everything
                self._draw_game()
                
                # Control game speed
                self._clock.tick(self._initial_speed)
        
        # Game over screen
        self._draw_game_over()
        pygame.display.flip()
        
        # Wait for restart key press
        waiting_for_restart = True
        while waiting_for_restart:
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    return "quit"
                elif event.type == pygame.KEYDOWN and event.key == pygame.K_r:
                    self._restart_game()
                    waiting_for_restart = False
        
        return None
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_type = self._collision.check_collision(self._snake, self._food)
        
        # Handle different collision types
        if collision_type == "wall" or collision_type == "self":
            self._game_over = True
        elif collision_type == "food":
            # Grow snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
            
    def _draw_game(self) -> None:
        """
        Draw the current game state to the screen.
        """
        # Clear screen
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_body():
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
        
        # Draw food
        food_pos = self._food.get_position()
        food_rect = pygame.Rect(
            food_pos[0] * self._cell_size,
            food_pos[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw pause indicator
        if self._paused:
            pause_text = font.render("PAUSED", True, (255, 255, 255))
            self._screen.blit(pause_text, (self._grid_width * self._cell_size // 2 - 50, 10))
        
        pygame.display.flip()
        
    def _draw_game_over(self) -> None:
        """
        Draw the game over screen.
        """
        # Clear screen
        self._screen.fill((0, 0, 0))
        
        # Draw game over text
        font = pygame.font.Font(None, 72)
        game_over_text = font.render("GAME OVER", True, (255, 0, 0))
        score_text = font.render(f"Final Score: {self._score}", True, (255, 255, 255))
        
        # Center the text
        game_over_rect = game_over_text.get_rect(
            center=(self._grid_width * self._cell_size // 2, 
                   self._grid_height * self._cell_size // 2 - 50)
        )
        score_rect = score_text.get_rect(
            center=(self._grid_width * self._cell_size // 2, 
                   self._grid_height * self._cell_size // 2 + 50)
        )
        
        self._screen.blit(game_over_text, game_over_rect)
        self._screen.blit(score_text, score_rect)
        
        # Draw restart instructions
        restart_font = pygame.font.Font(None, 36)
        restart_text = restart_font.render("Press R to Restart", True, (255, 255, 255))
        restart_rect = restart_text.get_rect(
            center=(self._grid_width * self._cell_size // 2, 
                   self._grid_height * self._cell_size // 2 + 150)
        )
        self._screen.blit(restart_text, restart_rect)
        
    def _restart_game(self) -> None:
        """
        Restart the game with initial state.
        """
        self._score = 0
        self._game_over = False
        self._paused = False
        self._snake = Snake([(self._grid_width // 2, self._grid_height // 2)])
        self._food.generate_food()