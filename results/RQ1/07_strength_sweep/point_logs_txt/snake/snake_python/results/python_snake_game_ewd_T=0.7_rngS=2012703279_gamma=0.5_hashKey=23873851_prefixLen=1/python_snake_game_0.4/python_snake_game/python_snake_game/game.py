"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Optional, Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Main game class that orchestrates the game lifecycle."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with default grid dimensions.
        
        Args:
            grid_width: Width of the game grid (default: 20).
            grid_height: Height of the game grid (default: 15).
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = None
        self._food = None
        self._collision = None
        self._initialize_game()
        
    def _initialize_game(self) -> None:
        """Initialize game components."""
        # Create initial snake at center of grid
        initial_snake_position = [(self._grid_width // 2, self._grid_height // 2)]
        self._snake = Snake(initial_snake_position)
        
        # Create food at random position
        self._food = Food(self._grid_width, self._grid_height)
        
        # Create collision detector
        self._collision = Collision()
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if successful.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        cell_size = 30
        screen_width = self._grid_width * cell_size
        screen_height = self._grid_height * cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Game loop variables
        running = True
        game_over = False
        
        # Initial food position
        self._food.generate_food()
        
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    if not game_over:
                        # Handle arrow key inputs for snake direction
                        if event.key == pygame.K_UP:
                            self._snake.change_direction((0, -1))
                        elif event.key == pygame.K_DOWN:
                            self._snake.change_direction((0, 1))
                        elif event.key == pygame.K_LEFT:
                            self._snake.change_direction((-1, 0))
                        elif event.key == pygame.K_RIGHT:
                            self._snake.change_direction((1, 0))
                    else:
                        # Restart game on spacebar after game over
                        if event.key == pygame.K_SPACE:
                            self._initialize_game()
                            game_over = False
            
            if not game_over:
                # Move the snake
                self._snake.move()
                
                # Check for collisions
                if self._collision.check_collision(
                    self._snake, 
                    self._food, 
                    self._grid_width, 
                    self._grid_height
                ):
                    # Game over condition
                    game_over = True
                else:
                    # Check if snake ate food
                    if self._collision.check_food_collision(self._snake, self._food):
                        # Grow snake and generate new food
                        self._snake.grow()
                        self._food.generate_food()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            snake_body = self._snake.get_body()
            for segment in snake_body:
                x, y = segment
                pygame.draw.rect(
                    screen,
                    (0, 255, 0),  # Green color
                    (x * cell_size, y * cell_size, cell_size, cell_size)
                )
            
            # Draw food
            food_pos = self._food.get_position()
            pygame.draw.rect(
                screen,
                (255, 0, 0),  # Red color
                (food_pos[0] * cell_size, food_pos[1] * cell_size, cell_size, cell_size)
            )
            
            # Draw game over message if needed
            if game_over:
                font = pygame.font.Font(None, 36)
                text = font.render("Game Over! Press SPACE to restart", True, (255, 255, 255))
                text_rect = text.get_rect(center=(screen_width//2, screen_height//2))
                screen.blit(text, text_rect)
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Quit pygame
        pygame.quit()
        
        return None