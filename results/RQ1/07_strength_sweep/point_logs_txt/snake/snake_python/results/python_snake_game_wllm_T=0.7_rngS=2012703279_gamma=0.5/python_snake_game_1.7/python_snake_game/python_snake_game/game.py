"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordinates the interaction between game entities.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the overall game flow and manages game entities."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15, 
                 cell_size: int = 20, game_speed: int = 10):
        """
        Initialize the game with specified parameters.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
            cell_size: Size of each grid cell in pixels.
            game_speed: Speed of the game loop (frames per second).
        """
        # Game configuration
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.cell_size = cell_size
        self.game_speed = game_speed
        
        # Game entities
        self.snake = Snake()
        self.food = Food(grid_width, grid_height)
        self.collision = Collision(grid_width, grid_height)
        
        # Game state
        self.score = 0
        self.game_over = False
        
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        self.screen = pygame.display.set_mode(
            (grid_width * cell_size, grid_height * cell_size)
        )
        pygame.display.set_caption("Python Snake Game")
        
        # Set up the clock for controlling game speed
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Process user input for changing snake direction.
        
        Handles keyboard events to change the snake's movement direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
                    
    def update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        collision_result = self.collision.check_collision(self.snake, self.food)
        
        # Handle different collision types
        if collision_result == "self" or collision_result == "boundary":
            self.game_over = True
        elif collision_result == "food":
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
            
    def draw_game_elements(self) -> None:
        """
        Draw all visible game elements on the screen.
        
        Renders the snake, food, and score onto the game surface.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.get_body_positions():
            x, y = segment
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                (x * self.cell_size, y * self.cell_size, self.cell_size, self.cell_size)
            )
            
        # Draw the food
        food_x, food_y = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            (food_x * self.cell_size, food_y * self.cell_size, self.cell_size, self.cell_size)
        )
        
        # Display score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the game execution flow including input handling,
        state updates, and rendering.
        
        Returns:
            A string indicating the outcome of the game run.
        """
        running = True
        
        while running and not self.game_over:
            # Handle user input
            self.handle_input()
            
            # Update game state
            self.update_game_state()
            
            # Draw everything
            self.draw_game_elements()
            
            # Control game speed
            self.clock.tick(self.game_speed)
            
        # Clean up pygame resources
        pygame.quit()
        
        if self.game_over:
            return f"Game over! Final score: {self.score}"
        else:
            return "Game completed successfully"