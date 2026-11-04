"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game logic and flow."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15, 
                 cell_size: int = 30, initial_speed: int = 100):
        """
        Initialize the game with specified parameters.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
            cell_size: Size of each cell in pixels.
            initial_speed: Initial speed of the game in milliseconds per move.
        """
        # Game configuration
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.cell_size = cell_size
        self.initial_speed = initial_speed
        
        # Game state
        self.snake = Snake()
        self.food = Food(grid_width, grid_height)
        self.collision = Collision(grid_width, grid_height)
        self.score = 0
        self.game_over = False
        self.paused = False
        self.speed = initial_speed
        
        # Pygame setup
        pygame.init()
        self.screen = pygame.display.set_mode(
            (grid_width * cell_size, grid_height * cell_size)
        )
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Process user input events.
        
        Handles keyboard input for snake direction changes and game controls.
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
                elif event.key == pygame.K_SPACE:
                    self.paused = not self.paused
                elif event.key == pygame.K_r and self.game_over:
                    # Reset game when R key is pressed after game over
                    self.reset_game()
                    
    def update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        
        Moves the snake, checks for collisions, and updates the score when food is eaten.
        """
        if self.game_over or self.paused:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        collision_result = self.collision.check_collision(self.snake, self.food)
        
        if collision_result == "wall" or collision_result == "self":
            self.game_over = True
        elif collision_result == "food":
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
            # Increase speed slightly with each food eaten
            self.speed = max(50, self.initial_speed - self.score // 50)
            
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, score, and game over message.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.get_body():
            rect = pygame.Rect(
                segment[0] * self.cell_size,
                segment[1] * self.cell_size,
                self.cell_size,
                self.cell_size
            )
            pygame.draw.rect(self.screen, (0, 255, 0), rect)
            pygame.draw.rect(self.screen, (0, 200, 0), rect, 1)
            
        # Draw the food
        food_pos = self.food.get_position()
        food_rect = pygame.Rect(
            food_pos[0] * self.cell_size,
            food_pos[1] * self.cell_size,
            self.cell_size,
            self.cell_size
        )
        pygame.draw.rect(self.screen, (255, 0, 0), food_rect)
        pygame.draw.rect(self.screen, (200, 0, 0), food_rect, 1)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_text = font.render("Press R to Restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.grid_width * self.cell_size // 2, 
                                                           self.grid_height * self.cell_size // 2 - 20))
            restart_rect = restart_text.get_rect(center=(self.grid_width * self.cell_size // 2, 
                                                       self.grid_height * self.cell_size // 2 + 20))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
            
        # Draw paused message
        if self.paused:
            pause_font = pygame.font.Font(None, 72)
            pause_text = pause_font.render("PAUSED", True, (255, 255, 255))
            pause_rect = pause_text.get_rect(center=(self.grid_width * self.cell_size // 2, 
                                                   self.grid_height * self.cell_size // 2))
            self.screen.blit(pause_text, pause_rect)
            
        # Update the display
        pygame.display.flip()
        
    def reset_game(self) -> None:
        """
        Reset the game state to initial conditions.
        
        Clears the score, resets the snake and food positions,
        and sets the game back to active state.
        """
        self.snake = Snake()
        self.food = Food(self.grid_width, self.grid_height)
        self.score = 0
        self.game_over = False
        self.paused = False
        self.speed = self.initial_speed
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the game flow, handles input, updates state, and renders the game.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        running = True
        
        while running:
            # Handle input events
            self.handle_input()
            
            # Update game state if not paused or game over
            if not self.game_over:
                self.update_game_state()
                
            # Render the game
            self.render()
            
            # Control game speed
            self.clock.tick(1000 // self.speed)
            
            # Exit condition
            if self.game_over and not running:
                break
                
        # Clean up pygame resources
        pygame.quit()
        
        if self.game_over:
            return "Game completed successfully"
        else:
            return "Game exited normally"